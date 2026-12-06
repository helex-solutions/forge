package org.helex.forge.gen;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Stream;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/**
 * Writes the codes that differ between two FHIR releases as a table, from the ConceptMaps of one
 * of HL7's cross-version packages ({@code hl7.fhir.uv.xver-r4.r5}, {@code hl7.fhir.uv.xver-r5.r4}):
 * for each pair of value sets a map is given for, the codes of the first that are not the same
 * code in the second.
 *
 * <pre>
 * http://hl7.org/fhir/ValueSet/encounter-status	http://hl7.org/fhir/ValueSet/encounter-status
 * 	arrived	planned	narrower
 * 	onleave	on-hold	equivalent
 * </pre>
 *
 * A line that does not start with a tab names the two value sets; the lines after it are a code,
 * the code it maps to (empty for none) and how the two stand: {@code equivalent}, {@code wider}
 * (the target code means more), {@code narrower} (it means less), {@code related}, {@code
 * unmatched}. A code with no line maps to itself. {@code org.helex.forge.convert} translates the
 * codes of required bindings by it.
 */
final class CodeMapEmitter {

    private CodeMapEmitter() {}

    /**
     * @param folder a cross-version package's {@code package} folder
     * @return how many value-set pairs were written
     */
    static int write(Path folder, Path file) throws IOException {
        ObjectMapper json = new ObjectMapper();
        Map<String, Map<String, List<String>>> maps = new TreeMap<>();
        List<Path> files;
        try (Stream<Path> listed = Files.list(folder)) {
            // The element maps are ConceptMaps too; they map paths, not codes (see RenameEmitter).
            files = listed.filter(f -> f.getFileName().toString().startsWith("ConceptMap-")
                            && !f.getFileName().toString().contains("-element-map-to-")
                            && f.getFileName().toString().endsWith(".json"))
                    .sorted()
                    .toList();
        }
        for (Path conceptMap : files) {
            JsonNode map = json.readTree(Files.readAllBytes(conceptMap));
            String source = valueSet(map, "source");
            String target = valueSet(map, "target");
            if (source.isEmpty() || target.isEmpty()) {
                continue;
            }
            Map<String, List<String>> codes =
                    maps.computeIfAbsent(source + "\t" + target, key -> new LinkedHashMap<>());
            for (JsonNode group : map.path("group")) {
                for (JsonNode element : group.path("element")) {
                    String code = element.path("code").asString("");
                    List<String> lines = new ArrayList<>();
                    boolean itself = false;
                    for (JsonNode to : element.path("target")) {
                        String standing = standing(to.path("relationship")
                                .asString(to.path("equivalence").asString("")));
                        String mapped = standing.equals("unmatched")
                                ? ""
                                : to.path("code").asString("");
                        itself |= mapped.equals(code) && standing.equals("equivalent");
                        lines.add("\t" + code + "\t" + mapped + "\t" + standing);
                    }
                    if (lines.isEmpty()) {
                        lines.add("\t" + code + "\t\tunmatched");
                    }
                    // A code that is itself in the other release, and nothing else, needs no line.
                    if (!(itself && lines.size() == 1) && !code.isEmpty()) {
                        codes.computeIfAbsent(code, key -> new ArrayList<>()).addAll(lines);
                    }
                }
            }
        }
        List<String> out = new ArrayList<>();
        out.add("# The codes that differ between two FHIR releases, by the value sets of required bindings:"
                + " code, the code it maps to (empty for none), how the two stand.");
        out.add("# Written by forge-gen --codes from the ConceptMaps of one of HL7's cross-version packages."
                + " Do not edit.");
        int pairs = 0;
        for (Map.Entry<String, Map<String, List<String>>> map : maps.entrySet()) {
            if (map.getValue().isEmpty()) {
                continue;
            }
            pairs++;
            out.add(map.getKey());
            map.getValue().values().forEach(lines -> lines.stream().distinct().forEach(out::add));
        }
        if (file.getParent() != null) {
            Files.createDirectories(file.getParent());
        }
        Files.write(file, out, StandardCharsets.UTF_8);
        return pairs;
    }

    /** The value set a map goes from or to, without its version; R4 and R5 name the element differently. */
    private static String valueSet(JsonNode map, String end) {
        String url = map.path(end + "ScopeUri")
                .asString(map.path(end + "ScopeCanonical")
                        .asString(map.path(end + "Uri")
                                .asString(map.path(end + "Canonical").asString(""))));
        int version = url.indexOf('|');
        // HL7 names a few value sets by release (http://hl7.org/fhir/4.0/ValueSet/resource-types);
        // an element is bound to the one name both releases use.
        return (version < 0 ? url : url.substring(0, version))
                .replaceFirst("^http://hl7\\.org/fhir/\\d\\.\\d/ValueSet/", "http://hl7.org/fhir/ValueSet/");
    }

    /** How a target code stands to the source code, in one vocabulary for R4's and R5's ConceptMap. */
    private static String standing(String said) {
        return switch (said) {
            case "equivalent", "equal" -> "equivalent";
            case "source-is-narrower-than-target", "wider", "subsumes" -> "wider";
            case "source-is-broader-than-target", "narrower", "specializes" -> "narrower";
            case "not-related-to", "unmatched", "disjoint" -> "unmatched";
            default -> "related";
        };
    }
}
