package org.helex.forge.corpus;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import org.helex.forge.convert.ConversionReport;
import org.helex.forge.convert.ReleaseConverter;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.FhirVersion;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;

/**
 * The round-trip corpus for Forge's converters ({@code docs/release-conversion.md} § 7.2): every
 * example HL7 publishes with a release, of a type both releases have, converted to the other
 * release and back and compared with the file.
 *
 * <pre>./gradlew :forge-core:roundTripCorpus</pre>
 *
 * It measures the two ways {@link ReleaseConverter} is called, and writes a table for each, in the
 * columns of the table flint's round-trip corpus writes for HL7's own converters and two more:
 *
 * <ul>
 *   <li>{@code round-trip-json.tsv} — JSON in, JSON out ({@code convert(String, …)}). No Forge
 *       class limits what is kept, so this is the conversion alone.
 *   <li>{@code round-trip.tsv} — between Forge classes ({@code convert(Resource, …)}): the example
 *       is read into the class of its release, converted, written, read into the class of the other
 *       release, converted back and written. What a class does not hold is lost here, so no row can
 *       be better than the same type in {@code read-write-*.tsv}.
 * </ul>
 *
 * and beside them {@code round-trip-carried.tsv}, the elements the first conversion carried as
 * extensions, approximated or dropped.
 *
 * <p>Between the two conversions the resource is checked to be of its release in shape ({@link
 * ReleaseShape}). An example whose intermediate names an element that release has not counts as
 * failed: it was not converted. The two added columns say how much of a row is conversion at all:
 * how many examples are <em>not</em> of the other release as published, and how many needed an
 * extension, an approximation or a drop to get there.
 *
 * <p>Two things differ from flint's run, and both are stricter. There "what it was" is the example
 * as HL7's model of its release writes it; here it is the file as published, because Forge may not
 * depend on that model. And HL7's model cannot hold an element of the other release, where one
 * Forge class serves both — hence the shape check.
 */
public final class RoundTripCorpus {

    private RoundTripCorpus() {}

    /** One way of converting: a resource of one release in wire form to the other, with a report. */
    private interface Way {
        String convert(String json, FhirVersion from, FhirVersion to, ConversionReport report);

        /** Whether a resource of {@code type} can go this way at all: as JSON always; between classes, when Forge has one. */
        default boolean takes(String type, FhirVersion release) {
            return true;
        }
    }

    /** Between Forge classes: read into the class of the release, converted, written. */
    private static final class Classes implements Way {

        private final Map<String, Boolean> modelled = new java.util.HashMap<>();

        @Override
        public String convert(String json, FhirVersion from, FhirVersion to, ConversionReport report) {
            return ForgeMapper.writeResource(
                    ReleaseConverter.convert(ForgeMapper.readResource(json, from), from, to, report));
        }

        @Override
        public boolean takes(String type, FhirVersion release) {
            return modelled.computeIfAbsent(release + " " + type, key -> {
                try {
                    ForgeMapper.readResource("{\"resourceType\":\"" + type + "\"}", release);
                    return true;
                } catch (RuntimeException noClass) {
                    return false;
                }
            });
        }
    }

    public static void main(String[] args) throws IOException {
        Path folder = Path.of(args.length > 0 ? args[0] : "docs/corpus");
        Files.createDirectories(folder);
        // R4 and R5 in the tables named round-trip*; R5 and R6 in round-trip-r6*.
        tables(folder, "", new FhirVersion[] {FhirVersion.R4, FhirVersion.R5});
        tables(folder, "-r6", new FhirVersion[] {FhirVersion.R5, FhirVersion.R6});
    }

