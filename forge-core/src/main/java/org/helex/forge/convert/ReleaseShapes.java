package org.helex.forge.convert;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.helex.forge.registry.FhirVersion;

/**
 * The shape of every type of one FHIR release: for each resource and complex type its elements as
 * JSON carries them — the types allowed, one or many, a modifier or not, the value set a code is
 * bound to. Read from the table {@code forge-gen --shapes} writes from the release's
 * StructureDefinitions ({@code shapes-r4.tsv}, {@code shapes-r5.tsv} beside this class).
 *
 * <p>A converter reads the shapes from here and not off the Forge classes: it has to know what a
 * release defines also where a class holds less than its StructureDefinition, or it could not say
 * what the class left out.
 */
final class ReleaseShapes {

    /** The types a FHIR primitive has: the ones FHIR names in lower case. */
    static boolean primitive(String type) {
        return !type.isEmpty() && Character.isLowerCase(type.charAt(0));
    }

    /**
     * One element of a type.
     *
     * @param name the name JSON gives it; for a choice element ({@code value[x]}) the part before
     *     the type
     * @param path where it is, from the type down ({@code Encounter.statusHistory.status})
     * @param types the types it may hold: one, or several for a choice element
     * @param choice whether JSON names it with its type ({@code valueQuantity})
     * @param list whether it may repeat
     * @param required whether a resource must have it
     * @param modifier whether it changes the meaning of what holds it
     * @param binding the value set a code must come from, or {@code null}
     * @param reference the path of the element this one is defined by ({@code Questionnaire.item}
     *     for {@code Questionnaire.item.item}), or {@code null}
     * @param holder where {@link #group()} is kept: it is known only when the whole table is read
     */
    record Element(
            String name,
            String path,
            List<String> types,
            boolean choice,
            boolean list,
            boolean required,
            boolean modifier,
            String binding,
            String reference,
            Type[] holder) {

        /** The elements below a backbone element, or below the element this one is defined by; else {@code null}. */
        Type group() {
            return holder[0];
        }

        /** The name JSON gives a value of {@code type} here. */
        String jsonName(String type) {
            return choice ? name + capitalised(type) : name;
        }
    }

    /** An element together with the one of its types a JSON property holds. */
    record Slot(Element element, String type) {}

    /** A resource type, a complex type, or the elements below a backbone element. */
    static final class Type {
        private final String name;
        private final boolean resource;
        private final Map<String, Element> elements = new LinkedHashMap<>();

        private Type(String name, boolean resource) {
            this.name = name;
            this.resource = resource;
        }

        /** The type's name, or for a backbone element its path. */
        String name() {
            return name;
        }

        boolean resource() {
            return resource;
        }

        Collection<Element> elements() {
            return Collections.unmodifiableCollection(elements.values());
        }

        /** The element JSON names {@code property}, or {@code null}. */
        Element element(String name) {
            return elements.get(name);
        }

        /** The element a JSON property is a value of, and its type there; {@code null} for none. */
        Slot slot(String property) {
            Element exact = elements.get(property);
            if (exact != null && !exact.choice()) {
                return new Slot(exact, exact.types().get(0));
            }
            for (Element element : elements.values()) {
                if (element.choice() && property.startsWith(element.name())) {
                    String suffix = property.substring(element.name().length());
                    for (String type : element.types()) {
                        if (capitalised(type).equals(suffix)) {
                            return new Slot(element, type);
                        }
                    }
                }
            }
            return null;
        }
    }

    private static final Map<FhirVersion, ReleaseShapes> LOADED = new EnumMap<>(FhirVersion.class);

    private final FhirVersion release;
    private final Map<String, Type> types = new LinkedHashMap<>();

    private ReleaseShapes(FhirVersion release) {
        this.release = release;
    }

    /**
     * The shapes of {@code release}.
     *
     * @throws ConversionException when Forge ships no shape table for it
     */
    static synchronized ReleaseShapes of(FhirVersion release) {
        ReleaseShapes shapes = LOADED.get(release);
        if (shapes == null) {
            String file = "shapes-" + release.name().toLowerCase(Locale.ROOT) + ".tsv";
            try (InputStream in = ReleaseShapes.class.getResourceAsStream(file)) {
                if (in == null) {
                    throw new ConversionException("Forge has no shape table for " + release);
                }
                shapes = read(release, new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)));
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
            LOADED.put(release, shapes);
        }
        return shapes;
    }

    /** Reads a shape table; for {@link #of} and for a test with a table of its own. */
    static ReleaseShapes read(FhirVersion release, BufferedReader table) throws IOException {
        ReleaseShapes shapes = new ReleaseShapes(release);
        Map<String, Type> groups = new LinkedHashMap<>();
        List<Element> all = new ArrayList<>();
        String typeName = null;
        for (String line = table.readLine(); line != null; line = table.readLine()) {
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            String[] cell = line.split("\t", -1);
            if (!line.startsWith(".")) {
                typeName = cell[0];
                Type type = new Type(typeName, cell.length > 1 && cell[1].equals("resource"));
                shapes.types.put(typeName, type);
                groups.put(typeName, type);
                continue;
            }
            String path = typeName + cell[0];
            int dot = path.lastIndexOf('.');
            String segment = path.substring(dot + 1);
            boolean choice = segment.endsWith("[x]");
            String name = choice ? segment.substring(0, segment.length() - 3) : segment;
            boolean byReference = cell[1].startsWith("#");
            Element element = new Element(
                    name,
                    path.substring(0, dot + 1) + name,
                    byReference ? List.of("BackboneElement") : List.of(cell[1].split("\\|")),
                    choice,
                    !cell[3].equals("1") && !cell[3].equals("0"),
                    Integer.parseInt(cell[2]) > 0,
                    cell.length > 4 && cell[4].equals("M"),
                    cell.length > 5 && !cell[5].isEmpty() ? cell[5] : null,
                    byReference ? cell[1].substring(1) : null,
                    new Type[1]);
            Type parent = groups.computeIfAbsent(path.substring(0, dot), key -> new Type(key, false));
            parent.elements.put(name, element);
            all.add(element);
        }
        // A backbone element is the type of its children; one defined by reference, of the
        // children of the element it names.
        for (Element element : all) {
            element.holder()[0] = groups.get(element.reference() != null ? element.reference() : element.path());
        }
        return shapes;
    }

    FhirVersion release() {
        return release;
    }

    /** Every resource and complex type of the release, in the order of the table. */
    Collection<Type> types() {
        return Collections.unmodifiableCollection(types.values());
    }

    /** The shape of a resource or complex type, or {@code null} when the release has no such type. */
    Type type(String name) {
        return types.get(name);
    }

    static String capitalised(String type) {
        return Character.toUpperCase(type.charAt(0)) + type.substring(1);
    }
}
