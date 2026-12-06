package org.helex.forge.convert;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.helex.forge.datatype.Any;
import org.helex.forge.registry.FhirVersion;
import org.helex.forge.registry.ForgeCoreBootstrap;
import org.helex.forge.registry.ForgeVersionRegistry;
import org.helex.forge.resource.Resource;

/**
 * Whether the Forge classes hold every element a FHIR release defines: each resource and complex
 * type of the release's shape table ({@link ReleaseShapes}) against the class Forge reads it into,
 * element by element and down through backbone elements. Where the corpus tables say what HL7's
 * examples lost, this says what any resource could lose.
 *
 * <p>A line is an element of the release the class has no field for, or a field of another
 * cardinality (one where the release has a list), or a primitive where the release has an object or
 * the other way round. Run by {@code ./gradlew :forge-core:modelCoverage -Prelease=R5|R4}; writes
 * {@code docs/corpus/model-coverage-r5.tsv} / {@code -r4.tsv}.
 */
public final class ModelCoverage {

    /** The elements every Forge object has from {@code Element} or {@code Resource}. */
    private static final Set<String> INHERITED = Set.of("id", "extension");

    /** The resource types R4 names otherwise: R4's name → the class's. */
    private static final Map<String, String> R4_NAMES =
            Map.of("DeviceUseStatement", "DeviceUsage", "RequestGroup", "RequestOrchestration");

    private final FhirVersion release;
    private final ReleaseShapes shapes;
    private final Map<String, String> problems = new LinkedHashMap<>();
    private final Set<String> visited = new HashSet<>();
    private final List<String> noClass = new ArrayList<>();
    private int types;
    private int typesWhole;

    private ModelCoverage(FhirVersion release) {
        this.release = release;
        this.shapes = ReleaseShapes.of(release);
    }

    public static void main(String[] args) throws IOException {
        FhirVersion release = FhirVersion.valueOf(args.length > 0 ? args[0] : "R5");
        ForgeCoreBootstrap.init();
        ModelCoverage coverage = new ModelCoverage(release);
        coverage.run();
        coverage.write(Path.of("docs/corpus/model-coverage-" + release.name().toLowerCase(Locale.ROOT) + ".tsv"));
    }

    private void run() {
        for (ReleaseShapes.Type type : shapes.types()) {
            Class<?> cls = classOf(type);
            if (cls == null) {
                noClass.add(type.name());
                continue;
            }
            types++;
            int before = problems.size();
            check(type, cls, type.name());
            if (problems.size() == before) {
                typesWhole++;
            }
        }
    }

    /** The class a value of {@code type} is read into in this release, or {@code null}. */
    private Class<?> classOf(ReleaseShapes.Type type) {
        String pkg = type.resource() ? "org.helex.forge.resource." : "org.helex.forge.datatype.";
        try {
            // R4's DeviceUseStatement is DeviceUsage.R4.
            String name = type.resource() && release == FhirVersion.R4
                    ? R4_NAMES.getOrDefault(type.name(), type.name())
                    : type.name();
            Class<?> cls = Class.forName(pkg + name);
            if (!type.resource() && release != FhirVersion.R5) {
                // A datatype whose shape in this release has a class of its own: Dosage.R4.
                for (Class<?> nested : cls.getDeclaredClasses()) {
                    if (nested.getSimpleName().equals(release.name())) {
                        return nested;
                    }
                }
            }
            if (type.resource()) {
                // The release's class: Encounter.R4, and Encounter.R5 too since 2.0, whose own class
                // holds only what every release shares. A hand-written type not yet ported is
                // R5's shape itself, and has no R5 class.
                @SuppressWarnings("unchecked")
                Class<? extends Resource> resource = (Class<? extends Resource>) cls;
                Class<? extends Resource> inRelease = ForgeVersionRegistry.releaseClass(resource, release);
                return inRelease == null && release == FhirVersion.R5 ? cls : inRelease;
            }
            return cls;
        } catch (ClassNotFoundException | IllegalArgumentException e) {
            return null;
        }
    }

