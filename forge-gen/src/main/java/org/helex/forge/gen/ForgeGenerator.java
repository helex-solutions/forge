package org.helex.forge.gen;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.stream.Collectors;
import org.helex.forge.registry.FhirVersion;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

/**
 * Forge code generator CLI.
 *
 * <p>Reads FHIR StructureDefinition bundles ({@code definitions.json.zip}) and emits Lombok
 * POJOs under {@code org.helex.forge.datatype} and {@code org.helex.forge.resource}. Hand-written
 * classes are preserved — the generator refuses to overwrite any file that does not carry the
 * literal {@code @Generated("forge-gen")} annotation in its header. See {@link JavaEmitter} for
 * the full detection rules.
 *
 * <p>Supported:
 *
 * <ul>
 *   <li>Complex types → {@code org.helex.forge.datatype}
 *   <li>Resources → {@code org.helex.forge.resource}
 *   <li>Primitive mapping via {@link FhirTypeMap}
 *   <li>Cardinality → {@code List<T>} vs {@code T}
 *   <li>Backbone elements nested under a resource ({@code Patient.contact},
 *       {@code Observation.component}) → a nested {@code public static class} extending
 *       {@code BackboneElement}, to any depth
 *   <li>Extension SDs via {@code --emit-extensions} → {@link ExtensionEmitter} (simple +
 *       slice-based complex extensions; optional {@code --extension-manifest} for bootstrap
 *       registration).
 * </ul>
 *
 * <p>A choice element ({@code value[x]}) is emitted as one field per type it allows ({@code
 * valueQuantity}, {@code valueCodeableConcept}, …), named as FHIR JSON names it.
 *
 * <p>Not yet supported (deferred to follow-up PRs):
 *
 * <ul>
 *   <li>IG {@code .tgz} packages (JSON or directory of JSONs is fine)
 *   <li>Release classes in a hand-written file: {@code --release} nests {@code X.R4} only in the
 *       files the generator writes
 *   <li>Primitive-extension companion fields ({@code _birthDate}); {@code Any} and {@code
 *       ForgeModule} carry them
 *   <li>An element defined by reference to another ({@code contentReference}); a run names each
 * </ul>
 */
@Command(
        name = "forge-gen",
        version = "forge-gen 0.1.0-SNAPSHOT",
        description = "Generate Forge FHIR model sources from StructureDefinitions.")
public class ForgeGenerator implements Callable<Integer> {

    // Picocli 4.7.6's mixinStandardHelpOptions does not short-circuit parse errors on JDK 25 — the
    // help handler runs *after* required-option validation, so a bare `--help` fails before help
    // can print. Declare the flag explicitly and handle it at the start of call().
    @Option(
            names = {"-h", "--help"},
            usageHelp = true,
            description = "Show this help and exit.")
    boolean helpRequested;

    @Option(
            names = {"-i", "--input"},
            description = "One or more FHIR spec bundles (definitions.json.zip) or StructureDefinition JSON files.")
    List<Path> inputs;

    @Option(
            names = {"-v", "--version"},
            description = "The FHIR release of --input (R4, R5, R6). When given, a StructureDefinition that says it"
                    + " is of another release is refused. Optional.")
    FhirVersion version;

    @Option(
            names = {"--release"},
            description = "A further release and its definitions, as R4=<path>: each emitted resource that release"
                    + " also has gets its shape there as a nested class (Encounter.R4). Repeatable.")
    Map<FhirVersion, Path> releases;

    @Option(
            names = {"--release-types"},
            description = "Comma-separated type names that get a release class from --release. Without it every"
                    + " emitted resource the further release has gets one.")
    String releaseTypes;

    @Option(
            names = {"--ig-base"},
            description = "IG sub-package discriminator (e.g. helex, ee, hl7). Not used in the MVP emitter.")
    String igBase;

    @Option(
            names = {"-o", "--output"},
            description = "Output root directory (default: forge-core/src/main/java; for --emit-extensions,"
                    + " forge-hl7-extensions/src/main/java for org.helex.forge.extension.hl7 and"
                    + " forge-ee/src/main/java for an org.helex.forge.ee package).")
    Path output;