    /** The four tables of one pair of releases, each file name with {@code suffix} after {@code round-trip}. */
    private static void tables(Path folder, String suffix, FhirVersion[] pair) throws IOException {
        StringBuilder carried = new StringBuilder("# The round-trip corpus: what the first conversion of each"
                + " example did with the elements that have no place of their own in the other release"
                + " (JSON in, JSON out).\n"
                + "# Written by ./gradlew :forge-core:roundTripCorpus (RoundTripCorpus). Do not edit.\n"
                + "# direction\ttype\twhat\telement\texamples\n");
        Map<String, Integer> absent = new TreeMap<>();
        run(
                folder.resolve("round-trip" + suffix + "-json.tsv"),
                "JSON in, JSON out: ReleaseConverter.convert(String, source, target, report)."
                        + " No Forge class limits what is kept.",
                (json, from, to, report) -> ReleaseConverter.convert(json, from, to, report),
                carried,
                absent,
                pair);
        Files.writeString(
                folder.resolve("round-trip" + suffix + "-carried.tsv"), carried.toString(), StandardCharsets.UTF_8);
        StringBuilder lacking = new StringBuilder("# The round-trip corpus: the elements a release requires that"
                + " the converted examples of the other release have nothing for (JSON in, JSON out).\n"
                + "# Written by ./gradlew :forge-core:roundTripCorpus (RoundTripCorpus). Do not edit.\n"
                + "# direction\telement, in the release converted to\texamples\n");
        absent.forEach(
                (line, count) -> lacking.append(line).append('\t').append(count).append('\n'));
        Files.writeString(
                folder.resolve("round-trip" + suffix + "-absent.tsv"), lacking.toString(), StandardCharsets.UTF_8);
        run(
                folder.resolve("round-trip" + suffix + ".tsv"),
                "Between Forge classes: read into the class of the release, ReleaseConverter.convert(Resource,"
                        + " source, target, report), written. What a class does not hold is lost.",
                new Classes(),
                null,
                new TreeMap<>(),
                pair);
    }

    /** How {@link ReleaseShape} marks an element the release requires that is not there. */
    private static final String REQUIRED = " (required in ";

