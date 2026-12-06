package org.helex.forge.gen;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import tools.jackson.databind.JsonNode;

/**
 * One field of a resource, resolved from the StructureDefinition's element rows.
 *
 * <p>A field is either a leaf — {@code path}, cardinality and the {@code type} declaration — or a
 * group: a {@code BackboneElement} element that carries sub-elements of its own and becomes a
 * nested {@code public static class} holding them. A choice element ({@code value[x]}) becomes one
 * leaf per type it allows, named as FHIR JSON names it: {@code valueQuantity},
 * {@code valueCodeableConcept}, {@code effectivePeriod}.
 *
 * <p>The walk is a tree and is not depth-limited: {@code ExplanationOfBenefit.item.detail.subDetail}
 * is three levels of nesting and all three are emitted. Until this existed, every nested path was
 * dropped and the element declaring it degraded to a field typed {@code BackboneElement} — which
 * compiles, deserialises and silently discards every sub-element the payload carried. That is what
 * made {@code ixe} parse a TIS MPI answer twice, once typed and once as raw JSON, to recover the
 * fields the typed model had thrown away.
 *
 * @param fieldName  Java field name (the element's path segment, or {@code value} + the type name
 *                   for one arm of a choice element)
 * @param fhirType   the FHIR type code, {@code null} for a group; for an element defined by
 *                   reference to another, {@code #} and that element's path ({@code
 *                   #Questionnaire.item})
 * @param list       {@code max} is {@code *} or greater than 1
 * @param nestedName simple name of the nested class emitted for a group, {@code null} for a leaf
 * @param children   the group's own fields, empty for a leaf
 */
public record SdElement(String fieldName, String fhirType, boolean list, String nestedName, List<SdElement> children) {

    /** An ordinary field: a FHIR type, possibly repeating. */
    static SdElement leaf(String fieldName, String fhirType, boolean list) {
        return new SdElement(fieldName, fhirType, list, null, List.of());
    }

    /** A {@code BackboneElement} element, emitted as a nested class holding {@code children}. */
    static SdElement group(String fieldName, String nestedName, boolean list, List<SdElement> children) {
        return new SdElement(fieldName, null, list, nestedName, List.copyOf(children));
    }

    public boolean isGroup() {
        return nestedName != null;
    }

    /**
     * The Java field for this element: its name, or the name with an underscore when FHIR names
     * the element like a Java keyword ({@code class} → {@code class_}, {@code for} → {@code
     * for_}). The emitter then names the JSON property with an annotation, the way the hand-written
     * {@code ElementDefinition.short_} does.
     */
    public String javaName() {
        return JAVA_KEYWORDS.contains(fieldName) ? fieldName + "_" : fieldName;
    }

    /**
     * Fields that come from the Forge base classes ({@code Element}, {@code Resource},
     * {@code DomainResource}) and must never be re-declared on a generated resource. Doing so
     * would shadow the inherited field and break generated code (for example redeclaring
     * {@code extension} would require a non-existent generated {@code Extension} class).
     */
    private static final Set<String> RESOURCE_INHERITED_FIELDS =
            Set.of("id", "extension", "modifierExtension", "meta", "implicitRules", "language", "text", "contained");

    /**
     * The same, one level down. A nested class extends {@code BackboneElement}, so it inherits
     * only those three — and the wider resource-level set must NOT be applied here: {@code text}
     * is a real string element of {@code Contract.term} and {@code language} of several others, and
     * skipping them as "inherited" would drop a field the payload carries.
     */
    private static final Set<String> BACKBONE_INHERITED_FIELDS = Set.of("id", "extension", "modifierExtension");

    private static final String CHOICE_SUFFIX = "[x]";
    private static final String BACKBONE_ELEMENT = "BackboneElement";

    /**
     * Resolve every field of {@code rootName} from the SD's element rows.
     *
     * <p>Rows are keyed by path and read as a tree, so a parent is built from its children even
     * when the SD declares no row for the parent itself. Rows not rooted at {@code rootName} are
     * skipped: a profile whose paths root at the type it constrains ({@code DiagnosticReport.*} on
     * a profile named {@code ExampleLipidProfile}) names no field of the class being emitted.
     */
    static List<SdElement> tree(JsonNode rows, String rootName) {
        return tree(rows, rootName, reason -> {});
    }