    @Option(
            names = {"--only"},
            description =
                    "Comma-separated list of FHIR type names to emit. When set, other types in the bundle are skipped.")
    String only;

    @Option(
            names = {"--dry-run"},
            description = "Parse inputs and report what would be generated, without writing any files.")
    boolean dryRun;

    @Option(
            names = {"--emit-extensions"},
            description = "Emit one Java class per FHIR Extension StructureDefinition. Resources are "
                    + "skipped in this mode. Pair with --extension-package to target a specific IG "
                    + "sub-package.")
    boolean emitExtensions;

    @Option(
            names = {"--extension-package"},
            description = "Java package for --emit-extensions output (default: org.helex.forge.extension.generated; "
                    + "the Estonian IGs' extensions go to org.helex.forge.ee.extension).")
    String extensionPackage;

    @Option(
            names = {"--extension-manifest"},
            description = "Path to write a name\\turl TSV manifest for emitted extensions. Optional.")
    Path extensionManifest;

    @Option(
            names = {"--shapes"},
            description = "Write the shape table of --input's release to this file and emit no classes: every"
                    + " resource and complex type with its elements, their types and cardinality. Needs --version."
                    + " It is what org.helex.forge.convert converts by.")
    Path shapes;

    @Option(
            names = {"--codes"},
            description = "Write the table of codes that differ between two releases to this file and emit no"
                    + " classes. --input is then the package folder of one of HL7's cross-version packages"
                    + " (hl7.fhir.uv.xver-r4.r5 for R4 to R5); its ConceptMaps are read.")
    Path codes;

    @Option(
            names = {"--renames"},
            description = "Write the table of elements R5 holds under another name than R4 to this file and emit"
                    + " no classes. --input is then given twice: the package folders of HL7's two cross-version"
                    + " packages (hl7.fhir.uv.xver-r4.r5 and hl7.fhir.uv.xver-r5.r4); their element maps are read.")
    Path renames;