    private static void run(
            Path file,
            String what,
            Way way,
            StringBuilder carried,
            Map<String, Integer> absentElements,
            FhirVersion[] pair)
            throws IOException {
        StringBuilder head = new StringBuilder("# The round-trip corpus: every example of a release converted to"
                + " the other and back by Forge's converters, compared with the file.\n"
                + "# Written by ./gradlew :forge-core:roundTripCorpus (RoundTripCorpus). Do not edit.\n"
                + "# "
                + what + "\n"
                + "# Every type both releases have, and every type one release has that HL7 places in the other"
                + " as Basic. The resource in between is checked to be of its release in shape; one that is not"
                + " counts as failed.\n"
                + "# not-other: the examples that are NOT of the other release in shape as published, so that"
                + " handing them through unchanged would be caught. carried: those whose first conversion needed"
                + " an extension, an approximation or a drop. incomplete: those whose resource in between lacks an"
                + " element the other release requires, because the example has nothing for it; they are not"
                + " counted as failed.\n");
        StringBuilder table = new StringBuilder();
        for (FhirVersion from : pair) {
            FhirVersion through = from == pair[0] ? pair[1] : pair[0];
            String direction = name(from) + "-" + name(through) + "-" + name(from);
            Map<String, Tally> tallies = new TreeMap<>();
            Map<String, Integer> notes = new TreeMap<>();
            Map<String, Integer> foreignAsPublished = new TreeMap<>();
            Map<String, Integer> neededACarry = new TreeMap<>();
            Map<String, Integer> incomplete = new TreeMap<>();
            int otherTypes = 0;
            int noClass = 0;
            for (Path example : Examples.of(from)) {
                byte[] bytes = Files.readAllBytes(example);
                JsonNode before;
                try {
                    before = JsonDifference.tree(bytes);
                } catch (JacksonException notJson) {
                    continue;
                }
                String type = before.path("resourceType").asString("");
                if (type.isEmpty()) {
                    continue;
                }
                if (!ReleaseConverter.converts(type, from, through)) {
                    otherTypes++;
                    continue;
                }
                if (!way.takes(type, from)) {
                    noClass++;
                    continue;
                }
                Tally tally = tallies.computeIfAbsent(type, key -> new Tally());
                tally.examples++;
                foreignAsPublished.merge(
                        type, ReleaseShape.of(through).violations(before).isEmpty() ? 0 : 1, Integer::sum);
                try {
                    ConversionReport report = new ConversionReport();
                    String there = way.convert(new String(bytes, StandardCharsets.UTF_8), from, through, report);
                    // An element that is merely absent needed nothing done to it.
                    neededACarry.merge(
                            type,
                            report.notes().stream().allMatch(note -> note.kind() == ConversionReport.Kind.ABSENT)
                                    ? 0
                                    : 1,
                            Integer::sum);
                    report.notes().stream()
                            .map(note ->
                                    type + "\t" + note.kind().name().toLowerCase(Locale.ROOT) + "\t" + note.element())
                            .distinct()
                            .forEach(line -> notes.merge(line, 1, Integer::sum));
                    List<String> foreign = ReleaseShape.of(through).violations(JsonDifference.tree(there));
                    // An element the other release requires and this resource had nothing for is not
                    // a failure to convert: nothing is lost, and no converter may make a value up.
                    List<String> absent = foreign.stream()
                            .filter(violation -> violation.contains(REQUIRED))
                            .toList();
                    if (absent.size() < foreign.size()) {
                        throw new IllegalStateException("not " + through + " in between: "
                                + foreign.stream()
                                        .filter(violation -> !violation.contains(REQUIRED))
                                        .findFirst()
                                        .orElseThrow());
                    }
                    if (!absent.isEmpty()) {
                        incomplete.merge(type, 1, Integer::sum);
                        absent.stream()
                                .map(violation -> violation
                                        .substring(0, violation.indexOf(REQUIRED))
                                        .replace(".contained.", "."))
                                .distinct()
                                .forEach(path -> absentElements.merge(direction + "\t" + path, 1, Integer::sum));
                    }
                    String back = way.convert(there, through, from, new ConversionReport());
                    List<String> differences = JsonDifference.all(before, JsonDifference.tree(back), type);
                    if (differences.isEmpty()) {
                        tally.exact++;
                    } else {
                        tally.changed++;
                        differences.forEach(path -> tally.differences.merge(path, 1, Integer::sum));
                        System.out.println(direction + " " + example.getFileName() + ": " + differences.get(0));
                    }
                } catch (RuntimeException | StackOverflowError failure) {
                    tally.failed++;
                    if (tally.failures.merge(Tally.reason(failure), 1, Integer::sum) == 1) {
                        // The first example of each kind of failure, to look into with convertExample.
                        System.out.println(direction + " " + example.getFileName() + ": " + Tally.reason(failure));
                    }
                }
            }
            int passing = 0;
            int examples = 0;
            int exact = 0;
            int foreign = 0;
            int carrying = 0;
            int lacking = 0;
            for (Map.Entry<String, Tally> entry : tallies.entrySet()) {
                Tally tally = entry.getValue();
                passing += tally.verdict().equals("pass") ? 1 : 0;
                examples += tally.examples;
                exact += tally.exact;
                foreign += foreignAsPublished.get(entry.getKey());
                carrying += neededACarry.getOrDefault(entry.getKey(), 0);
                lacking += incomplete.getOrDefault(entry.getKey(), 0);
                table.append(direction)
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
                        .append(tally.detail())
                        .append('\t')
                        .append(foreignAsPublished.get(entry.getKey()))
                        .append('\t')
                        .append(neededACarry.getOrDefault(entry.getKey(), 0))
                        .append('\t')
                        .append(incomplete.getOrDefault(entry.getKey(), 0))
                        .append('\n');
            }
            String summary = direction + ": " + passing + " of " + tallies.size() + " types pass; " + exact + " of "
                    + examples + " examples came back as they were; " + foreign
                    + " are not " + through + " in shape as published, " + carrying
                    + " needed an extension, an approximation or a drop, " + lacking + " lack in between an element "
                    + through + " requires. Examples of a type not converted to " + through
                    + (through == FhirVersion.R6 || from == FhirVersion.R6
                            // HL7 publishes no cross-version packages for R6, so none goes as Basic.
                            ? " (" + through + " has no such type), left out: "
                            : " (HL7 places it as another type), left out: ")
                    + otherTypes
                    + (noClass > 0 ? "; of a type Forge has no " + from + " class for, left out: " + noClass : "")
                    + ".";
            head.append("# ").append(summary).append('\n');
            System.out.println(file.getFileName() + " " + summary);
            if (carried != null) {
                notes.forEach((line, count) -> carried.append(direction)
                        .append('\t')
                        .append(line)
                        .append('\t')
                        .append(count)
                        .append('\n'));
            }
        }
        head.append("# direction\ttype\texamples\texact\tchanged\tfailed\tverdict"
                + "\twhat changed or failed, most frequent first\tnot-other\tcarried\tincomplete\n");
        Files.writeString(file, head.toString() + table, StandardCharsets.UTF_8);
        System.out.println("written to " + file);
    }

    private static String name(FhirVersion release) {
        return release.name().toLowerCase(Locale.ROOT);
    }
}
