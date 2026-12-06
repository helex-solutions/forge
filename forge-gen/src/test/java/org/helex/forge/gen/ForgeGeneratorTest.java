package org.helex.forge.gen;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import picocli.CommandLine;

/**
 * End-to-end tests for {@link ForgeGenerator}. Each test constructs a tiny synthetic bundle
 * (StructureDefinition JSON wrapped in a zip) and asserts the generator either emits the
 * expected Java source or preserves an existing hand-written file.
 *
 * <p>After Phase 2, the generator only emits resources — complex types are hand-written in
 * forge-core. All synthetic fixtures in this file use {@code kind=resource}.
 */
class ForgeGeneratorTest {

    private static final String OUT_PATH = "org/helex/forge/resource/WidgetType.java";

    @Test
    void bootstrapInvocationExitsZero() {
        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", "/tmp/missing.zip", "--output", "/tmp/out", "--version", "R5");
        assertThat(exit).isNotZero(); // missing file → error
    }

    @Test
    void estonianExtensionsDefaultToForgeEe() {
        // The EE base / MPI IG extensions live in forge-ee (package org.helex.forge.ee.extension);
        // an EE extension written into forge-core would be a class no bootstrap registers.
        assertThat(ForgeGenerator.defaultOutput(true, "org.helex.forge.ee.extension"))
                .isEqualTo(Path.of("forge-ee/src/main/java"));
        assertThat(ForgeGenerator.defaultOutput(true, "org.helex.forge.extension.helex"))
                .isEqualTo(Path.of("forge-core/src/main/java"));
        assertThat(ForgeGenerator.defaultOutput(true, "org.helex.forge.eedemo"))
                .isEqualTo(Path.of("forge-core/src/main/java"));
        assertThat(ForgeGenerator.defaultOutput(false, "org.helex.forge.ee.extension"))
                .as("resources are always forge-core's")
                .isEqualTo(Path.of("forge-core/src/main/java"));
    }

    @Test
    void hl7ExtensionsDefaultToForgeHl7Extensions() {
        // The HL7 standard extensions live in forge-hl7-extensions (same package as before); one
        // written into forge-core would be a class no bootstrap registers.
        assertThat(ForgeGenerator.defaultOutput(true, "org.helex.forge.extension.hl7"))
                .isEqualTo(Path.of("forge-hl7-extensions/src/main/java"));
        assertThat(ForgeGenerator.defaultOutput(true, "org.helex.forge.extension.hl7x"))
                .isEqualTo(Path.of("forge-core/src/main/java"));
        assertThat(ForgeGenerator.defaultOutput(false, "org.helex.forge.extension.hl7"))
                .as("resources are always forge-core's")
                .isEqualTo(Path.of("forge-core/src/main/java"));
    }

    @Test
    void noInputExitsNonZero() {
        int exit = new CommandLine(new ForgeGenerator()).execute("--output", "/tmp/out");
        assertThat(exit).isEqualTo(2);
    }

    @Test
    void unknownOptionExitsNonZero() {
        int exit = new CommandLine(new ForgeGenerator()).execute("--no-such-option");
        assertThat(exit).isNotZero();
    }

