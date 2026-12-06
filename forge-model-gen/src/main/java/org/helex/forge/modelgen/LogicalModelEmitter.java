package org.helex.forge.modelgen;

import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.ParameterizedTypeName;
import com.squareup.javapoet.TypeName;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/**
 * Turns logical {@code StructureDefinition}s into Java types.
 *
 * <p>This is {@code forge-wearable}'s model emitter, lifted out of that module and parameterised.
 * {@code forge-gen} is not the extension point: it hard-skips every non-resource SD as a documented
 * invariant ("the generator only emits resources" — all complex types are hand-written in
 * forge-model), so logical models need their own emitter rather than a relaxation of that one. What
 * was wearable-specific here was three constants and a parent-resolution rule; those are now
 * {@link LogicalModelSpec}.
 *
 * <p>Pipeline:
 *
 * <ol>
 *   <li>Walk {@code inputDir} for {@code StructureDefinition-*.json}.
 *   <li>Keep SDs whose {@code kind == "logical"} and whose {@code url} matches the run's pattern.
 *   <li>Resolve each SD's parent: either another model in this run or the configured fallback base.
 *   <li>Walk the element list (differential preferred, snapshot fallback) as a tree, to any depth:
 *       a path becomes a field, a {@code BackboneElement} becomes a nested type holding its own
 *       sub-fields, and every path read is either emitted or explained.
 *   <li>Hand the resolved model to the {@link ModelWriter} for the configured {@link ModelStyle}.
 * </ol>
 *
 * <p>Hand-written files are preserved: a target that exists and carries this run's
 * {@code @Generated} marker on no line of its own is left alone.
 *
 * <h2>Failing loudly</h2>
 *
 * A generator that matches nothing still exits 0, and the stale committed output still compiles —
 * which is how a moved input directory or a changed URL convention goes unnoticed for a release.
 * So an empty run is an error here, not an empty success: {@link #run()} throws
 * {@link GenerationException} when the input directory is absent, when it holds no SD files, and
 * when no SD matched. Logical SDs whose URL did not match are reported by URL, since a mismatch is
 * usually a typo in a canonical and the URL is the only thing that identifies which one.
 */
public final class LogicalModelEmitter {

    /**
     * Inherited from the base type; never re-declared on a generated subclass — but only for a
     * carrier that actually has that base type. See {@link ModelStyle#inheritsBaseFields()}.
     */
    static final Set<String> INHERITED_FIELDS = Set.of("id", "extension", "modifierExtension");

    private static final Map<String, TypeName> PRIMITIVES = Map.ofEntries(
            Map.entry("boolean", TypeName.get(Boolean.class)),
            Map.entry("integer", TypeName.get(Integer.class)),
            Map.entry("integer64", TypeName.get(Long.class)),
            Map.entry("positiveInt", TypeName.get(Integer.class)),
            Map.entry("unsignedInt", TypeName.get(Integer.class)),
            Map.entry("decimal", TypeName.get(BigDecimal.class)),
            Map.entry("string", TypeName.get(String.class)),
            Map.entry("code", TypeName.get(String.class)),
            Map.entry("id", TypeName.get(String.class)),
            Map.entry("uri", TypeName.get(String.class)),
            Map.entry("url", TypeName.get(String.class)),
            Map.entry("canonical", TypeName.get(String.class)),
            Map.entry("oid", TypeName.get(String.class)),
            Map.entry("uuid", TypeName.get(String.class)),
            Map.entry("markdown", TypeName.get(String.class)),
            Map.entry("base64Binary", TypeName.get(String.class)),
            Map.entry("xhtml", TypeName.get(String.class)),
            Map.entry("date", TypeName.get(LocalDate.class)),
            Map.entry("dateTime", TypeName.get(OffsetDateTime.class)),
            Map.entry("instant", TypeName.get(OffsetDateTime.class)),
            Map.entry("time", TypeName.get(LocalTime.class)));

    private final LogicalModelSpec spec;
    private final ObjectMapper json = new ObjectMapper();

    /** SD name → emitted type, populated in pass 1 so models can reference each other by name. */
    private final Map<String, ClassName> knownTypes = new HashMap<>();

    public LogicalModelEmitter(LogicalModelSpec spec) {
        this.spec = spec;
    }

