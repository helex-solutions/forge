package org.helex.forge.corpus;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.resource.Resource;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.exc.UnrecognizedPropertyException;
import tools.jackson.databind.json.JsonMapper;

/**
 * What Forge keeps of a resource ({@code docs/release-conversion.md} § 7.1): every example HL7
 * publishes with a release read into Forge classes by {@link ForgeMapper#readResource}, written
 * back by {@link ForgeMapper#writeResource}, and compared with the file by {@link JsonDifference}.
 *
 * <pre>./gradlew :forge-core:readWriteCorpus -Prelease=R5</pre>
 *
 * For R5, the release Forge is generated from, every type is measured. For another release only the
 * types Forge has a class of that release for ({@code Patient.R4}, {@code Encounter.R4}) — the
 * header line says how many it left unmeasured.
 *
 * <p>It rewrites {@code docs/corpus/read-write-r5.tsv} — a line per resource type — and {@code
 * read-write-r5-elements.tsv}, every element that did not come back as it was, across all types.
 * It is a measurement run by hand when the model or the generator changes, not a test: its output
 * is checked in. It is the ceiling a converter between Forge classes can reach, since a converter
 * carries across what the classes hold.
 *
 * <p>Each example is also read by the strict reader, {@link ForgeMapper#strict()}, to see that it
 * refuses exactly the examples that would lose an element, and none that would not.
 */
public final class ReadWriteCorpus {

    /** The reader that fails on an element no field takes. */
    private static final JsonMapper STRICT = ForgeMapper.strict();

    private ReadWriteCorpus() {}

