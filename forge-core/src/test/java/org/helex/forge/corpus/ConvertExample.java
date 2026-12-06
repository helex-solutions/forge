package org.helex.forge.corpus;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import org.helex.forge.convert.ConversionReport;
import org.helex.forge.convert.ReleaseConverter;
import org.helex.forge.registry.FhirVersion;
import tools.jackson.databind.JsonNode;

/**
 * One resource converted to another release, for looking into a line of the round-trip tables:
 * prints the result, what the conversion reported, what of the result is not of the target release
 * in shape, and what differs after the way back.
 *
 * <pre>./gradlew :forge-core:convertExample -Pfile=Encounter-example.json -Pfrom=R4 -Pto=R5</pre>
 *
 * A file name without a folder is looked up in the examples package of the source release.
 */
public final class ConvertExample {

    private ConvertExample() {}

    public static void main(String[] args) throws IOException {
        if (args.length < 1 || args[0].isBlank()) {
            System.err.println("usage: convertExample -Pfile=<json> [-Pfrom=R4] [-Pto=R5]");
            return;
        }
        FhirVersion from = FhirVersion.valueOf(args.length > 1 ? args[1].toUpperCase(Locale.ROOT) : "R4");
        FhirVersion to = FhirVersion.valueOf(args.length > 2 ? args[2].toUpperCase(Locale.ROOT) : "R5");
        Path file = Path.of(args[0]);
        if (!Files.exists(file)) {
            file = Examples.folder(Examples.examplesPackage(from)).resolve(args[0]);
        }
        String json = Files.readString(file, StandardCharsets.UTF_8);
        ConversionReport report = new ConversionReport();
        String there = ReleaseConverter.convert(json, from, to, report);
        JsonNode converted = JsonDifference.tree(there);
        System.out.println(converted.toPrettyString());
        System.out.println();
        report.notes().forEach(note -> System.out.println(note.kind() + "\t" + note.element() + "\t" + note.detail()));
        List<String> foreign = ReleaseShape.of(to).violations(converted);
        System.out.println("not " + to + " in shape: " + (foreign.isEmpty() ? "nothing" : foreign));
        String back = ReleaseConverter.convert(there, to, from, new ConversionReport());
        List<String> differences = JsonDifference.all(
                JsonDifference.tree(json),
                JsonDifference.tree(back),
                converted.path("resourceType").asString(""));
        System.out.println("differs after the way back: " + (differences.isEmpty() ? "nothing" : differences));
    }
}