    /** Run the generation. Throws {@link GenerationException} if nothing was generated. */
    public GenerationReport run() throws IOException {
        Path inputDir = spec.inputDir();
        if (!Files.isDirectory(inputDir)) {
            throw new GenerationException("input is not a directory: " + inputDir);
        }
        List<Path> sdFiles;
        try (var stream = Files.list(inputDir)) {
            sdFiles = stream.filter(p -> p.getFileName().toString().startsWith("StructureDefinition-")
                            && p.getFileName().toString().endsWith(".json"))
                    .sorted()
                    .toList();
        }
        if (sdFiles.isEmpty()) {
            throw new GenerationException("no StructureDefinition-*.json files in " + inputDir);
        }

        // Pass 1 — discover every logical SD we own, so cross-references between them resolve
        // during emission regardless of the order the files are read in.
        List<LogicalModel> plan = new ArrayList<>();
        List<JsonNode> roots = new ArrayList<>();
        List<ClassName> types = new ArrayList<>();
        List<String> urlMismatch = new ArrayList<>();
        int notLogical = 0;
        for (Path file : sdFiles) {
            JsonNode root = json.readTree(file.toFile());
            if (!"logical".equals(text(root, "kind"))) {
                notLogical++;
                continue;
            }
            String url = text(root, "url");
            Matcher m = spec.urlPattern().matcher(url == null ? "" : url);
            if (!m.matches()) {
                urlMismatch.add(url == null ? "(no url) " + file.getFileName() : url);
                continue;
            }
            String name = text(root, "name");
            if (name == null || name.isEmpty()) {
                urlMismatch.add(url + " (no name)");
                continue;
            }
            ClassName type = classNameFor(m);
            knownTypes.put(name, type);
            roots.add(root);
            types.add(type);
        }
        if (roots.isEmpty()) {
            throw new GenerationException("no logical StructureDefinition matched "
                    + spec.urlPattern().pattern()
                    + " in " + inputDir + " (" + sdFiles.size() + " SD file(s) read, " + notLogical
                    + " not logical, " + urlMismatch.size() + " with a non-matching url)");
        }
        for (String url : urlMismatch) {
            System.err.println("warn: logical SD skipped, url does not match the run's pattern: " + url);
        }

        // Pass 2 — resolve elements and emit.
        for (int i = 0; i < roots.size(); i++) {
            plan.add(resolve(types.get(i), roots.get(i)));
        }
        plan.sort(Comparator.comparing((LogicalModel s) -> s.type().packageName())
                .thenComparing(s -> s.type().simpleName()));
        System.out.printf("Discovered %d logical StructureDefinitions%n", plan.size());

        ModelWriter writer = writer();
        List<String> emitted = new ArrayList<>();
        List<String> preserved = new ArrayList<>();
        for (LogicalModel model : plan) {
            if (isHandWritten(model)) {
                preserved.add(model.label());
                System.out.println("  preserved hand-written " + model.label());
                continue;
            }
            writer.write(model);
            emitted.add(model.label());
            System.out.println("  emitted " + model.label());
        }
        System.out.printf("Done. Written: %d, preserved: %d%n", emitted.size(), preserved.size());
        return new GenerationReport(List.copyOf(emitted), List.copyOf(preserved), notLogical, List.copyOf(urlMismatch));
    }

    private ModelWriter writer() {
        return switch (spec.style()) {
            case LOMBOK_POJO -> new PojoWriter(spec);
            case WIRE_RECORD -> new WireRecordWriter(spec);
        };
    }

