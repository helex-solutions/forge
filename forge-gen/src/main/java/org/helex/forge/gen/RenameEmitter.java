package org.helex.forge.gen;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Stream;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/**
 * Writes the elements R5 holds under another name than R4 as a table, from the element maps of
 * HL7's two cross-version packages ({@code hl7.fhir.uv.xver-r4.r5} and {@code
 * hl7.fhir.uv.xver-r5.r4}): one line per element, its path in R4 and its path in R5.
 *
 * <pre>
 * NutritionOrder.patient	NutritionOrder.subject
 * </pre>
 *
 * An element is in the table only when the two packages agree on it: the map from R4 names that
 * one R5 element and no other, and the map from R5 names the R4 element back, and no other. Where
 * an element was split, merged, or has an extension as its only counterpart, the table says
 * nothing, and {@code org.helex.forge.convert} carries the element as an extension. A choice
 * element is named without its {@code [x]}.
 *
 * <p>One merge is in the table, marked {@code joined} in a third column, by the map from R4 alone
 * (the map from R5 cannot name one element back for it): R4's {@code xCode} and {@code xReference}
 * that the map from R4 names R5's {@code x} for, and nothing else, and no other R4 element for that
 * {@code x} ({@code Procedure.reasonCode} and {@code Procedure.reasonReference}
 * into {@code Procedure.reason}, a {@code CodeableReference}).
 *
 * <pre>
 * Procedure.reasonCode	Procedure.reason	joined
 * </pre>
 */
final class RenameEmitter {

    private static final String R4 = "http://hl7.org/fhir/4.0";
    private static final String R5 = "http://hl7.org/fhir/5.0";

    /** The resource types R4 names otherwise: R5's name → R4's. */
    private static final Map<String, String> R4_TYPE =
            Map.of("DeviceUsage", "DeviceUseStatement", "RequestOrchestration", "RequestGroup");

    private RenameEmitter() {}

    /**
     * @param folders the {@code package} folders of the two cross-version packages, in any order
     * @return how many renamed elements were written
     */
    static int write(List<Path> folders, Path file) throws IOException {
        ObjectMapper json = new ObjectMapper();
        Map<String, Set<String>> fromR4 = new HashMap<>();
        Map<String, Set<String>> fromR5 = new HashMap<>();
        for (Path folder : folders) {
            List<Path> files;
            try (Stream<Path> listed = Files.list(folder)) {
                files = listed.filter(f -> f.getFileName().toString().startsWith("ConceptMap-")
                                && f.getFileName().toString().contains("-element-map-to-"))
                        .sorted()
                        .toList();
            }
            for (Path conceptMap : files) {
                JsonNode map = json.readTree(Files.readAllBytes(conceptMap));
                String source = "";
                for (String named : List.of("sourceScopeUri", "sourceScopeCanonical", "sourceUri", "sourceCanonical")) {
                    source = source.isEmpty() ? map.path(named).asString("") : source;
                }
                Map<String, Set<String>> into = source.startsWith(R4) ? fromR4 : source.startsWith(R5) ? fromR5 : null;
                if (into == null) {
                    continue;
                }
                for (JsonNode group : map.path("group")) {
                    // A group whose target is an extension says where the element is carried, not
                    // which element it became.
                    if (group.path("target").asString("").contains("/extension-")) {
                        continue;
                    }
                    for (JsonNode element : group.path("element")) {
                        for (JsonNode target : element.path("target")) {
                            String code = target.path("code").asString("");
                            if (!code.isEmpty() && !code.startsWith("Extension")) {
                                into.computeIfAbsent(path(element.path("code").asString("")), key -> new HashSet<>())
                                        .add(path(code));
                            }
                        }
                    }
                }
            }
        }
        Map<String, String> renamed = new TreeMap<>();
        for (Map.Entry<String, Set<String>> entry : fromR4.entrySet()) {
            if (entry.getValue().size() != 1) {
                continue;
            }
            String r5 = entry.getValue().iterator().next();
            Set<String> back = fromR5.get(r5);
            if (!r5.equals(entry.getKey()) && back != null && back.equals(Set.of(entry.getKey()))) {
                renamed.put(entry.getKey(), r5);
            }
        }
        // R5 element → every R4 element the map from R4 leads to it; a pair is joined only when those
        // are the pair and each leads there alone.
        Map<String, Set<String>> into = new HashMap<>();
        fromR4.forEach((r4, targets) -> targets.forEach(
                r5 -> into.computeIfAbsent(r5, key -> new HashSet<>()).add(r4)));
        Map<String, String> joined = new TreeMap<>();
        for (Map.Entry<String, Set<String>> entry : into.entrySet()) {
            String r5 = entry.getKey();
            String type = r5.substring(0, r5.indexOf('.'));
            String inR4 = R4_TYPE.getOrDefault(type, type) + r5.substring(type.length());
            Set<String> pair = Set.of(inR4 + "Code", inR4 + "Reference");
            boolean onlyThePair = pair.containsAll(entry.getValue())
                    && entry.getValue().stream().allMatch(r4 -> fromR4.get(r4).equals(Set.of(r5)));
            if (onlyThePair && !renamed.containsValue(r5)) {
                entry.getValue().forEach(r4 -> joined.put(r4, r5));
            }
        }
        List<String> out = new ArrayList<>();
        out.add("# The elements R5 holds under another name than R4: the path in R4, the path in R5;"
                + " joined where R4's xCode and xReference are R5's CodeableReference x.");
        out.add("# Written by forge-gen --renames from the element maps of HL7's two cross-version packages:"
                + " a rename where both agree, a joined pair by the map from R4. Do not edit.");
        renamed.forEach((r4, r5) -> out.add(r4 + "\t" + r5));
        joined.forEach((r4, r5) -> out.add(r4 + "\t" + r5 + "\tjoined"));
        if (file.getParent() != null) {
            Files.createDirectories(file.getParent());
        }
        Files.write(file, out, StandardCharsets.UTF_8);
        return renamed.size() + joined.size();
    }

    private static String path(String code) {
        return code.replace("[x]", "");
    }
}