    private void check(ReleaseShapes.Type type, Class<?> cls, String path) {
        if (!visited.add(cls.getName() + " " + type.name())) {
            return;
        }
        Map<String, Field> fields = fields(cls);
        for (ReleaseShapes.Element element : type.elements()) {
            if (INHERITED.contains(element.name()) || element.name().equals("resourceType")) {
                continue;
            }
            for (String t : element.types()) {
                String json = element.jsonName(t);
                String at = path + "." + json;
                Field field = fields.get(json);
                if (field == null) {
                    problems.put(at, "no field");
                    continue;
                }
                boolean list = List.class.isAssignableFrom(field.getType());
                if (list != element.list()) {
                    problems.put(at, list ? "a list, the release has one" : "one, the release has a list");
                }
                Class<?> held = list ? elementClass(field) : field.getType();
                if (held == null) {
                    continue;
                }
                boolean object = Any.class.isAssignableFrom(held);
                boolean primitive = ReleaseShapes.primitive(t);
                if (primitive && object) {
                    problems.put(at, "an object, the release has a primitive (" + t + ")");
                } else if (!primitive && !object) {
                    problems.put(at, "a " + held.getSimpleName() + ", the release has " + t);
                } else if (!primitive
                        && element.group() != null
                        && (t.equals("BackboneElement") || t.equals("Element") || element.reference() != null)) {
                    check(element.group(), held, at);
                } else if (!primitive
                        && shapes.type(t) != null
                        && !shapes.type(t).resource()) {
                    // A datatype: the field must be of its class (or of one of the family, a
                    // Quantity for a SimpleQuantity). The datatype itself is checked on its own.
                    Class<?> expected = classOf(shapes.type(t));
                    if (expected != null && !expected.isAssignableFrom(held) && !held.isAssignableFrom(expected)) {
                        problems.put(
                                at,
                                expected.getEnclosingClass() == held
                                        ? "the class of " + t + " both releases share; " + release + "'s shape is "
                                                + held.getSimpleName() + "." + expected.getSimpleName()
                                        : "a " + held.getSimpleName() + ", the release has " + t);
                    }
                }
            }
        }
    }

    private static Class<?> elementClass(Field field) {
        Type generic = field.getGenericType();
        if (generic instanceof ParameterizedType parameterized
                && parameterized.getActualTypeArguments()[0] instanceof Class<?> cls) {
            return cls;
        }
        return null;
    }

    /** The JSON names of a class's fields, its superclasses' included, down to {@link Any}. */
    private static Map<String, Field> fields(Class<?> cls) {
        Map<String, Field> fields = new LinkedHashMap<>();
        for (Class<?> c = cls; c != null && c != Any.class && c != Object.class; c = c.getSuperclass()) {
            for (Field field : c.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers())
                        || Modifier.isTransient(field.getModifiers())
                        || field.isAnnotationPresent(JsonIgnore.class)) {
                    continue;
                }
                JsonProperty named = field.getAnnotation(JsonProperty.class);
                String name = named != null && !named.value().isEmpty() ? named.value() : derived(field.getName());
                fields.putIfAbsent(name, field);
            }
        }
        return fields;
    }

    /**
     * The property name Jackson gives a field through its Lombok getter: {@code getFScore} is
     * {@code fscore}, because Jackson lower-cases the leading capitals of what follows {@code get}.
     */
    private static String derived(String field) {
        if (field.length() < 2 || !Character.isUpperCase(field.charAt(1))) {
            return field;
        }
        StringBuilder name = new StringBuilder();
        int i = 0;
        while (i < field.length() && (i == 0 || Character.isUpperCase(field.charAt(i)))) {
            name.append(Character.toLowerCase(field.charAt(i)));
            i++;
        }
        return name.append(field.substring(i)).toString();
    }

    private void write(Path file) throws IOException {
        Files.createDirectories(file.getParent());
        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(file, StandardCharsets.UTF_8))) {
            out.println("# Model coverage: every element of FHIR " + release
                    + " a Forge class does not hold as the release defines it.");
            out.println("# Written by ./gradlew :forge-core:modelCoverage -Prelease=" + release
                    + " (ModelCoverage) from shapes-" + release.name().toLowerCase(Locale.ROOT)
                    + ".tsv. Do not edit.");
            out.println("# " + types + " types with a class, " + typesWhole + " of them whole; " + problems.size()
                    + " elements not held as defined. No class: " + noClass.size() + " ("
                    + String.join(", ", noClass) + ").");
            problems.forEach((path, problem) -> out.println(path + "\t" + problem));
        }
        System.out.println(file + ": " + types + " types, " + typesWhole + " whole, " + problems.size()
                + " elements; no class for " + noClass.size());
    }
}
