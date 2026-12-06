package org.helex.forge.gen;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * What the releases of one type share, level by level: the abstract class of the type holds it, and
 * the class nested in it for each release ({@code Observation.R4}, {@code .R5}, {@code .R6}) holds
 * the rest of that release.
 *
 * <p>An element is <em>common</em> when every release has it under the same name, as one or as a
 * list alike, of the same type: the base declares it, as a field, and so does nothing else. A
 * backbone element every release has, as one or as a list alike, but with other children in one of
 * them, is <em>shared in part</em> ({@code Observation.referenceRange}: R4 has no {@code
 * normalValue}): the base declares an abstract class for it holding what its releases share, and an
 * abstract getter; each release declares a class extending that one, holding the rest, and the field.
 * Everything else belongs to the releases that have it: an element one of them has not, or has as
 * another type ({@code Observation.bodyStructure}: one {@code Reference} in R5, a list of {@code
 * CodeableReference} in R6).
 *
 * <p>An element defined by reference to another ({@code Observation.component.referenceRange} is
 * {@code #Observation.referenceRange}) is common when every release has it and the element it names
 * is common; when that element is shared in part, it is shared in part too, with the abstract class
 * of the element it names as its type.
 *
 * <p>A datatype with a class of its own in a release ({@code SampledData.R4}, {@link
 * JavaEmitter#RELEASE_DATATYPES}) is another type there than in the others.
 */
final class ReleaseSplit {

    /** One level: the elements every release has alike, and the backbones they share in part, by field name. */
    record Level(
            List<SdElement> common,
            Map<String, Level> partly,
            Map<String, SdElement> partlyReferences,
            Map<String, String> partlyNames) {

        /** The base's class for the backbone {@code fieldName} shares in part: named as the first release names it. */
        String nestedName(String fieldName) {
            return partlyNames.get(fieldName);
        }

        boolean isEmpty() {
            return common.isEmpty() && partly.isEmpty() && partlyReferences.isEmpty();
        }

        /** Whether {@code fieldName} is declared by the base at this level, in any of the three ways. */
        boolean shares(String fieldName) {
            return common.stream().anyMatch(e -> e.fieldName().equals(fieldName))
                    || partly.containsKey(fieldName)
                    || partlyReferences.containsKey(fieldName);
        }
    }

    private final String type;
    private final Map<String, List<SdElement>> releases;
    private final Map<String, Set<String>> releaseDatatypes;

    /**
     * @param type the type's name, the first segment of every element path ({@code Observation})
     * @param releases the type's elements in each release that has it, by release name, the release
     *     whose order the base takes first
     */
    ReleaseSplit(String type, Map<String, List<SdElement>> releases, Map<String, Set<String>> releaseDatatypes) {
        this.type = type;
        this.releases = new LinkedHashMap<>(releases);
        this.releaseDatatypes = releaseDatatypes;
    }

    /** Paths of elements alike in every release that cannot be common, see {@link #top()}. */
    private final java.util.Set<String> notCommon = new java.util.HashSet<>();

    /**
     * The top level of the type, with every level below it.
     *
     * <p>An element alike in every release is common only if every element defined by reference
     * inside it names a common one: a common element is one class, the base's, and a field of it
     * naming a backbone shared in part could only be of that backbone's abstract class, which has no
     * release ({@code ExampleScenario.process.step.alternative} holds {@code step}, which is {@code
     * #ExampleScenario.process.step}, shared in part). So such an element is split as well, and the
     * split is made again until no common element holds one.
     */
    Level top() {
        while (true) {
            Level first = level(releases, type);
            Level top = withReferences(first, releases, first);
            List<String> found = new ArrayList<>();
            holdingReferences(top, top, type, found);
            if (found.isEmpty() || !notCommon.addAll(found)) {
                return top;
            }
        }
    }

    /** The common elements at or below {@code level} that hold a reference to an element not common. */
    private void holdingReferences(Level top, Level level, String path, List<String> found) {
        for (SdElement element : level.common()) {
            if (element.isGroup() && refersToShared(top, element)) {
                found.add(path + "." + element.fieldName());
            }
        }
        level.partly().forEach((name, inner) -> holdingReferences(top, inner, path + "." + name, found));
    }

    private boolean refersToShared(Level top, SdElement group) {
        for (SdElement child : group.children()) {
            if (child.isGroup()
                    ? refersToShared(top, child)
                    : child.fhirType() != null
                            && child.fhirType().startsWith("#")
                            && named(top, child.fhirType()) != Kind.COMMON) {
                return true;
            }
        }
        return false;
    }

    private Level level(Map<String, List<SdElement>> at, String path) {
        List<SdElement> common = new ArrayList<>();
        Map<String, Level> partly = new LinkedHashMap<>();
        Map<String, String> names = new LinkedHashMap<>();
        List<SdElement> order = at.values().iterator().next();
        for (SdElement element : order) {
            Map<String, SdElement> same = each(at, element.fieldName());
            if (same == null || element.fhirType() != null && element.fhirType().startsWith("#")) {
                continue;
            }
            if (alike(same) && !notCommon.contains(path + "." + element.fieldName())) {
                common.add(element);
            } else if (same.values().stream().allMatch(SdElement::isGroup)
                    && same.values().stream().map(SdElement::list).distinct().count() == 1) {
                Map<String, List<SdElement>> children = new LinkedHashMap<>();
                same.forEach((release, e) -> children.put(release, e.children()));
                Level inner = level(children, path + "." + element.fieldName());
                if (!inner.isEmpty()) {
                    partly.put(element.fieldName(), inner);
                    names.put(element.fieldName(), element.nestedName());
                }
            }
        }
        return new Level(common, partly, new LinkedHashMap<>(), names);
    }

    /** The second pass: an element defined by reference, now that what it names is known. */
    private Level withReferences(Level level, Map<String, List<SdElement>> at, Level top) {
        List<SdElement> common = new ArrayList<>(level.common());
        Map<String, Level> partly = new LinkedHashMap<>();
        Map<String, SdElement> partlyReferences = new LinkedHashMap<>();
        List<SdElement> order = at.values().iterator().next();
        for (SdElement element : order) {
            String name = element.fieldName();
            Map<String, SdElement> same = each(at, name);
            if (same == null) {
                continue;
            }
            if (level.partly().containsKey(name)) {
                Map<String, List<SdElement>> children = new LinkedHashMap<>();
                same.forEach((release, e) -> children.put(release, e.children()));
                partly.put(name, withReferences(level.partly().get(name), children, top));
                continue;
            }
            if (element.fhirType() == null || !element.fhirType().startsWith("#")) {
                continue;
            }
            if (same.values().stream()
                            .map(e -> e.fhirType() + "/" + e.list())
                            .distinct()
                            .count()
                    != 1) {
                continue;
            }
            switch (named(top, element.fhirType())) {
                case COMMON -> common.add(element);
                case PARTLY -> partlyReferences.put(name, element);
                case NONE -> {}
            }
        }
        // Keep the base release's order among the common elements, references included.
        List<SdElement> ordered = new ArrayList<>();
        for (SdElement element : order) {
            if (common.contains(element)) {
                ordered.add(element);
            }
        }
        return new Level(ordered, partly, partlyReferences, level.partlyNames());
    }

    enum Kind {
        COMMON,
        PARTLY,
        NONE
    }

    /** How the element at {@code reference} ({@code #Observation.referenceRange}) is shared. */
    Kind named(Level top, String reference) {
        String path = reference.substring(1);
        if (!path.startsWith(type + ".")) {
            return Kind.NONE;
        }
        Level level = top;
        String[] segments = path.substring(type.length() + 1).split("\\.");
        for (int i = 0; i < segments.length; i++) {
            String segment = segments[i];
            boolean last = i == segments.length - 1;
            if (level.common().stream()
                    .anyMatch(e -> e.isGroup() && e.fieldName().equals(segment))) {
                return Kind.COMMON;
            }
            Level inner = level.partly().get(segment);
            if (inner == null) {
                return Kind.NONE;
            }
            if (last) {
                return Kind.PARTLY;
            }
            level = inner;
        }
        return Kind.NONE;
    }

    /** The element named {@code fieldName} in every release, or {@code null} when one has none. */
    private static Map<String, SdElement> each(Map<String, List<SdElement>> at, String fieldName) {
        Map<String, SdElement> found = new LinkedHashMap<>();
        for (Map.Entry<String, List<SdElement>> release : at.entrySet()) {
            SdElement match = release.getValue().stream()
                    .filter(e -> e.fieldName().equals(fieldName))
                    .findFirst()
                    .orElse(null);
            if (match == null) {
                return null;
            }
            found.put(release.getKey(), match);
        }
        return found;
    }

    /** Whether the elements are one element: name, cardinality and type, all the way down. */
    private boolean alike(Map<String, SdElement> same) {
        String first = null;
        for (Map.Entry<String, SdElement> e : same.entrySet()) {
            String key = key(e.getKey(), e.getValue());
            if (first == null) {
                first = key;
            } else if (!first.equals(key)) {
                return false;
            }
        }
        return true;
    }

    private String key(String release, SdElement element) {
        StringBuilder key = new StringBuilder(element.fieldName()).append(element.list() ? "*" : "1");
        if (element.isGroup()) {
            key.append('{');
            for (SdElement child : element.children()) {
                key.append(key(release, child)).append(',');
            }
            return key.append('}').toString();
        }
        String fhirType = Objects.toString(element.fhirType(), "");
        if (releaseDatatypes.getOrDefault(release, Set.of()).contains(fhirType)) {
            return key.append(':').append(fhirType).append('.').append(release).toString();
        }
        // The Java type, not the FHIR one: a string in one release and markdown in another
        // (Observation.referenceRange.text) is one String field.
        Object javaType = fhirType.startsWith("#") ? null : FhirTypeMap.resolve(fhirType);
        return key.append(':')
                .append(javaType == null ? fhirType : javaType.toString())
                .toString();
    }
}
