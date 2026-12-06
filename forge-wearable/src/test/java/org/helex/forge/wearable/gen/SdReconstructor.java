package org.helex.forge.wearable.gen;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;

/**
 * Rebuilds the logical {@code StructureDefinition}s that produced {@code forge-wearable}'s
 * committed sources, by reading those sources back.
 *
 * <p>The wearable IG is not in this repository — the generator's default input is
 * {@code ~/source/fhir/apple/output}, a working copy that is not on every machine and is not in CI.
 * Without an input there is nothing to regenerate from, and the one safety net this refactor has is
 * that the committed output does not move. So the input is derived from the output: every fact the
 * emitter uses survives into the Java it writes.
 *
 * <table>
 *   <caption>What is read back</caption>
 *   <tr><th>SD field</th><th>Read from</th></tr>
 *   <tr><td>{@code name}</td><td>the class name</td></tr>
 *   <tr><td>{@code url}</td><td>{@code @TypeForged(url = …)}</td></tr>
 *   <tr><td>{@code baseDefinition}</td><td>{@code extends X} — omitted when X is the base
 *       {@code Element}, which is what the emitter collapses an unknown parent to</td></tr>
 *   <tr><td>{@code abstract}</td><td>the {@code abstract} modifier</td></tr>
 *   <tr><td>element order</td><td>field declaration order</td></tr>
 *   <tr><td>{@code type.code}</td><td>the field's Java type, mapped back</td></tr>
 *   <tr><td>{@code max}</td><td>{@code List<…>} → {@code *}, otherwise {@code 1}</td></tr>
 * </table>
 *
 * <p>The mapping back to a type code is many-to-one — {@code String} could have come from
 * {@code string}, {@code code}, {@code uri} or six others — so a representative is chosen for each
 * Java type. The forward map sends every representative to the same Java type, which is all the
 * byte-identity check needs.
 *
 * <p>What this cannot see, stated plainly: an element the emitter <em>skipped</em> (a type code it
 * resolved to null, a path more than two levels deep, a name that is not a Java identifier) left no
 * trace in the output, so the reconstructed SDs do not contain it. The check is therefore a
 * fixed-point property — {@code emit(reconstruct(committed)) == committed} — and not a replay of
 * the original IG. It is strong against every change in the emission path, which is what the
 * extraction touched; it is blind to a change in which elements are skipped. The emitter's own
 * tests in {@code forge-model-gen} cover the skip rules directly.
 */
final class SdReconstructor {

    private static final Pattern URL = Pattern.compile("@TypeForged\\(url = \"([^\"]+)\"\\)");
    private static final Pattern DECLARATION =
            Pattern.compile("^public (?:(abstract) )?class (\\w+)(?: extends ([\\w.]+))? \\{");
    private static final Pattern NESTED = Pattern.compile("^ {4}public static class (\\w+) extends \\w+ \\{");
    private static final Pattern FIELD = Pattern.compile("^( {4}| {8})private ([\\w.<>]+) (\\w+);$");

    /** Java type → a representative FHIR primitive code that maps back to it. */
    private static final Map<String, String> PRIMITIVE_CODES = Map.of(
            "String", "string",
            "Integer", "integer",
            "Long", "integer64",
            "BigDecimal", "decimal",
            "Boolean", "boolean",
            "LocalDate", "date",
            "OffsetDateTime", "dateTime",
            "LocalTime", "time");

    private final ObjectMapper json = new ObjectMapper();

    /** One parsed source file. */
    private record ParsedClass(
            String vendor,
            String name,
            String url,
            boolean isAbstract,
            String superClass,
            List<ParsedField> fields,
            Map<String, List<ParsedField>> nested) {}

    private record ParsedField(String type, String name, boolean list) {}

    /**
     * Read every generated model under {@code sourceRoot} and write one SD JSON per model into
     * {@code sdDir}.
     *
     * @return the number of SDs written
     */
    int reconstructInto(Path sourceRoot, Path sdDir) throws IOException {
        List<ParsedClass> classes = new ArrayList<>();
        Path wearable = sourceRoot.resolve("org/helex/forge/wearable");
        try (var vendors = Files.list(wearable)) {
            for (Path vendorDir : vendors.filter(Files::isDirectory).sorted().toList()) {
                String vendor = vendorDir.getFileName().toString();
                if ("gen".equals(vendor)) continue; // the generator itself, not a model
                try (var files = Files.list(vendorDir)) {
                    for (Path file : files.filter(p -> p.toString().endsWith(".java"))
                            .sorted()
                            .toList()) {
                        classes.add(parse(vendor, file));
                    }
                }
            }
        }

        // Which vendor each model lives in, so a field whose type is another model resolves to that
        // model's canonical regardless of which sub-package it is in.
        Map<String, String> vendorOf = new LinkedHashMap<>();
        for (ParsedClass c : classes) {
            vendorOf.put(c.name(), c.vendor());
        }

        Files.createDirectories(sdDir);
        for (ParsedClass c : classes) {
            Files.writeString(
                    sdDir.resolve("StructureDefinition-" + c.vendor() + "-" + c.name() + ".json"),
                    json.writerWithDefaultPrettyPrinter().writeValueAsString(toSd(c, vendorOf)),
                    StandardCharsets.UTF_8);
        }
        return classes.size();
    }