    /** Resolve an SD's parent and elements into the shape a writer consumes. */
    private LogicalModel resolve(ClassName type, JsonNode root) {
        String sdName = text(root, "name");
        String url = text(root, "url");

        TypeName superClass = spec.fallbackSuperclass();
        boolean extendsPeer = false;
        String base = text(root, "baseDefinition");
        if (base != null) {
            int pipe = base.indexOf('|');
            if (pipe >= 0) base = base.substring(0, pipe);
            Matcher bm = spec.urlPattern().matcher(base);
            if (bm.matches()) {
                superClass = classNameFor(bm);
                extendsPeer = true;
            }
        }

        // The differential carries only the elements THIS model introduces; re-declaring an
        // inherited field on a subclass would shadow the parent's. The snapshot includes inherited
        // elements and is only a safe fallback for SDs authored without a differential (rare).
        JsonNode differential = root.path("differential").path("element");
        JsonNode snapshot = root.path("snapshot").path("element");
        JsonNode source = differential.isArray() && !differential.isEmpty() ? differential : snapshot;

        // What the element paths are rooted at, read off the elements themselves rather than
        // assumed from a field of the SD. Tooling disagrees: the wearable IG roots a path at the
        // model's `name` (Msg.response), while SUSHI roots a logical model's paths at its `id`
        // (kirst-tvl-arst-2.tvlIsik) and sets `type` to the full canonical URL, so `type` is not
        // the root either. Taking the first segment of the first element's path is true for both,
        // and for an SD that omits the root element row altogether.
        String rootPath = sdName;
        if (source.isArray() && !source.isEmpty()) {
            String first = source.get(0).path("path").asString("");
            if (!first.isEmpty()) {
                int dot = first.indexOf('.');
                rootPath = dot < 0 ? first : first.substring(0, dot);
            }
        }

        // Every element is classified: emitted as a field, emitted as a nested type, or skipped
        // for a named reason. The run-end invariant below is what makes that exhaustive — a path
        // that is neither emitted nor explained fails the run instead of disappearing.
        Node tree = new Node();
        Set<String> read = new LinkedHashSet<>();
        Map<String, String> disposition = new LinkedHashMap<>();
        for (JsonNode el : source) {
            String path = el.path("path").asString("");
            read.add(path);
            if (path.equals(rootPath)) {
                disposition.put(path, "the model itself");
                continue;
            }
            if (!path.startsWith(rootPath + ".")) {
                disposition.put(path, "not under " + rootPath);
                continue;
            }
            tree.put(path.substring(rootPath.length() + 1).split("\\."), ElementRow.from(el));
        }

        // rootPath, not sdName: toFields keys its dispositions on the path it is given, and
        // those keys are compared against the paths actually read. Passing the class name
        // where the SD roots its paths at an id leaves every field correctly emitted and every
        // disposition filed under a path that does not exist.
        List<ModelField> fields = toFields(tree, rootPath, type, disposition);

        // A model that declared elements and yielded no fields. Guarded separately because the
        // unaccounted-path invariant below cannot see it: every dropped path carries a disposition
        // ("not under X"), so explaining all of them away satisfies an accounting built to catch
        // paths explained away one at a time. Mis-rooting the walk is exactly that shape, and it
        // emits a well-formed, correctly named, empty record for every model in the run while the
        // report says "Written: 45" and the build goes green.
        if (fields.isEmpty() && read.size() > 1) {
            throw new GenerationException(sdName + ": " + (read.size() - 1)
                    + " element path(s) were read and none became a field. The walk is rooted at \""
                    + rootPath + "\", taken from the first element's path; the paths read were "
                    + String.join(", ", read)
                    + ". An empty generated type compiles and serialises as an empty element, so"
                    + " this is a failure rather than a model with nothing in it.");
        }

        List<String> unaccounted =
                read.stream().filter(path -> !disposition.containsKey(path)).toList();
        if (!unaccounted.isEmpty()) {
            throw new GenerationException(sdName + ": " + unaccounted.size()
                    + " element(s) were read from the SD and are in neither the generated type nor"
                    + " the skip list: " + String.join(", ", unaccounted)
                    + ". A generated wire type that omits part of the message compiles, serialises"
                    + " and loses data in silence, so a path nobody accounted for is a failure.");
        }

        return new LogicalModel(
                type,
                sdName,
                url,
                root.path("abstract").asBoolean(false),
                superClass,
                extendsPeer,
                List.copyOf(fields),
                root,
                JavadocText.prose(text(root, "title"), text(root, "description")));
    }

    /**
     * Turn the children of {@code node} into fields, recursing into every nested group.
     *
     * <p>Nesting is not depth-limited. It was, once: the first version of this walk read one level
     * below the root and dropped anything deeper, which is harmless for the wearable models (they
     * are flat) and loses most of a message for an X-Road registry, where a response is routinely
     * {@code response.arved.arve.*}. Dropping was silent — exit 0, a record that compiles and
     * serialises, and seven of a message's sixty elements on the wire.
     *
     * @param path the element path of {@code node} itself, for accounting and error messages
     * @param owner the type the fields are declared in; nested types are declared inside it
     */
    /**
     * A member-type name that does not collide with any type enclosing it.
     *
     * <p>JLS 8.1 forbids a class sharing its simple name with an enclosing class, and a registry
     * schema reaches that shape as soon as it nests a repeated list inside a repeated list:
     * {@code statistikaAsutuseJargi.item.statistikaArstiJargi.item} wants an {@code Item} record
     * whose own grandparent is an {@code Item}. javac then reports "record Item is already defined
     * in record StatistikaAsutuseJargi", which reads like a duplicate sibling and is not one --
     * the tree is correctly nested, the name is simply unusable at that depth.
     *
     * <p>The clash is resolved by prefixing the parent's name ({@code StatistikaArstiJargiItem}),
     * repeatedly if that still collides, so the result is stable for a given schema and says where
     * it sits. Renaming only on collision keeps every other nested record's name the plain
     * capitalised segment, which is what the wearable and KIRST models already publish.
     */
    private static String uniqueNestedName(ClassName owner, String candidate) {
        String name = candidate;
        while (owner.simpleNames().contains(name)) {
            name = owner.simpleName() + name;
        }
        return name;
    }

