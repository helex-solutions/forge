package org.helex.forge.corpus;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import org.helex.forge.registry.FhirVersion;
import tools.jackson.databind.JsonNode;

/**
 * Whether a resource is of a FHIR release in shape: every element in it is one the release's
 * StructureDefinitions define for the type it is in ({@code docs/release-conversion.md} § 7.3).
 *
 * <p>One Forge class often serves two releases, so a converter that handed a resource on unchanged
 * would come back unchanged. This is what tells a conversion from a pass-through: the resource in
 * between must name no element — and no type of a choice element, {@code valueCodeableReference}
 * in R4 — that its release has not.
 *
 * <p>Beyond the names it checks what a JSON reader of the release would trip over: a list where
 * the release has one value or one where it has a list, an object where it has a primitive, a
 * required element that is not there, an empty object. It is still not validation: no bindings, no
 * invariants, no slicing, and not whether a primitive is written as a number or a string. The definitions are those of {@code
 * hl7.fhir.r4.core} / {@code hl7.fhir.r5.core} in the FHIR package cache.
 */
final class ReleaseShape {

    private static final Map<FhirVersion, ReleaseShape> LOADED = new EnumMap<>(FhirVersion.class);

    /**
     * One element: the type codes it allows, or the element it is defined by reference to; whether
     * it must be there, and whether it is a list.
     */
    private record Row(Set<String> types, String reference, boolean required, boolean many) {}

    /** Type name → element path below the type ({@code contact.name}, {@code value[x]}) → what it is. */
    private final Map<String, Map<String, Row>> types = new HashMap<>();

    private final FhirVersion release;

    private ReleaseShape(FhirVersion release) {
        this.release = release;
    }

    static synchronized ReleaseShape of(FhirVersion release) throws IOException {
        ReleaseShape shape = LOADED.get(release);
        if (shape == null) {
            shape = new ReleaseShape(release);
            shape.load(Examples.folder(Examples.corePackage(release)));
            LOADED.put(release, shape);
        }
        return shape;
    }

    /** The shape a folder of StructureDefinitions gives: what {@link #of} reads from the package cache. */
    static ReleaseShape from(Path folder, FhirVersion release) throws IOException {
        ReleaseShape shape = new ReleaseShape(release);
        shape.load(folder);
        return shape;
    }

    private void load(Path folder) throws IOException {
        try (Stream<Path> files = Files.list(folder)) {
            for (Path file : (Iterable<Path>)
                    files.filter(f -> f.getFileName().toString().startsWith("StructureDefinition-")
                            && f.getFileName().toString().endsWith(".json"))::iterator) {
                JsonNode sd = JsonDifference.tree(Files.readAllBytes(file));
                String kind = sd.path("kind").asString();
                if ("constraint".equals(sd.path("derivation").asString())
                        || !(kind.equals("resource") || kind.equals("complex-type"))) {
                    continue;
                }
                String type = sd.path("type").asString();
                Map<String, Row> rows = new HashMap<>();
                for (JsonNode element : sd.path("snapshot").path("element")) {
                    String path = element.path("path").asString();
                    if (!path.startsWith(type + ".")
                            || "0".equals(element.path("max").asString())) {
                        continue;
                    }
                    Set<String> codes = new LinkedHashSet<>();
                    element.path("type").forEach(t -> codes.add(t.path("code").asString()));
                    String reference = element.path("contentReference").asString("");
                    String max = element.path("max").asString("1");
                    rows.put(
                            path.substring(type.length() + 1),
                            new Row(
                                    codes,
                                    reference.isEmpty() ? null : reference.substring(reference.indexOf('#') + 1),
                                    element.path("min").asInt(0) >= 1,
                                    !max.equals("1")));
                }
                types.put(type, rows);
            }
        }
    }

    /**
     * The elements of {@code resource} its release does not define, as paths without positions
     * ({@code Patient.photo.height}); empty when it is of the release in shape.
     */
    List<String> violations(JsonNode resource) {
        List<String> found = new ArrayList<>();
        String type = resource.path("resourceType").asString("");
        check(resource, type, "", type, true, found);
        return found.stream().distinct().toList();
    }