    @Override
    public Integer call() {
        if (inputs == null || inputs.isEmpty()) {
            System.err.println("error: --input is required");
            return 2;
        }
        if (renames != null) {
            try {
                int renamed = RenameEmitter.write(inputs, renames);
                System.out.printf("  wrote %d renamed elements to %s%n", renamed, renames);
                return 0;
            } catch (IOException e) {
                System.err.println("error: failed to write " + renames + ": " + e.getMessage());
                return 1;
            }
        }
        if (codes != null) {
            if (inputs.size() != 1) {
                System.err.println("error: --codes reads one cross-version package, and one direction, at a time");
                return 2;
            }
            try {
                int pairs = CodeMapEmitter.write(inputs.get(0), codes);
                System.out.printf(
                        "  wrote the codes of %d pairs of value sets from %s to %s%n", pairs, inputs.get(0), codes);
                return 0;
            } catch (IOException e) {
                System.err.println("error: failed to write " + codes + ": " + e.getMessage());
                return 1;
            }
        }
        if (extensionPackage == null || extensionPackage.isBlank()) {
            extensionPackage = "org.helex.forge.extension.generated";
        }
        if (output == null) {
            output = defaultOutput(emitExtensions, extensionPackage);
        }

        System.out.println("forge-gen");
        System.out.println("  inputs         : " + inputs);
        System.out.println("  version        : " + version);
        System.out.println("  releases       : " + (releases == null ? "<none>" : releases));
        System.out.println("  ig-base        : " + igBase);
        System.out.println("  output         : " + output);
        System.out.println("  only           : " + (only == null ? "<all>" : only));
        System.out.println("  dryRun         : " + dryRun);
        System.out.println("  emitExtensions : " + emitExtensions);
        if (emitExtensions) {
            System.out.println("  extensionPkg   : " + extensionPackage);
            System.out.println("  manifest       : " + (extensionManifest == null ? "<none>" : extensionManifest));
        }
        System.out.println();

        Set<String> filter = only == null || only.isBlank()
                ? null
                : java.util.Arrays.stream(only.split(",")).map(String::trim).collect(Collectors.toSet());

        SdBundleReader reader = new SdBundleReader();

        List<SdBundleReader.Entry> allEntries = new ArrayList<>();
        for (Path input : inputs) {
            try {
                List<SdBundleReader.Entry> entries = reader.readEntries(input);
                System.out.printf("  read %s → %d StructureDefinitions%n", input, entries.size());
                allEntries.addAll(entries);
            } catch (IOException e) {
                System.err.println("error: failed to read " + input + ": " + e.getMessage());
                return 1;
            }
        }

        if (emitExtensions) {
            return emitExtensionPipeline(allEntries, filter);
        }

        if (shapes != null) {
            if (version == null) {
                System.err.println("error: --shapes needs --version, the release the table is of");
                return 2;
            }
            for (SdBundleReader.Entry e : allEntries) {
                SdDocument sd = e.document();
                if ((sd.isResource() || sd.isComplexType())
                        && sd.fhirVersion() != null
                        && releaseOf(sd.fhirVersion()) != version) {
                    System.err.println("error: --version " + version + ", but " + sd.name() + " says it is FHIR "
                            + sd.fhirVersion());
                    return 2;
                }
            }
            try {
                int types = ShapeEmitter.write(allEntries, version.name(), shapes);
                System.out.printf("  wrote the shape of %d types of %s to %s%n", types, version, shapes);
                return 0;
            } catch (IOException e) {
                System.err.println("error: failed to write " + shapes + ": " + e.getMessage());
                return 1;
            }
        }

        JavaEmitter emitter = new JavaEmitter(output);
        List<SdDocument> allDocs = new ArrayList<>(allEntries.size());
        for (SdBundleReader.Entry e : allEntries) {
            allDocs.add(e.document());
        }

        // --version is a claim about the input, and is checked: generating R5 classes from an R4
        // bundle by mistake compiles, and reads R5 resources wrong.
        if (version != null) {
            for (SdDocument sd : allDocs) {
                FhirVersion said = releaseOf(sd.fhirVersion());
                // A stated version Forge has no name for (4.3.0) is not the one asked for either.
                if (sd.isResource() && sd.fhirVersion() != null && said != version) {
                    System.err.println("error: --version " + version + ", but " + sd.name() + " says it is FHIR "
                            + sd.fhirVersion());
                    return 2;
                }
            }
        }

        // The same types in each further release, by release and type name.
        Set<String> withRelease = releaseTypes == null || releaseTypes.isBlank()
                ? null
                : java.util.Arrays.stream(releaseTypes.split(","))
                        .map(String::trim)
                        .collect(Collectors.toSet());
        Map<FhirVersion, Map<String, SdDocument>> further = new java.util.TreeMap<>();
        if (releases != null) {
            for (Map.Entry<FhirVersion, Path> release : releases.entrySet()) {
                if (release.getKey() == version) {
                    System.err.println("error: --release " + release.getKey() + " is the release of --input");
                    return 2;
                }
                Map<String, SdDocument> byName = new LinkedHashMap<>();
                try {
                    for (SdBundleReader.Entry e : reader.readEntries(release.getValue())) {
                        SdDocument sd = e.document();
                        if (!sd.isResource() || sd.isAbstract() || !sd.name().equals(sd.type())) {
                            continue; // a profile is not the type's shape
                        }
                        FhirVersion said = releaseOf(sd.fhirVersion());
                        if (sd.fhirVersion() != null && said != release.getKey()) {
                            System.err.println("error: --release " + release.getKey() + ", but " + sd.name() + " in "
                                    + release.getValue() + " says it is FHIR " + sd.fhirVersion());
                            return 2;
                        }
                        byName.putIfAbsent(sd.name(), sd);
                    }
                } catch (IOException e) {
                    System.err.println("error: failed to read " + release.getValue() + ": " + e.getMessage());
                    return 1;
                }
                System.out.printf(
                        "  read %s → %d resources of %s%n", release.getValue(), byName.size(), release.getKey());
                further.put(release.getKey(), byName);
            }
        }

        // Pass 1 — filter + deduplicate by name. Duplicate SdDocuments with the same name are a
        // real occurrence in FHIR bundles (several example profiles ship as {@code
        // StructureDefinition/ExampleLipidProfile}). Last-one-wins is unsafe, so we keep the
        // first occurrence and drop the rest with a warning.
        Map<String, SdDocument> plan = new LinkedHashMap<>();
        int skippedOther = 0;
        int skippedInvalidName = 0;
        int skippedDuplicates = 0;

        for (SdDocument sd : allDocs) {
            // Phase 2 rule: the generator only emits resources. All complex types are
            // hand-written in forge-core. If any complex-type SD slips through, skip it.
            if (!sd.isResource()) {
                skippedOther++;
                continue;
            }
            if (sd.isAbstract()) {
                skippedOther++;
                continue;
            }
            if (filter != null && !filter.contains(sd.name())) {
                skippedOther++;
                continue;
            }
            if (!isValidJavaClassName(sd.name())) {
                System.err.println("  skipped (invalid Java class name): " + sd.name());
                skippedInvalidName++;
                continue;
            }
            if (plan.containsKey(sd.name())) {
                System.err.println("  skipped (duplicate name, keeping first): " + sd.name());
                skippedDuplicates++;
                continue;
            }
            plan.put(sd.name(), sd);
        }

        // Pass 2 — build the set of class names Forge will be able to resolve after this run.
        // This is the union of (a) hand-written types that already live in forge-core and
        // (b) every StructureDefinition we intend to emit in this run. Fields whose type falls
        // outside this set are silently dropped by JavaEmitter.
        // A resource type a newer release than --input adds (R6's DeviceAlert) is emitted with that
        // release alone: its abstract class and that release's class. A type only an older release
        // has (R4's Media) is not modelled: it is converted to and from Basic.
        Map<String, SdDocument> newer = new LinkedHashMap<>();
        if (version != null) {
            for (Map.Entry<FhirVersion, Map<String, SdDocument>> release : further.entrySet()) {
                if (release.getKey().ordinal() <= version.ordinal()) {
                    continue;
                }
                for (SdDocument sd : release.getValue().values()) {
                    if (!plan.containsKey(sd.name())
                            && !newer.containsKey(sd.name())
                            && (filter == null || filter.contains(sd.name()))
                            && (withRelease == null || withRelease.contains(sd.name()))
                            && isValidJavaClassName(sd.name())) {
                        newer.put(sd.name(), sd);
                    }
                }
            }
        }

        Set<String> knowableTypes = new HashSet<>(HAND_WRITTEN_TYPES);
        knowableTypes.addAll(plan.keySet());
        knowableTypes.addAll(newer.keySet());

        int written = 0;
        int skippedHandWritten = 0;
        List<String> leftOut = new ArrayList<>();

        try {
            if (!dryRun) {
                Files.createDirectories(output);
            }
            for (SdDocument sd : plan.values()) {
                Map<String, SdDocument> inReleases = new LinkedHashMap<>();
                for (Map.Entry<FhirVersion, Map<String, SdDocument>> release : further.entrySet()) {
                    if (withRelease != null && !withRelease.contains(sd.name())) {
                        continue;
                    }
                    SdDocument there = release.getValue().get(sd.name());
                    if (there == null && RELEASE_NAMES.containsKey(release.getKey())) {
                        // The type under the name that release gives it: R4's DeviceUseStatement.
                        String named = RELEASE_NAMES.get(release.getKey()).get(sd.name());
                        there = named == null ? null : release.getValue().get(named);
                    }
                    if (there == null) {
                        System.out.println("  " + sd.name() + ": not in " + release.getKey());
                        continue;
                    }
                    inReleases.put(release.getKey().name(), there);
                    System.out.println("  " + sd.name() + "." + release.getKey() + ": "
                            + (sd.elements().equals(there.elements())
                                    ? "the same shape as " + version
                                    : "another shape than " + version));
                    if (!emitter.wouldPreserveHandWritten(sd)) {
                        JavaEmitter.leftOut(there, knowableTypes)
                                .forEach(line -> leftOut.add(release.getKey() + " " + line));
                    }
                }
                if (!emitter.wouldPreserveHandWritten(sd)) {
                    leftOut.addAll(JavaEmitter.leftOut(sd, knowableTypes));
                }
                if (dryRun) {
                    if (emitter.wouldPreserveHandWritten(sd)) {
                        System.out.println("  would skip hand-written " + sd.name());
                        skippedHandWritten++;
                    } else {
                        System.out.println("  would emit " + sd.name() + " (" + sd.kind() + ")");
                        written++;
                    }
                    continue;
                }
                boolean didWrite = emitter.emit(sd, knowableTypes, inReleases);
                if (didWrite) {
                    written++;
                    System.out.println("  emitted " + sd.name());
                } else {
                    skippedHandWritten++;
                    if (!inReleases.isEmpty()) {
                        System.out.println("  " + sd.name() + " is hand-written: its release classes are too");
                    }
                }
            }
            for (SdDocument sd : newer.values()) {
                leftOut.addAll(JavaEmitter.leftOut(sd, knowableTypes));
                if (dryRun) {
                    System.out.println(
                            "  would emit " + sd.name() + " (only " + releaseOf(sd.fhirVersion()) + " has it)");
                    written++;
                    continue;
                }
                if (emitter.emit(sd, knowableTypes, Map.of())) {
                    written++;
                    System.out.println("  emitted " + sd.name() + " (only " + releaseOf(sd.fhirVersion()) + " has it)");
                }
            }
        } catch (IOException e) {
            System.err.println("error: emit failed: " + e.getMessage());
            return 1;
        }

        // What the generated classes will not hold. Said here, so that it is not a round trip that
        // finds it.
        if (!leftOut.isEmpty()) {
            System.out.println();
            System.out.println("Left out of the generated classes (" + leftOut.size() + " elements):");
            leftOut.forEach(line -> System.out.println("  " + line));
        }

        System.out.println();
        System.out.printf(
                "Done. Written: %d, skipped hand-written: %d, skipped duplicates: %d, "
                        + "skipped invalid: %d, skipped other: %d%n",
                written, skippedHandWritten, skippedDuplicates, skippedInvalidName, skippedOther);
        return 0;
    }