    private List<ModelField> toFields(Node node, String path, ClassName owner, Map<String, String> disposition) {
        List<ModelField> fields = new ArrayList<>();
        for (Map.Entry<String, Node> entry : node.children().entrySet()) {
            String segment = entry.getKey();
            Node child = entry.getValue();
            String childPath = path + "." + segment;
            ElementRow head = child.head();
            String typeCode = head == null ? null : head.typeCode();

            if (!isJavaIdentifier(segment)) {
                skip(child, childPath, disposition, "its name is not a Java identifier (a choice element or a slice)");
                continue;
            }
            if (spec.style().inheritsBaseFields() && INHERITED_FIELDS.contains(segment)) {
                skip(child, childPath, disposition, "it is inherited from the base type");
                continue;
            }

            boolean hasChildren = !child.children().isEmpty();
            if ("BackboneElement".equals(typeCode) || (typeCode == null && hasChildren)) {
                String nestedName = uniqueNestedName(owner, capitalize(segment));
                ClassName nested = owner.nestedClass(nestedName);
                List<ModelField> children = toFields(child, childPath, nested, disposition);
                disposition.put(childPath, "a nested type holding " + children.size() + " field(s)");
                fields.add(new ModelField(
                        segment,
                        head == null ? segment : head.wireName(segment),
                        nested,
                        head != null && head.list(),
                        nestedName,
                        List.copyOf(children),
                        head == null ? null : head.doc(),
                        WireForm.ELEMENT));
                continue;
            }

            TypeName fieldType = resolveType(typeCode);
            if (fieldType == null) {
                skip(child, childPath, disposition, "it declares no type");
                continue;
            }
            disposition.put(childPath, "a field of type " + fieldType);
            if (hasChildren) {
                // Constraints on the sub-elements of a named type. The named type models them, so
                // they are accounted for without being emitted here.
                markSubtree(child, childPath, disposition, "modelled by " + fieldType);
            }
            fields.add(new ModelField(
                    segment,
                    head.wireName(segment),
                    fieldType,
                    head.list(),
                    null,
                    List.of(),
                    head.doc(),
                    head.wireForm()));
        }
        return fields;
    }

    /**
     * Record that an element is deliberately not emitted — unless it carries content, in which case
     * skipping it would drop a subtree, and that is a failure rather than a decision.
     */
    private static void skip(Node node, String path, Map<String, String> disposition, String reason) {
        boolean carriesContent = !node.children().isEmpty()
                || (node.head() != null && "BackboneElement".equals(node.head().typeCode()));
        if (carriesContent) {
            throw new GenerationException("element " + path + " is not emitted because " + reason
                    + ", but it carries sub-elements. Dropping it would omit part of the message in"
                    + " silence: rename it to something modellable, or take it out of the SD.");
        }
        disposition.put(path, "skipped: " + reason);
    }

    private static void markSubtree(Node node, String path, Map<String, String> disposition, String reason) {
        for (Map.Entry<String, Node> entry : node.children().entrySet()) {
            String childPath = path + "." + entry.getKey();
            disposition.put(childPath, reason);
            markSubtree(entry.getValue(), childPath, disposition, reason);
        }
    }

    /** One node of an SD's element tree: the row that declares it, if any, and its children. */
    private static final class Node {

        private final Map<String, Node> children = new LinkedHashMap<>();
        private ElementRow head;

        Map<String, Node> children() {
            return children;
        }

        ElementRow head() {
            return head;
        }