    public static void main(String[] args) throws IOException {
        FhirVersion release = FhirVersion.valueOf(args.length > 0 ? args[0].toUpperCase(Locale.ROOT) : "R5");
        Path folder = Path.of(args.length > 1 ? args[1] : "docs/corpus");
        String name = release.name().toLowerCase(Locale.ROOT);

        Map<String, Tally> tallies = new TreeMap<>();
        Map<String, Integer> refused = new TreeMap<>();
        Map<String, Integer> elements = new TreeMap<>();
        java.util.Set<String> otherTypes = new java.util.TreeSet<>();
        int examples = 0;
        int leftOut = 0;
        int lost = 0;
        int lostAndRefused = 0;
        int refusedInAll = 0;
        int refusedAndFailed = 0;
        for (Path example : Examples.of(release)) {
            byte[] bytes = Files.readAllBytes(example);
            JsonNode before;
            try {
                before = JsonDifference.tree(bytes);
            } catch (JacksonException notJson) {
                System.out.println("not JSON, and left out: " + example.getFileName());
                leftOut++;
                continue;
            }
            String type = before.path("resourceType").asString("");
            if (type.isEmpty()) {
                System.out.println("not a resource, and left out: " + example.getFileName());
                leftOut++;
                continue;
            }
            if (!modelled(type, release)) {
                otherTypes.add(type);
                continue;
            }
            examples++;
            String json = new String(bytes, StandardCharsets.UTF_8);
            if (json.startsWith("\uFEFF")) {
                json = json.substring(1); // a byte order mark is the file's, not the resource's
            }
            Tally tally = tallies.computeIfAbsent(type, key -> new Tally());
            tally.examples++;

            boolean strictRefuses = strictRefuses(json, release);
            if (strictRefuses) {
                refusedInAll++;
                refused.merge(type, 1, Integer::sum);
            }
            try {
                Resource resource = ForgeMapper.readResource(json, release);
                JsonNode after;
                try {
                    after = JsonDifference.tree(ForgeMapper.writeResource(resource));
                } catch (RuntimeException notWritten) {
                    throw new IllegalStateException("written: " + Tally.reason(notWritten), notWritten);
                }
                List<String> differences = JsonDifference.all(before, after, type);
                if (differences.isEmpty()) {
                    tally.exact++;
                } else {
                    tally.changed++;
                    differences.forEach(path -> {
                        tally.differences.merge(path, 1, Integer::sum);
                        elements.merge(path, 1, Integer::sum);
                    });
                    if (differences.stream().anyMatch(path -> path.startsWith("-") || path.startsWith("#"))) {
                        lost++;
                        lostAndRefused += strictRefuses ? 1 : 0;
                    }
                }
            } catch (RuntimeException | StackOverflowError failure) {
                tally.failed++;
                refusedAndFailed += strictRefuses ? 1 : 0;
                tally.failures.merge(
                        failure instanceof IllegalStateException written
                                        && String.valueOf(written.getMessage()).startsWith("written: ")
                                ? written.getMessage()
                                : Tally.reason(failure),
                        1,
                        Integer::sum);
            }
        }

        int exact = tallies.values().stream().mapToInt(t -> t.exact).sum();
        int changed = tallies.values().stream().mapToInt(t -> t.changed).sum();
        int failed = tallies.values().stream().mapToInt(t -> t.failed).sum();
        long passing = tallies.values().stream()
                .filter(t -> t.verdict().equals("pass"))
                .count();
        String summary = Examples.examplesPackage(release) + ": " + examples + " examples of " + tallies.size()
                + " types; " + exact + " exact, " + changed + " changed, " + failed + " failed; " + passing
                + " types pass. Files left out as not a resource: " + leftOut + "."
                + (otherTypes.isEmpty()
                        ? ""
                        : " Not measured: the " + otherTypes.size() + " types Forge has no " + release.name()
                                + " class for.");
        String silent = "Lost without an error (an element of the file that is not in what Forge wrote): "
                + lost + " examples. A strict reader refuses " + lostAndRefused + " of those " + lost + ", and "
                + (refusedInAll - lostAndRefused - refusedAndFailed) + " of the " + (exact + changed - lost)
                + " that lose nothing. Of the " + failed + " that fail to read it stops at an unknown element"
                + " first in " + refusedAndFailed + ".";

        StringBuilder table = new StringBuilder("# Read and write: every example of a release read into Forge"
                + " classes and written back, compared with the file.\n"
                + "# Written by ./gradlew :forge-core:readWriteCorpus -Prelease="
                + release.name() + " (ReadWriteCorpus). Do not edit.\n"
                + "# " + summary + "\n"
                + "# " + silent + "\n"
                + "# strict: the examples a reader that fails on an unknown element stops at one of."
                + " - lost, + added, ~ changed, # a list of another length.\n"
                + "# release\ttype\texamples\texact\tchanged\tfailed\tverdict\tstrict"
                + "\twhat changed or failed, most frequent first\n");
        for (Map.Entry<String, Tally> entry : tallies.entrySet()) {
            Tally tally = entry.getValue();
            table.append(name)
                    .append('\t')
                    .append(entry.getKey())
                    .append('\t')
                    .append(tally.examples)
                    .append('\t')
                    .append(tally.exact)
                    .append('\t')
                    .append(tally.changed)
                    .append('\t')
                    .append(tally.failed)
                    .append('\t')
                    .append(tally.verdict())
                    .append('\t')
                    .append(refused.getOrDefault(entry.getKey(), 0))
                    .append('\t')
                    .append(tally.detail())
                    .append('\n');
        }

        StringBuilder byElement = new StringBuilder("# Read and write: every element that did not come back as"
                + " it was, over all types, most frequent first.\n"
                + "# Written by ./gradlew :forge-core:readWriteCorpus -Prelease="
                + release.name() + " (ReadWriteCorpus). Do not edit.\n"
                + "# - lost, + added, ~ changed, # a list of another length.\n"
                + "# release\telement\texamples\n");
        elements.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .forEach(entry -> byElement
                        .append(name)
                        .append('\t')
                        .append(entry.getKey())
                        .append('\t')
                        .append(entry.getValue())
                        .append('\n'));

        Files.createDirectories(folder);
        Path output = folder.resolve("read-write-" + name + ".tsv");
        Files.writeString(output, table.toString(), StandardCharsets.UTF_8);
        Files.writeString(
                folder.resolve("read-write-" + name + "-elements.tsv"), byElement.toString(), StandardCharsets.UTF_8);
        System.out.println(summary);
        System.out.println(silent);
        System.out.println("written to " + output);
    }

    /**
     * Whether Forge has the type as this release has it: always for the release Forge is generated
     * from, and for another only where the type's class nests one named after it ({@code
     * Encounter.R4}). Reading an R4 resource into an R5 shape would measure something else.
     */
    private static boolean modelled(String type, FhirVersion release) {
        if (release == FhirVersion.R5) {
            return true;
        }
        try {
            Class.forName(Resource.class.getPackageName() + "." + type + "$" + release.name());
            return true;
        } catch (ClassNotFoundException | LinkageError none) {
            return false;
        }
    }

    /** Whether the strict reader refuses a resource for an element no field takes. */
    private static boolean strictRefuses(String json, FhirVersion release) {
        try {
            STRICT.readerFor(Resource.class)
                    .withAttribute(org.helex.forge.jackson.ForgeModule.FHIR_VERSION, release)
                    .readValue(json);
            return false;
        } catch (UnrecognizedPropertyException unknown) {
            return true;
        } catch (RuntimeException | StackOverflowError otherwise) {
            return false; // failed for another reason: the tolerant reader fails on it too, and says so
        }
    }
}