    /**
     * The resource types a release names otherwise than the release Forge is generated from: the
     * base's name → the release's. From HL7's cross-version element maps; {@code ResourceTypes}
     * in forge-core reads and writes the release class under that name.
     */
    static final Map<FhirVersion, Map<String, String>> RELEASE_NAMES =
            Map.of(FhirVersion.R4, Map.of("DeviceUsage", "DeviceUseStatement", "RequestOrchestration", "RequestGroup"));

    /**
     * Simple names of every type that ships in {@code forge-core} and is registered through
     * {@code ForgeCoreBootstrap}. Populated manually and kept in sync by
     * {@code HandWrittenTypeDriftTest}.
     *
     * <p>Most entries are hand-written, but a handful of {@code @Generated("forge-gen")}
     * resources are also listed here when they serve as base classes for IG profiles
     * (Encounter, Observation, EpisodeOfCare, HealthcareService, RelatedPerson). Registering
     * them keeps profile-URL → base-class resolution coherent and satisfies the drift guard
     * without needing to introduce a second set.
     */
    static final Set<String> HAND_WRITTEN_TYPES = Set.of(
            // Base types
            "Any",
            "Element",
            "BackboneElement",
            "LocalizedName",
            "Extension",
            // Quantity family
            "Quantity",
            "Age",
            "Count",
            "Distance",
            "Duration",
            "SimpleQuantity",
            "MoneyQuantity",
            // Money / Range / Ratio
            "Money",
            "MonetaryComponent",
            "Range",
            "Ratio",
            "RatioRange",
            "SampledData",
            // Common clinical datatypes
            "Identifier",
            "HumanName",
            "Address",
            "ContactPoint",
            "ContactDetail",
            "ExtendedContactDetail",
            "VirtualServiceDetail",
            "CodeableConcept",
            "CodeableReference",
            "Coding",
            "Period",
            // Dates that keep the precision they came with
            "FhirDate",
            "FhirDateTime",
            "DateTimeWithPrecision",
            "Reference",
            "Meta",
            "Attachment",
            "Narrative",
            "Annotation",
            "Signature",
            // Metadata datatypes
            "Availability",
            "DataRequirement",
            "Expression",
            "ParameterDefinition",
            "RelatedArtifact",
            "UsageContext",
            "TriggerDefinition",
            "Contributor",
            // Medicinal product datatypes
            "MarketingStatus",
            "ProductShelfLife",
            "ProdCharacteristic",
            "SubstanceAmount",
            "Population",
            // Timing + Dosage + ElementDefinition
            "Timing",
            "Dosage",
            "ElementDefinition",
            // R6 datatypes
            "DosageCondition",
            "DosageDetails",
            "DosageSafety",
            "RelativeTime",
            // HelexEMR-original datatypes
            "ReferenceRange",
            // Helex-original resources
            "SlotType",
            "Space",
            // Clinical resources
            "Resource",
            "DomainResource",
            "Patient",
            "Practitioner",
            "PractitionerRole",
            "Organization",
            "Location",
            // Generated clinical resources that also ship as registered base classes for IG
            // profiles (EE Base, EE MPI).
            "Encounter",
            "EpisodeOfCare",
            "HealthcareService",
            "Observation",
            "RelatedPerson",
            // terminology resources
            "CodeSystem",
            "ValueSet",
            "ConceptMap",
            "NamingSystem",
            "TerminologyCapabilities",
            // security / audit resources
            "Provenance",
            "Consent",
            "AuditEvent",
            "Permission",
            // structural / conformance resources
            "StructureDefinition",
            "CapabilityStatement",
            "ImplementationGuide",
            "SearchParameter",
            "MessageDefinition",
            "OperationDefinition",
            "CompartmentDefinition",
            "StructureMap",
            "GraphDefinition",
            // Knowledge artifacts (R5-shaped, hand-written) + the hand-maintained Questionnaire
            "PlanDefinition",
            "ActivityDefinition",
            "Library",
            "Questionnaire",
            // The R5 evidence family (R5-shaped, hand-written)
            "Evidence",
            "EvidenceVariable",
            "Citation",
            "ArtifactAssessment",
            // Document and population resources (R5-shaped, hand-written)
            "Composition",
            "DocumentReference",
            "Group",
            // Wire-format containers (R5-shaped, hand-written): typed entry / issue / parameter
            "Bundle",
            "OperationOutcome",
            "Parameters",
            // HelexEMR IG extensions (MPI.00 Patient surface) — HelexEMR-specific only;
            // patient-animal uses hl7.PatientAnimalExtension instead of a helex-namespaced
            // duplicate.
            "PatientTypeExtension",
            "AnonymousServiceCategoryExtension",
            "MotherGivenNameExtension",
            "PatronymicNameExtension");