    /**
     * As {@link #tree(JsonNode, String)}, and tells {@code leftOut} of every element no field was
     * made of, with the reason ({@code Questionnaire.item.item: defined by reference to
     * #Questionnaire.item}). An element a base class declares is not one of them.
     */
    static List<SdElement> tree(JsonNode rows, String rootName, Consumer<String> leftOut) {
        Node root = new Node();
        if (rows != null && rows.isArray()) {
            for (JsonNode row : rows) {
                String path = row.path("path").asString("");
                if (!path.startsWith(rootName + ".")) {
                    continue;
                }
                root.put(path.substring(rootName.length() + 1).split("\\."), row);
            }
        }
        return fields(root, List.of(rootName), RESOURCE_INHERITED_FIELDS, rootName, leftOut);
    }

    /**
     * Turn the children of {@code node} into fields, recursing into every group.
     *
     * @param enclosing simple names of the class being emitted and every nested class above this
     *     level, innermost last. JLS 8.1 forbids a nested class sharing its simple name with a
     *     class enclosing it, so the chain is what {@link #uniqueNestedName} checks against.
     * @param inherited the field names this level gets from its base class
     */
    private static List<SdElement> fields(
            Node node, List<String> enclosing, Set<String> inherited, String path, Consumer<String> leftOut) {
        List<SdElement> out = new ArrayList<>();
        for (Map.Entry<String, Node> entry : node.children().entrySet()) {
            String segment = entry.getKey();
            Node child = entry.getValue();
            JsonNode row = child.head();

            boolean choice = segment.endsWith(CHOICE_SUFFIX);
            String fieldName = choice ? segment.substring(0, segment.length() - CHOICE_SUFFIX.length()) : segment;

            // Skip fields the base class already declares, and anything that could not be an
            // identifier. A Java keyword can: it gets an underscore (javaName).
            if (inherited.contains(fieldName)) {
                continue;
            }
            String at = path + "." + segment;
            if (!isJavaIdentifier(fieldName)) {
                leftOut.accept(at + ": its name cannot be a Java field");
                continue;
            }

            boolean list = isList(row);
            String typeCode = firstTypeCode(row);

            // A backbone element with sub-elements is a nested class. A row typed BackboneElement
            // that declares none (a profile that constrained its contents away, or an element
            // standing in for a recursive structure via contentReference) keeps the untyped field
            // it has always had — an empty nested class would say less, not more.
            if (!child.children().isEmpty() && (typeCode == null || BACKBONE_ELEMENT.equals(typeCode)) && !choice) {
                String nestedName = uniqueNestedName(enclosing, capitalize(fieldName));
                List<String> inner = new ArrayList<>(enclosing);
                inner.add(nestedName);
                List<SdElement> children = fields(child, inner, BACKBONE_INHERITED_FIELDS, at, leftOut);
                if (!children.isEmpty()) {
                    out.add(group(fieldName, nestedName, list, children));
                    continue;
                }
                // Nothing inside it Forge can name: fall through and emit the plain field.
            }

            if (typeCode == null) {
                String reference =
                        row == null ? "" : row.path("contentReference").asString("");
                if (reference.indexOf('#') >= 0 && !choice) {
                    // Defined by another element (Questionnaire.item.item by Questionnaire.item):
                    // a field of the class that element is, which the emitter looks up.
                    out.add(leaf(fieldName, reference.substring(reference.indexOf('#')), list));
                    continue;
                }
                leftOut.accept(at + ": no type");
                continue;
            }
            if (!choice) {
                out.add(leaf(fieldName, typeCode, list));
                continue;
            }
            // value[x] with types Quantity and dateTime is two fields: valueQuantity, valueDateTime.
            Set<String> seen = new LinkedHashSet<>();
            for (JsonNode type : row.path("type")) {
                String fhirType = type.path("code").asString(null);
                if (fhirType == null || fhirType.isEmpty()) {
                    continue;
                }
                String name = fieldName + Character.toUpperCase(fhirType.charAt(0)) + fhirType.substring(1);
                if (isJavaIdentifier(name) && seen.add(name)) {
                    out.add(leaf(name, fhirType, list));
                }
            }
        }
        return out;
    }