    private ParsedClass parse(String vendor, Path file) throws IOException {
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        String name = null;
        String superClass = null;
        String url = null;
        boolean isAbstract = false;
        List<ParsedField> fields = new ArrayList<>();
        Map<String, List<ParsedField>> nested = new LinkedHashMap<>();
        String currentNested = null;

        for (String line : lines) {
            Matcher u = URL.matcher(line);
            if (u.find()) {
                url = u.group(1);
                continue;
            }
            Matcher d = DECLARATION.matcher(line);
            if (d.find()) {
                isAbstract = d.group(1) != null;
                name = d.group(2);
                superClass = d.group(3);
                continue;
            }
            Matcher n = NESTED.matcher(line);
            if (n.find()) {
                currentNested = n.group(1);
                nested.put(currentNested, new ArrayList<>());
                continue;
            }
            if (line.equals("    }")) {
                currentNested = null;
                continue;
            }
            Matcher f = FIELD.matcher(line);
            if (f.find()) {
                String type = f.group(2);
                boolean list = type.startsWith("List<");
                if (list) type = type.substring("List<".length(), type.length() - 1);
                ParsedField field = new ParsedField(type, f.group(3), list);
                if (f.group(1).length() == 8 && currentNested != null) {
                    nested.get(currentNested).add(field);
                } else {
                    fields.add(field);
                }
            }
        }
        if (name == null) {
            throw new IllegalStateException("no class declaration found in " + file);
        }
        return new ParsedClass(vendor, name, url, isAbstract, superClass, fields, nested);
    }

    private ObjectNode toSd(ParsedClass c, Map<String, String> vendorOf) {
        ObjectNode sd = json.createObjectNode();
        sd.put("resourceType", "StructureDefinition");
        sd.put("name", c.name());
        sd.put("url", c.url());
        sd.put("kind", "logical");
        if (c.isAbstract()) sd.put("abstract", true);
        // "Element" is what the emitter collapses any non-model parent to, so an SD with no
        // baseDefinition reproduces it. Any other parent is another model.
        if (c.superClass() != null && !"Element".equals(c.superClass())) {
            sd.put("baseDefinition", canonical(c.superClass(), vendorOf));
        }

        ArrayNode elements = sd.putObject("differential").putArray("element");
        elements.addObject().put("path", c.name());
        for (ParsedField field : c.fields()) {
            boolean group = c.nested().containsKey(field.type());
            addElement(
                    elements,
                    c.name() + "." + field.name(),
                    group ? "BackboneElement" : typeCode(field, vendorOf),
                    field.list());
            if (group) {
                for (ParsedField child : c.nested().get(field.type())) {
                    addElement(
                            elements,
                            c.name() + "." + field.name() + "." + child.name(),
                            typeCode(child, vendorOf),
                            child.list());
                }
            }
        }
        return sd;
    }

    private static void addElement(ArrayNode elements, String path, String typeCode, boolean list) {
        ObjectNode el = elements.addObject();
        el.put("path", path);
        el.putArray("type").addObject().put("code", typeCode);
        el.put("min", 0);
        el.put("max", list ? "*" : "1");
    }

    private static String typeCode(ParsedField field, Map<String, String> vendorOf) {
        String primitive = PRIMITIVE_CODES.get(field.type());
        if (primitive != null) return primitive;
        return canonical(field.type(), vendorOf);
    }

    private static String canonical(String typeName, Map<String, String> vendorOf) {
        String vendor = vendorOf.get(typeName);
        if (vendor == null) {
            throw new IllegalStateException("cannot reconstruct a canonical for type " + typeName
                    + ": it is neither a FHIR primitive nor a model in the committed output");
        }
        return "https://helex.org/fhir/StructureDefinition/" + vendor + "/" + typeName;
    }
}