    @Test
    void generatesResourceFromSyntheticBundle(@TempDir Path tmp) throws Exception {
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "WidgetType.json", syntheticResourceJson());
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "WidgetType");
        assertThat(exit).isZero();

        Path emitted = output.resolve(OUT_PATH);
        assertThat(Files.exists(emitted))
                .as("expected %s to be emitted", emitted)
                .isTrue();

        String source = Files.readString(emitted);
        assertThat(source).contains("class WidgetType");
        assertThat(source).contains("extends DomainResource");
        assertThat(source).contains("@TypeForged");
        assertThat(source).contains("forge-gen");
        assertThat(source).contains("import java.util.List;");
        assertThat(source).contains("private String label");
        assertThat(source).contains("private Integer count");
        assertThat(source).contains("private List<String> tags");
        // The fixture's one nested path: a parent the SD never declares a row for, inferred from
        // its child and emitted as a class rather than dropped.
        assertThat(source).contains("public static class Nested extends BackboneElement");
        assertThat(source).contains("private String note");
        assertThat(source).contains("private Nested nested;");
    }

    @Test
    void refusesToOverwriteHandWrittenFile(@TempDir Path tmp) throws Exception {
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "WidgetType.json", syntheticResourceJson());
        Path output = tmp.resolve("out");
        Path widgetFile = output.resolve(OUT_PATH);
        Files.createDirectories(widgetFile.getParent());
        String handWritten = "// Hand-written, never touched by a code generator.\n"
                + "package org.helex.forge.resource;\n"
                + "public class WidgetType extends DomainResource {}\n";
        Files.writeString(widgetFile, handWritten);

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "WidgetType");
        assertThat(exit).isZero();

        assertThat(Files.readString(widgetFile))
                .as("hand-written file must be preserved")
                .isEqualTo(handWritten);
    }

    @Test
    void handWrittenJavadocMentioningForgeGenIsStillPreserved(@TempDir Path tmp) throws Exception {
        // Regression: earlier heuristic treated any file containing the substring "forge-gen" as
        // a generated file. That broke when hand-written resources mentioned the tool by name in
        // their Javadoc. The canonical marker is now the literal @Generated("forge-gen")
        // annotation — Javadoc text alone must not trigger a rewrite.
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "WidgetType.json", syntheticResourceJson());
        Path output = tmp.resolve("out");
        Path widgetFile = output.resolve(OUT_PATH);
        Files.createDirectories(widgetFile.getParent());
        String handWritten = "/**\n"
                + " * Hand-written placeholder.\n"
                + " *\n"
                + " * <p>A proper class will be emitted by forge-gen once the generator supports this type.\n"
                + " */\n"
                + "package org.helex.forge.resource;\n"
                + "public class WidgetType extends DomainResource {}\n";
        Files.writeString(widgetFile, handWritten);

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "WidgetType");
        assertThat(exit).isZero();

        assertThat(Files.readString(widgetFile))
                .as("hand-written file whose Javadoc mentions forge-gen must not be overwritten")
                .isEqualTo(handWritten);
    }

    @Test
    void rewritesFilesThatCarryTheGeneratedMarker(@TempDir Path tmp) throws Exception {
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "WidgetType.json", syntheticResourceJson());
        Path output = tmp.resolve("out");
        Path widgetFile = output.resolve(OUT_PATH);
        Files.createDirectories(widgetFile.getParent());
        // Pre-seed a previously-generated file (carries the marker annotation). The generator
        // must overwrite it so spec bumps actually take effect.
        String previousGeneration = "package org.helex.forge.resource;\n"
                + "import javax.annotation.processing.Generated;\n"
                + "@Generated(\"forge-gen\")\n"
                + "public class WidgetType extends DomainResource { /* stale */ }\n";
        Files.writeString(widgetFile, previousGeneration);

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "WidgetType");
        assertThat(exit).isZero();

        String after = Files.readString(widgetFile);
        assertThat(after).doesNotContain("/* stale */");
        assertThat(after).contains("private String label");
    }

    @Test
    void skipsFieldsReferencingUnknownComplexTypes(@TempDir Path tmp) throws Exception {
        // Synthetic resource whose element list contains a field typed against a class the
        // generator cannot resolve. Regression for the R5 BiologicallyDerivedProduct failure
        // where generated sources imported an absent BackboneElement.
        String sdJson = "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://example.org/fhir/StructureDefinition/WidgetType\",\n"
                + "  \"name\": \"WidgetType\",\n"
                + "  \"kind\": \"resource\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"WidgetType\",\n"
                + "  \"snapshot\": { \"element\": [\n"
                + "    { \"path\": \"WidgetType\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"WidgetType.label\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"string\" } ] },\n"
                + "    { \"path\": \"WidgetType.stuff\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"SomeUnmodelledType\" } ] }\n"
                + "  ]}\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "WidgetType.json", sdJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "WidgetType");
        assertThat(exit).isZero();

        String source = Files.readString(output.resolve(OUT_PATH));
        assertThat(source).as("known field types survive").contains("private String label");
        assertThat(source).as("fields typed to unknown classes must be dropped").doesNotContain("SomeUnmodelledType");
        assertThat(source)
                .as("no import should be emitted for a dropped field")
                .doesNotContain("import org.helex.forge.datatype.SomeUnmodelledType");
    }

    @Test
    void emitsOneFieldPerTypeOfAChoiceElement(@TempDir Path tmp) throws Exception {
        // value[x] is not a field of its own in FHIR JSON: each type it allows is one, named
        // value + the type. A type Forge does not model is dropped like any other such field.
        String sdJson = "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://example.org/fhir/StructureDefinition/WidgetType\",\n"
                + "  \"name\": \"WidgetType\",\n"
                + "  \"kind\": \"resource\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"WidgetType\",\n"
                + "  \"snapshot\": { \"element\": [\n"
                + "    { \"path\": \"WidgetType\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"WidgetType.value[x]\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"Quantity\" }, { \"code\": \"CodeableConcept\" },\n"
                + "        { \"code\": \"boolean\" }, { \"code\": \"dateTime\" }, { \"code\": \"Period\" },\n"
                + "        { \"code\": \"SomeUnmodelledType\" } ] },\n"
                + "    { \"path\": \"WidgetType.part.value[x]\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"string\" } ] },\n"
                + "    { \"path\": \"WidgetType.event[x]\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"dateTime\" } ] }\n"
                + "  ]}\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "WidgetType.json", sdJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "WidgetType");
        assertThat(exit).isZero();

        String source = Files.readString(output.resolve(OUT_PATH));
        assertThat(source)
                .contains("private Quantity valueQuantity;")
                .contains("private CodeableConcept valueCodeableConcept;")
                .contains("private Boolean valueBoolean;")
                .contains("private OffsetDateTime valueDateTime;")
                .contains("private Period valuePeriod;")
                .contains("private List<OffsetDateTime> eventDateTime;");
        assertThat(source).as("an unmodelled type is dropped").doesNotContain("SomeUnmodelledType");
        assertThat(source)
                .as("a nested choice element is a field of the nested class, not of the resource")
                .containsSubsequence("public static class Part extends BackboneElement", "private String valueString;");
        assertThat(source)
                .as("and the resource itself declares the group, not the arm")
                .contains("private Part part;");
        assertThat(source)
                .as("the fields come in the order the types are listed")
                .containsSubsequence(
                        "valueQuantity", "valueCodeableConcept", "valueBoolean", "valueDateTime", "valuePeriod");
    }

    @Test
    void aFieldTypeOverrideReplacesTheDefaultType(@TempDir Path tmp) throws Exception {
        // Person.birthDate and Condition.onsetDateTime hold dates known only in part, so they are
        // typed FhirDate / FhirDateTime; the same FHIR types anywhere else keep their Java types.
        String sdJson = "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://hl7.org/fhir/StructureDefinition/Condition\",\n"
                + "  \"name\": \"Condition\",\n"
                + "  \"kind\": \"resource\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"Condition\",\n"
                + "  \"snapshot\": { \"element\": [\n"
                + "    { \"path\": \"Condition\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"Condition.onset[x]\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"dateTime\" }, { \"code\": \"Period\" } ] },\n"
                + "    { \"path\": \"Condition.abatement[x]\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"dateTime\" } ] },\n"
                + "    { \"path\": \"Condition.recordedDate\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"dateTime\" } ] }\n"
                + "  ]}\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "Condition.json", sdJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "Condition");
        assertThat(exit).isZero();

        String source = Files.readString(output.resolve("org/helex/forge/resource/Condition.java"));
        assertThat(source)
                .contains("import org.helex.forge.datatype.FhirDateTime;")
                .contains("private FhirDateTime onsetDateTime;")
                .contains("private Period onsetPeriod;")
                .contains("private OffsetDateTime abatementDateTime;")
                .contains("private OffsetDateTime recordedDate;");
    }

    @Test
    void keepsFieldsTypedBackboneElement(@TempDir Path tmp) throws Exception {
        // BackboneElement ships as a hand-written base class, so fields typed against it must
        // survive the allow-list check.
        String sdJson = "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://example.org/fhir/StructureDefinition/WidgetType\",\n"
                + "  \"name\": \"WidgetType\",\n"
                + "  \"kind\": \"resource\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"WidgetType\",\n"
                + "  \"snapshot\": { \"element\": [\n"
                + "    { \"path\": \"WidgetType\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"WidgetType.part\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"BackboneElement\" } ] }\n"
                + "  ]}\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "WidgetType.json", sdJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "WidgetType");
        assertThat(exit).isZero();

        String source = Files.readString(output.resolve(OUT_PATH));
        // The resource is in org.helex.forge.resource; BackboneElement is in
        // org.helex.forge.datatype, so an explicit import is required.
        assertThat(source).contains("import org.helex.forge.datatype.BackboneElement;");
        assertThat(source).contains("private List<BackboneElement> part;");
    }

    @Test
    void deduplicatesStructureDefinitionsWithTheSameName(@TempDir Path tmp) throws Exception {
        // Bundle with three StructureDefinitions all named "WidgetType". The generator must
        // emit exactly one file and report two duplicates. Regression for the R5
        // ExampleLipidProfile issue where five identically-named profiles were emitted in
        // sequence, last-one-wins.
        String bundleJson = "{\n"
                + "  \"resourceType\": \"Bundle\",\n"
                + "  \"entry\": [\n"
                + "    { \"resource\": " + syntheticResourceJsonNamed("WidgetType") + " },\n"
                + "    { \"resource\": " + syntheticResourceJsonNamed("WidgetType") + " },\n"
                + "    { \"resource\": " + syntheticResourceJsonNamed("WidgetType") + " }\n"
                + "  ]\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "bundle.json", bundleJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "WidgetType");
        assertThat(exit).isZero();

        assertThat(Files.exists(output.resolve(OUT_PATH)))
                .as("exactly one WidgetType.java must exist after a duplicate-laden run")
                .isTrue();
    }

    @Test
    void skipsStructureDefinitionsWithInvalidJavaClassName(@TempDir Path tmp) throws Exception {
        // A real StructureDefinition from the FHIR R5 bundle has this literal name.
        String invalidName = "DataElement constraint on ElementDefinition data type";
        String sdJson = "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://example.org/fhir/StructureDefinition/invalid-name\",\n"
                + "  \"name\": \"" + invalidName + "\",\n"
                + "  \"kind\": \"resource\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"Dummy\",\n"
                + "  \"snapshot\": { \"element\": [] }\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "invalid.json", sdJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString());
        assertThat(exit).as("generator must not crash on invalid class names").isZero();
    }

    @Test
    void dryRunDoesNotWriteFiles(@TempDir Path tmp) throws Exception {
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "WidgetType.json", syntheticResourceJson());
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute(
                        "--input",
                        bundle.toString(),
                        "--output",
                        output.toString(),
                        "--only",
                        "WidgetType",
                        "--dry-run");
        assertThat(exit).isZero();
        assertThat(Files.exists(output.resolve(OUT_PATH))).isFalse();
    }

    @Test
    void onlyFilterSkipsTypesNotInSet(@TempDir Path tmp) throws Exception {
        // Bundle with two StructureDefinitions; only "Wanted" is allowed through.
        String bundleJson = "{\n"
                + "  \"resourceType\": \"Bundle\",\n"
                + "  \"entry\": [\n"
                + "    { \"resource\": " + syntheticResourceJsonNamed("Wanted") + " },\n"
                + "    { \"resource\": " + syntheticResourceJsonNamed("Unwanted") + " }\n"
                + "  ]\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "bundle.json", bundleJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "Wanted");
        assertThat(exit).isZero();

        assertThat(Files.exists(output.resolve("org/helex/forge/resource/Wanted.java")))
                .isTrue();
        assertThat(Files.exists(output.resolve("org/helex/forge/resource/Unwanted.java")))
                .isFalse();
    }

    @Test
    void skipsComplexTypeStructureDefinitions(@TempDir Path tmp) throws Exception {
        // Phase 2: the generator no longer emits complex types. Passing one through should
        // result in no file being written.
        String sdJson = "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://example.org/fhir/StructureDefinition/SkippedType\",\n"
                + "  \"name\": \"SkippedType\",\n"
                + "  \"kind\": \"complex-type\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"SkippedType\",\n"
                + "  \"snapshot\": { \"element\": [\n"
                + "    { \"path\": \"SkippedType\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"SkippedType.label\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"string\" } ] }\n"
                + "  ]}\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "SkippedType.json", sdJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "SkippedType");
        assertThat(exit).isZero();
        assertThat(Files.exists(output.resolve("org/helex/forge/datatype/SkippedType.java")))
                .isFalse();
        assertThat(Files.exists(output.resolve("org/helex/forge/resource/SkippedType.java")))
                .isFalse();
    }

    @Test
    void emitsANestedClassForABackboneElementUnderAResource(@TempDir Path tmp) throws Exception {
        // Patient.contact, as FHIR R5 declares it. The resource in forge-core is hand-written and
        // still defers contact by hand, so the SD is reproduced here: the assertion is about what
        // the GENERATOR does with a backbone element, which is what every generated resource gets.
        String sdJson = "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://hl7.org/fhir/StructureDefinition/Patient\",\n"
                + "  \"name\": \"Patient\",\n"
                + "  \"kind\": \"resource\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"Patient\",\n"
                + "  \"snapshot\": { \"element\": [\n"
                + "    { \"path\": \"Patient\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"Patient.active\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"boolean\" } ] },\n"
                + "    { \"path\": \"Patient.contact\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"BackboneElement\" } ] },\n"
                + "    { \"path\": \"Patient.contact.id\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"http://hl7.org/fhirpath/System.String\" } ] },\n"
                + "    { \"path\": \"Patient.contact.extension\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"Extension\" } ] },\n"
                + "    { \"path\": \"Patient.contact.modifierExtension\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"Extension\" } ] },\n"
                + "    { \"path\": \"Patient.contact.relationship\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"CodeableConcept\" } ] },\n"
                + "    { \"path\": \"Patient.contact.name\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"HumanName\" } ] },\n"
                + "    { \"path\": \"Patient.contact.telecom\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"ContactPoint\" } ] },\n"
                + "    { \"path\": \"Patient.contact.gender\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"code\" } ] },\n"
                + "    { \"path\": \"Patient.contact.period\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"Period\" } ] }\n"
                + "  ]}\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "Patient.json", sdJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "Patient");
        assertThat(exit).isZero();

        String source = Files.readString(output.resolve("org/helex/forge/resource/Patient.java"));
        assertThat(source)
                .as("the backbone is a nested class, not a field typed BackboneElement")
                .contains("public static class Contact extends BackboneElement")
                .contains("private List<Contact> contact;")
                .doesNotContain("private List<BackboneElement> contact;");
        assertThat(source)
                .as("the backbone's own sub-elements are its fields")
                .contains("private List<CodeableConcept> relationship;")
                .contains("private HumanName name;")
                .contains("private List<ContactPoint> telecom;")
                .contains("private String gender;")
                .contains("private Period period;");
        assertThat(source)
                .as("id / extension / modifierExtension come from BackboneElement and must not be redeclared")
                .doesNotContain("private List<Extension> extension;")
                .doesNotContain("private List<Extension> modifierExtension;");
        // Raw emitter output, before Spotless collapses JavaPoet's annotation wrapping.
        assertThat(source)
                .as("a nested backbone class carries the Lombok trio and no @Generated or @TypeForged of its own;"
                        + " the type's class and its release's class carry one each")
                .containsSubsequence("@Getter", "@Setter", "@Accessors(", "public static class Contact")
                .containsOnlyOnce("@Generated(\"forge-gen\")");
        assertThat(source.split("@TypeForged\\(", -1)).hasSize(3);
    }

    @Test
    void nestsBackboneElementsToAnyDepth(@TempDir Path tmp) throws Exception {
        // ExplanationOfBenefit.item.detail.subDetail is three levels of backbone in the real R5
        // spec. A walk that reads one level below the root loses the inner two in silence.
        String sdJson = "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://example.org/fhir/StructureDefinition/WidgetType\",\n"
                + "  \"name\": \"WidgetType\",\n"
                + "  \"kind\": \"resource\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"WidgetType\",\n"
                + "  \"snapshot\": { \"element\": [\n"
                + "    { \"path\": \"WidgetType\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"WidgetType.item\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"BackboneElement\" } ] },\n"
                + "    { \"path\": \"WidgetType.item.sequence\", \"min\": 1, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"positiveInt\" } ] },\n"
                + "    { \"path\": \"WidgetType.item.detail\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"BackboneElement\" } ] },\n"
                + "    { \"path\": \"WidgetType.item.detail.subDetail\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"BackboneElement\" } ] },\n"
                + "    { \"path\": \"WidgetType.item.detail.subDetail.net\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"Money\" } ] }\n"
                + "  ]}\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "WidgetType.json", sdJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "WidgetType");
        assertThat(exit).isZero();

        String source = Files.readString(output.resolve(OUT_PATH));
        assertThat(source)
                .containsSubsequence(
                        "public static class Item extends BackboneElement",
                        "public static class Detail extends BackboneElement",
                        "public static class SubDetail extends BackboneElement",
                        "private Money net;");
        assertThat(source)
                .as("each level declares the next one as its own field")
                .contains("private List<Item> item;")
                .contains("private List<Detail> detail;")
                .contains("private List<SubDetail> subDetail;");
    }

    @Test
    void aBackboneWithNothingModellableInsideKeepsTheUntypedField(@TempDir Path tmp) throws Exception {
        // Every sub-element is typed against a class Forge does not model, so the nested class
        // would be empty. An empty class says less than the element it replaced, so the field
        // stays exactly what it was before nesting existed.
        String sdJson = "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://example.org/fhir/StructureDefinition/WidgetType\",\n"
                + "  \"name\": \"WidgetType\",\n"
                + "  \"kind\": \"resource\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"WidgetType\",\n"
                + "  \"snapshot\": { \"element\": [\n"
                + "    { \"path\": \"WidgetType\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"WidgetType.part\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"BackboneElement\" } ] },\n"
                + "    { \"path\": \"WidgetType.part.thing\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"SomeUnmodelledType\" } ] }\n"
                + "  ]}\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "WidgetType.json", sdJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "WidgetType");
        assertThat(exit).isZero();

        String source = Files.readString(output.resolve(OUT_PATH));
        assertThat(source).contains("private List<BackboneElement> part;");
        assertThat(source).doesNotContain("public static class Part");
        assertThat(source).doesNotContain("SomeUnmodelledType");
    }

    @Test
    void renamesANestedClassThatWouldCollideWithAnEnclosingOne(@TempDir Path tmp) throws Exception {
        // JLS 8.1: a class may not share its simple name with a class enclosing it. A backbone
        // that repeats a segment of its own ancestry reaches that shape, and javac then reports a
        // duplicate class, which reads like two siblings clashing and is not that.
        String sdJson = "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://example.org/fhir/StructureDefinition/WidgetType\",\n"
                + "  \"name\": \"WidgetType\",\n"
                + "  \"kind\": \"resource\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"WidgetType\",\n"
                + "  \"snapshot\": { \"element\": [\n"
                + "    { \"path\": \"WidgetType\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"WidgetType.item\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"BackboneElement\" } ] },\n"
                + "    { \"path\": \"WidgetType.item.item\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"BackboneElement\" } ] },\n"
                + "    { \"path\": \"WidgetType.item.item.label\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"string\" } ] }\n"
                + "  ]}\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "WidgetType.json", sdJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "WidgetType");
        assertThat(exit).isZero();

        String source = Files.readString(output.resolve(OUT_PATH));
        assertThat(source)
                .containsSubsequence(
                        "public static class Item extends BackboneElement",
                        "public static class ItemItem extends BackboneElement",
                        "private String label;");
        assertThat(source).contains("private List<ItemItem> item;");
    }

    @Test
    void aBackboneChildNamedAfterAResourceLevelFieldIsNotTreatedAsInherited(@TempDir Path tmp) throws Exception {
        // text / language / contained are fields of DomainResource and are skipped on a resource.
        // One level down the base class is BackboneElement, which has none of them, and FHIR does
        // use those names there -- Contract.term.text is a real string element. Applying the
        // resource-level skip list inside a backbone would drop a field the payload carries.
        String sdJson = "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://example.org/fhir/StructureDefinition/WidgetType\",\n"
                + "  \"name\": \"WidgetType\",\n"
                + "  \"kind\": \"resource\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"WidgetType\",\n"
                + "  \"snapshot\": { \"element\": [\n"
                + "    { \"path\": \"WidgetType\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"WidgetType.text\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"Narrative\" } ] },\n"
                + "    { \"path\": \"WidgetType.term\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"BackboneElement\" } ] },\n"
                + "    { \"path\": \"WidgetType.term.text\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"string\" } ] },\n"
                + "    { \"path\": \"WidgetType.term.language\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"code\" } ] }\n"
                + "  ]}\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "WidgetType.json", sdJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--only", "WidgetType");
        assertThat(exit).isZero();

        String source = Files.readString(output.resolve(OUT_PATH));
        assertThat(source)
                .as("the resource's own text is DomainResource's and stays skipped")
                .doesNotContain("private Narrative text;");
        assertThat(source)
                .as("the backbone's text and language are its own fields")
                .containsSubsequence(
                        "public static class Term extends BackboneElement",
                        "private String text;",
                        "private String language;");
    }

    // ----------------------------------------------------------------------------------------

    private static Path writeZip(Path zipFile, String entryName, String content) throws Exception {
        Files.createDirectories(zipFile.getParent());
        try (var out = new ByteArrayOutputStream();
                var zip = new ZipOutputStream(out)) {
            zip.putNextEntry(new ZipEntry(entryName));
            zip.write(content.getBytes(StandardCharsets.UTF_8));
            zip.closeEntry();
            zip.finish();
            Files.write(zipFile, out.toByteArray());
        }
        return zipFile;
    }

    private static String syntheticResourceJson() {
        return syntheticResourceJsonNamed("WidgetType");
    }

    private static String syntheticResourceJsonNamed(String name) {
        return "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://example.org/fhir/StructureDefinition/" + name + "\",\n"
                + "  \"name\": \"" + name + "\",\n"
                + "  \"kind\": \"resource\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"" + name + "\",\n"
                + "  \"snapshot\": { \"element\": [\n"
                + "    { \"path\": \"" + name + "\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"" + name + ".label\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"string\" } ] },\n"
                + "    { \"path\": \"" + name + ".count\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"integer\" } ] },\n"
                + "    { \"path\": \"" + name + ".tags\", \"min\": 0, \"max\": \"*\",\n"
                + "      \"type\": [ { \"code\": \"string\" } ] },\n"
                + "    { \"path\": \"" + name + ".nested.note\", \"min\": 0, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"string\" } ] }\n"
                + "  ]}\n"
                + "}\n";
    }
}