    /**
     * A nested-class name that collides with none of the classes enclosing it.
     *
     * <p>JLS 8.1 forbids a class sharing its simple name with an enclosing class, and FHIR reaches
     * that shape as soon as a backbone repeats a segment of its own ancestry. javac then reports a
     * duplicate class, which reads like two siblings clashing and is not that — the tree is
     * correctly nested, the name is simply unusable at that depth. Prefixing the parent's name
     * resolves it, repeatedly if it still collides, so the result is stable for a given SD and says
     * where it sits. Renaming only on collision keeps every other nested class's name the plain
     * capitalised segment.
     */
    private static String uniqueNestedName(List<String> enclosing, String candidate) {
        String name = candidate;
        // Class and Object: an element named `class` is a field now, and a backbone of that name
        // (Coverage.class) would otherwise nest a class called Class.
        // R4, R5, R6 are the names of the release classes nested beside the backbones.
        while (enclosing.contains(name) || RESERVED_NESTED_NAMES.contains(name)) {
            name = enclosing.get(enclosing.size() - 1) + name;
        }
        return name;
    }

    private static final Set<String> RESERVED_NESTED_NAMES = Set.of("Class", "Object", "R4", "R5", "R6");

    /** One node of an SD's element tree: the row that declares it, if any, and its children. */
    private static final class Node {

        private final Map<String, Node> children = new LinkedHashMap<>();
        private JsonNode head;

        Map<String, Node> children() {
            return children;
        }

        JsonNode head() {
            return head;
        }

        void put(String[] segments, JsonNode row) {
            Node node = this;
            for (String segment : segments) {
                node = node.children.computeIfAbsent(segment, k -> new Node());
            }
            // First declaration wins: a sliced element repeats its base path, and the base row is
            // the one that carries the type.
            if (node.head == null) {
                node.head = row;
            }
        }
    }

    private static String firstTypeCode(JsonNode row) {
        if (row == null) {
            return null;
        }
        JsonNode typeArray = row.path("type");
        if (!typeArray.isArray() || typeArray.isEmpty()) {
            return null;
        }
        return typeArray.get(0).path("code").asString(null);
    }

    private static boolean isList(JsonNode row) {
        if (row == null) {
            return false;
        }
        int max = maxCardinality(row);
        return max == Integer.MAX_VALUE || max > 1;
    }

    private static int maxCardinality(JsonNode el) {
        JsonNode max = el.path("max");
        if (!max.isString()) {
            return 1;
        }
        String s = max.asString();
        if ("*".equals(s)) {
            return Integer.MAX_VALUE;
        }
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return 1;
        }
    }

    private static String capitalize(String s) {
        return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    private static boolean isJavaIdentifier(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        }
        if (!Character.isJavaIdentifierStart(name.charAt(0))) {
            return false;
        }
        for (int i = 1; i < name.length(); i++) {
            if (!Character.isJavaIdentifierPart(name.charAt(i))) {
                return false;
            }
        }
        // A reserved word passes: javaName() spells it so that it is a field name.
        return !name.contains("[");
    }

    private static final Set<String> JAVA_KEYWORDS = Set.of(
            "true",
            "false",
            "null",
            "abstract",
            "assert",
            "boolean",
            "break",
            "byte",
            "case",
            "catch",
            "char",
            "class",
            "const",
            "continue",
            "default",
            "do",
            "double",
            "else",
            "enum",
            "extends",
            "final",
            "finally",
            "float",
            "for",
            "goto",
            "if",
            "implements",
            "import",
            "instanceof",
            "int",
            "interface",
            "long",
            "native",
            "new",
            "package",
            "private",
            "protected",
            "public",
            "return",
            "short",
            "static",
            "strictfp",
            "super",
            "switch",
            "synchronized",
            "this",
            "throw",
            "throws",
            "transient",
            "try",
            "void",
            "volatile",
            "while");
}