    /**
     * Extension emission pipeline. Filters the loaded entries to Extension SDs, emits one Java
     * class per extension via {@link ExtensionEmitter}, and optionally writes a
     * {@code name\turl} manifest for downstream bootstrap registration.
     */
    private Integer emitExtensionPipeline(List<SdBundleReader.Entry> entries, Set<String> filter) {
        ExtensionEmitter emitter = new ExtensionEmitter(output, extensionPackage);

        int written = 0;
        int preserved = 0;
        int skippedNonExtension = 0;
        int skippedOther = 0;
        java.util.LinkedHashMap<String, String> manifest = new java.util.LinkedHashMap<>();

        try {
            if (!dryRun) {
                Files.createDirectories(output);
            }
            for (SdBundleReader.Entry e : entries) {
                SdDocument sd = e.document();
                if (sd.name() == null) {
                    skippedOther++;
                    continue;
                }
                if (!"Extension".equals(sd.type())) {
                    skippedNonExtension++;
                    continue;
                }
                if (filter != null && !filter.contains(sd.name())) {
                    skippedOther++;
                    continue;
                }
                if (dryRun) {
                    System.out.println("  would emit extension " + sd.name());
                    written++;
                    continue;
                }
                ExtensionEmitter.Result r = emitter.emit(sd, e.raw());
                switch (r.kind()) {
                    case WRITTEN -> {
                        written++;
                        System.out.println("  emitted " + r.className());
                        manifest.put(r.className(), r.url());
                    }
                    case PRESERVED -> {
                        preserved++;
                        System.out.println("  preserved hand-written " + r.className());
                    }
                    case SKIPPED -> {
                        skippedOther++;
                        System.out.println("  skipped " + sd.name() + " (" + r.reason() + ")");
                    }
                }
            }

            if (!dryRun && extensionManifest != null && !manifest.isEmpty()) {
                Files.createDirectories(extensionManifest.toAbsolutePath().getParent());
                StringBuilder sb = new StringBuilder("# name\turl\n");
                for (var e : manifest.entrySet()) {
                    sb.append(e.getKey()).append('\t').append(e.getValue()).append('\n');
                }
                Files.writeString(extensionManifest, sb.toString());
                System.out.println("  manifest -> " + extensionManifest);
            }
        } catch (IOException ioe) {
            System.err.println("error: emit failed: " + ioe.getMessage());
            return 1;
        }

        System.out.println();
        System.out.printf(
                "Done. Extensions written: %d, preserved: %d, skipped-non-extension: %d, skipped-other: %d%n",
                written, preserved, skippedNonExtension, skippedOther);
        return 0;
    }