    private void check(JsonNode object, String type, String prefix, String at, boolean resource, List<String> found) {
        Map<String, Row> rows = types.get(type);
        if (rows == null) {
            found.add(at + " (" + release + " has no type " + type + ")");
            return;
        }
        for (Iterator<Map.Entry<String, JsonNode>> members = object.properties().iterator(); members.hasNext(); ) {
            Map.Entry<String, JsonNode> member = members.next();
            String key = member.getKey();
            if (resource && key.equals("resourceType")) {
                continue;
            }
            boolean companion = key.startsWith("_");
            String name = companion ? key.substring(1) : key;
            String path = prefix + name;
            String code = null;
            Row row = rows.get(path);
            if (row != null) {
                code = row.types().isEmpty() ? "" : row.types().iterator().next();
            } else {
                // A choice element: value[x] with the type's name on the end.
                for (Map.Entry<String, Row> candidate : rows.entrySet()) {
                    String choice = candidate.getKey();
                    if (!choice.endsWith("[x]") || !choice.startsWith(prefix)) {
                        continue;
                    }
                    String base = choice.substring(prefix.length(), choice.length() - 3);
                    if (base.contains(".") || !name.startsWith(base)) {
                        continue;
                    }
                    String suffix = name.substring(base.length());
                    for (String allowed : candidate.getValue().types()) {
                        if (suffix.equals(Character.toUpperCase(allowed.charAt(0)) + allowed.substring(1))) {
                            row = candidate.getValue();
                            code = allowed;
                            path = choice;
                        }
                    }
                }
            }
            if (row == null) {
                found.add(at + "." + key);
                continue;
            }
            String here = at + "." + key;
            JsonNode value = member.getValue();
            boolean primitive = row.reference() == null && !Character.isUpperCase(code.charAt(0));
            if (value.isArray() != row.many()) {
                found.add(here
                        + (row.many()
                                ? " (one, where " + release + " has a list)"
                                : " (a list, where " + release + " has one)"));
                continue;
            }
            if (companion && !primitive) {
                found.add(here + " (beside an element that is not a primitive)");
                continue;
            }
            Row declared = row;
            String typeCode = code;
            String below = path + ".";
            for (JsonNode one : value.isArray() ? value : List.of(value)) {
                if (one.isNull()) {
                    continue; // a place kept in a list of primitives or of their companions
                }
                if (primitive && !companion) {
                    if (one.isContainer()) {
                        found.add(here + " (an object, where " + release + " has a primitive)");
                    }
                    continue;
                }
                if (!one.isObject()) {
                    found.add(here + " (a primitive, where " + release + " has an object)");
                    continue;
                }
                if (one.isEmpty()) {
                    found.add(here + " (empty)");
                    continue;
                }
                if (companion) {
                    // The companion of a primitive is an Element: an id and extensions.
                    check(one, "Element", "", here, false, found);
                } else if (declared.reference() != null) {
                    int dot = declared.reference().indexOf('.');
                    check(
                            one,
                            declared.reference().substring(0, dot),
                            declared.reference().substring(dot + 1) + ".",
                            here,
                            false,
                            found);
                } else if (typeCode.equals("BackboneElement") || typeCode.equals("Element")) {
                    check(one, type, below, here, false, found);
                } else if (typeCode.equals("Resource")) {
                    check(one, one.path("resourceType").asString(""), "", here, true, found);
                } else {
                    check(one, typeCode, "", here, false, found);
                }
            }
        }
        // What the release requires here: the element, or what stands beside an absent primitive.
        for (Map.Entry<String, Row> required : rows.entrySet()) {
            String path = required.getKey();
            if (!required.getValue().required()
                    || !path.startsWith(prefix)
                    || path.indexOf('.', prefix.length()) >= 0) {
                continue;
            }
            String name = path.substring(prefix.length());
            boolean there;
            if (name.endsWith("[x]")) {
                String base = name.substring(0, name.length() - 3);
                there = false;
                for (Iterator<String> keys = object.propertyNames().iterator(); keys.hasNext(); ) {
                    String key = keys.next();
                    there |= key.startsWith(base) || key.startsWith("_" + base);
                }
            } else {
                there = object.has(name) || object.has("_" + name);
            }
            if (!there) {
                found.add(at + "." + name + " (required in " + release + ")");
            }
        }
    }
}