        void put(String[] segments, ElementRow row) {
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

    /** {@code List<T>} when the element repeats, otherwise {@code T}. */
    public static TypeName fieldType(ModelField field) {
        return field.list() ? ParameterizedTypeName.get(ClassName.get(List.class), field.type()) : field.type();
    }

    private ClassName classNameFor(Matcher match) {
        String sub = spec.typeNaming().subPackage(match);
        String pkg = sub == null || sub.isEmpty() ? spec.basePackage() : spec.basePackage() + "." + sub;
        return ClassName.get(pkg, spec.typeNaming().typeName(match));
    }

    /**
     * Resolve a single type code: a FHIR primitive, a URL pointing at another model in this run, a
     * bare name of one, or a capitalised name assumed to be a datatype. Unknown lowercase codes
     * fall back to {@code String} so the field still compiles.
     */
    private TypeName resolveType(String typeCode) {
        if (typeCode == null) return null;
        TypeName p = PRIMITIVES.get(typeCode);
        if (p != null) return p;
        Matcher m = spec.urlPattern().matcher(typeCode);
        if (m.matches()) {
            return classNameFor(m);
        }
        ClassName known = knownTypes.get(typeCode);
        if (known != null) return known;
        if (Character.isUpperCase(typeCode.charAt(0))) {
            if ("BackboneElement".equals(typeCode)) return null;
            return ClassName.get(spec.datatypePackage(), typeCode);
        }
        return TypeName.get(String.class);
    }

    /**
     * True when the target file exists and is not ours to overwrite.
     *
     * <p>The marker has to be matched as a whole line, not as a substring. A file that documents why
     * it carries no marker necessarily quotes the marker — and a substring test then reads that
     * sentence as the marker, claims the file, and deletes the documentation that explained itself.
     * That is not hypothetical: it is what the first eleven preserved wearable models did to a
     * {@code contains} check.
     */
    private boolean isHandWritten(LogicalModel model) throws IOException {
        Path target = spec.outputDir()
                .resolve(model.type().packageName().replace('.', '/'))
                .resolve(model.type().simpleName() + ".java");
        if (!Files.exists(target)) return false;
        String marker = spec.generatedMarker();
        // Whole file, not a prefix: a line-based scan over a truncated buffer can split the line
        // being looked for. A model source is a few kilobytes.
        for (String line :
                Files.readString(target, StandardCharsets.UTF_8).lines().toList()) {
            if (line.strip().equals(marker)) return false;
        }
        return true;
    }

    static boolean isJavaIdentifier(String name) {
        if (name == null || name.isEmpty()) return false;
        if (!Character.isJavaIdentifierStart(name.charAt(0))) return false;
        for (int i = 1; i < name.length(); i++) {
            if (!Character.isJavaIdentifierPart(name.charAt(i))) return false;
        }
        return !JAVA_KEYWORDS.contains(name);
    }

    static String capitalize(String s) {
        return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    static String text(JsonNode n, String f) {
        JsonNode v = n.path(f);
        return v.isString() ? v.asString() : null;
    }

    /**
     * Read a {@code valueX} off the first extension with {@code url} on {@code node}.
     *
     * @param valueField e.g. {@code valueCode}, {@code valueString}, {@code valueUri}
     */
    static String extension(JsonNode node, String url, String valueField) {
        JsonNode exts = node.path("extension");
        if (!exts.isArray()) return null;
        for (JsonNode ext : exts) {
            if (url.equals(text(ext, "url"))) {
                return text(ext, valueField);
            }
        }
        return null;
    }

    /** Reduced element row carrying only what emission needs. */
    record ElementRow(
            String path, String typeCode, boolean list, String wireNameOverride, String doc, WireForm wireForm) {

        static ElementRow from(JsonNode el) {
            String path = el.path("path").asString("");
            JsonNode typeArray = el.path("type");
            String typeCode = (typeArray.isArray() && !typeArray.isEmpty())
                    ? typeArray.get(0).path("code").asString(null)
                    : null;
            JsonNode max = el.path("max");
            boolean list = max.isString() && ("*".equals(max.asString()) || parseInt(max.asString()) > 1);
            return new ElementRow(
                    path,
                    typeCode,
                    list,
                    extension(el, WireExtensions.WIRE_NAME, "valueString"),
                    // short first: it is the one-line summary, and definition is often the same
                    // sentence at length. Rendering drops the duplicate.
                    JavadocText.prose(text(el, "short"), text(el, "definition")),
                    WireForm.fromCode(extension(el, WireExtensions.FORM, "valueCode")));
        }

        String wireName(String fallback) {
            return wireNameOverride == null || wireNameOverride.isEmpty() ? fallback : wireNameOverride;
        }

        private static int parseInt(String s) {
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                return 1;
            }
        }
    }

    private static final Set<String> JAVA_KEYWORDS = Set.of(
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