    /**
     * Where output goes without {@code --output}: the source root of the module that owns the
     * package. The HL7 standard extensions ({@code --extension-package org.helex.forge.extension.hl7})
     * belong to {@code forge-hl7-extensions}, which registers them through its
     * {@code HL7ExtensionsBootstrap}; extensions of an Estonian IG
     * ({@code --extension-package org.helex.forge.ee.*}) to {@code forge-ee}, which registers them
     * through its {@code EeBootstrap}; everything else to {@code forge-core}.
     */
    static Path defaultOutput(boolean emitExtensions, String extensionPackage) {
        if (emitExtensions && extensionPackage.equals("org.helex.forge.extension.hl7")) {
            return Path.of("forge-hl7-extensions/src/main/java");
        }
        if (emitExtensions
                && (extensionPackage.equals("org.helex.forge.ee")
                        || extensionPackage.startsWith("org.helex.forge.ee."))) {
            return Path.of("forge-ee/src/main/java");
        }
        return Path.of("forge-core/src/main/java");
    }

    /** The release a {@code fhirVersion} ({@code 4.0.1}, {@code 5.0.0}) is of; {@code null} when it is none Forge names. */
    static FhirVersion releaseOf(String fhirVersion) {
        if (fhirVersion == null) {
            return null;
        }
        if (fhirVersion.startsWith("4.0")) {
            return FhirVersion.R4;
        }
        if (fhirVersion.startsWith("5.")) {
            return FhirVersion.R5;
        }
        if (fhirVersion.startsWith("6.")) {
            return FhirVersion.R6;
        }
        return null;
    }

    /**
     * Validate that a StructureDefinition name can be used verbatim as a Java class name.
     *
     * <p>Some FHIR profiles have descriptive names with spaces, hyphens, or other non-identifier
     * characters (for example {@code "DataElement constraint on ElementDefinition data type"}).
     * These cannot be emitted without a rename table — silently skipping them is safer than
     * crashing.
     */
    static boolean isValidJavaClassName(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        if (!Character.isJavaIdentifierStart(name.charAt(0))) {
            return false;
        }
        for (int i = 1; i < name.length(); i++) {
            if (!Character.isJavaIdentifierPart(name.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int exit = new CommandLine(new ForgeGenerator()).execute(args);
        System.exit(exit);
    }
}
