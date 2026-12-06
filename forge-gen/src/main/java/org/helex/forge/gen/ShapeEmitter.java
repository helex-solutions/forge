package org.helex.forge.gen;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import tools.jackson.databind.JsonNode;

/**
 * Writes the <em>shape</em> of every type of one FHIR release as a table: for each resource and
 * complex type, its elements as JSON carries them — the path, the types allowed, how many, whether
 * the element modifies its resource, and the value set a code must come from.
 *
 * <p>The table is what {@code org.helex.forge.convert} converts by. A converter between two
 * releases has to know both shapes in full, also where a Forge class holds less than its
 * StructureDefinition, so it reads them from here and not off the classes.
 *
 * <pre>
 * Encounter	resource
 * .status	code	1	1	M	http://hl7.org/fhir/ValueSet/encounter-status
 * .statusHistory	BackboneElement	0	*
 * .statusHistory.period	Period	1	1
 * </pre>
 *
 * A line that does not start with a dot opens a type; the lines after it are its elements, by
 * path below the type. The columns of an element are its types joined by {@code |} (or {@code
 * #Questionnaire.item} when it is defined by reference to another element), {@code min}, {@code
 * max}, {@code M} for a modifier, and the value set of a required binding.
 */
final class ShapeEmitter {

    private static final String SYSTEM_TYPE = "http://hl7.org/fhirpath/System.";
    private static final String FHIR_TYPE = "http://hl7.org/fhir/StructureDefinition/structuredefinition-fhir-type";

    private ShapeEmitter() {}

    /**
     * @param entries the StructureDefinitions of one release
     * @param release the release they are of, for the table's first line
     * @return how many types were written
     */
    static int write(List<SdBundleReader.Entry> entries, String release, Path file) throws IOException {
        Map<String, List<String>> types = new TreeMap<>();
        for (SdBundleReader.Entry entry : entries) {
            JsonNode sd = entry.raw();
            String kind = sd.path("kind").asString("");
            String type = sd.path("type").asString("");
            // A profile is not the type's shape: only the definition that names the type itself.
            if (!(kind.equals("resource") || kind.equals("complex-type"))
                    || type.isEmpty()
                    || !type.equals(sd.path("id").asString(""))) {
                continue;
            }
            List<String> lines = elements(sd, type);
            if (lines != null) {
                lines.add(0, type + "\t" + kind);
                types.putIfAbsent(type, lines);
            }
        }
        List<String> out = new ArrayList<>();
        out.add("# The shape of every resource and complex type of FHIR " + release
                + ": path, types, min, max, M for a modifier, the value set of a required binding.");
        out.add("# Written by forge-gen --shapes from the release's StructureDefinitions. Do not edit.");
        types.values().forEach(out::addAll);
        if (file.getParent() != null) {
            Files.createDirectories(file.getParent());
        }
        Files.write(file, out, StandardCharsets.UTF_8);
        return types.size();
    }

    private static List<String> elements(JsonNode sd, String type) {
        JsonNode rows = sd.path("snapshot").path("element");
        if (!rows.isArray() || rows.isEmpty()) {
            return null;
        }
        List<String> lines = new ArrayList<>();
        for (JsonNode row : rows) {
            String path = row.path("path").asString("");
            if (!path.startsWith(type + ".") || row.has("sliceName")) {
                continue;
            }
            String types;
            if (row.has("contentReference")) {
                String reference = row.path("contentReference").asString("");
                types = reference.substring(reference.indexOf('#'));
            } else {
                List<String> codes = new ArrayList<>();
                for (JsonNode declared : row.path("type")) {
                    String code = typeCode(declared);
                    if (!code.isEmpty() && !codes.contains(code)) {
                        codes.add(code);
                    }
                }
                types = String.join("|", codes);
            }
            if (types.isEmpty()) {
                continue;
            }
            JsonNode binding = row.path("binding");
            String valueSet = "required".equals(binding.path("strength").asString(""))
                    ? binding.path("valueSet").asString("")
                    : "";
            int version = valueSet.indexOf('|');
            lines.add(String.join(
                            "\t",
                            path.substring(type.length()),
                            types,
                            String.valueOf(row.path("min").asInt(0)),
                            row.path("max").asString("1"),
                            row.path("isModifier").asBoolean(false) ? "M" : "",
                            version < 0 ? valueSet : valueSet.substring(0, version))
                    .stripTrailing());
        }
        return lines;
    }

    /**
     * The FHIR type a {@code type} declaration names. The id of an element and the url of an
     * extension are declared as a FHIRPath system type, with the FHIR type beside it in an
     * extension ({@code string}, {@code id}, {@code uri}).
     */
    private static String typeCode(JsonNode declared) {
        String code = declared.path("code").asString("");
        if (!code.startsWith(SYSTEM_TYPE)) {
            return code;
        }
        for (JsonNode extension : declared.path("extension")) {
            if (FHIR_TYPE.equals(extension.path("url").asString(""))) {
                String named = extension
                        .path("valueUrl")
                        .asString(extension.path("valueUri").asString(""));
                if (!named.isEmpty()) {
                    return named;
                }
            }
        }
        return code.substring(SYSTEM_TYPE.length()).toLowerCase(java.util.Locale.ROOT);
    }
}
