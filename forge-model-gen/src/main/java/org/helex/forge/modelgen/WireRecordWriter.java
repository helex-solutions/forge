package org.helex.forge.modelgen;

import com.squareup.javapoet.ClassName;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Emits a logical model as a Java {@code record} carrying Jackson XML annotations — the carrier for
 * a model that describes an XML-on-the-wire structure such as an X-Road producer's
 * {@code xsd:sequence}.
 *
 * <h2>Why a record and not a Lombok POJO</h2>
 *
 * Three reasons, in order of weight:
 *
 * <ol>
 *   <li><b>Order.</b> Element order is load-bearing: a reordered sequence is rejected by the
 *       registry, not tolerated. A record's components serialise in declaration order, which is the
 *       canonical-constructor order the compiler records — a property of the class file, not of
 *       reflection. A POJO's property order comes from Jackson's field/getter discovery, which is
 *       not specified to follow declaration order.
 *   <li><b>House style.</b> 84 of the 86 hand-written X-Road DTOs are records. Generated and
 *       hand-written wire types sit side by side in the same packages and are read together; one
 *       carrier means one set of habits.
 *   <li><b>Immutability.</b> A wire message is a value that was received or is about to be sent.
 *       Lombok's chained setters invite mutation after the fact.
 * </ol>
 *
 * The cost is real and worth naming: JavaPoet 1.13 cannot emit records (see {@link SourceNames}),
 * so this writer builds source text while {@link PojoWriter} builds a {@code TypeSpec}. Formatting
 * is therefore this class's problem rather than JavaPoet's — the output aims to be what
 * palantir-java-format would produce, and the repo's {@code spotless} remains the authority. A
 * record also cannot extend another type, which is why a wire model may not have a logical parent
 * (below).
 *
 * <h2>The namespace asymmetry</h2>
 *
 * A request-path record repeats the namespace on every property; a response-path record carries it
 * on the root element only. That is not an oversight in the hand-written records — it is the
 * difference between marshalling and parsing:
 *
 * <ul>
 *   <li><b>Marshalling.</b> KIRST is namespace-strict: a request element without the producer
 *       namespace is rejected outright ({@code invalid_soap "envelope missing"}). Every element we
 *       write must carry it.
 *   <li><b>Parsing.</b> Jackson's XML parser matches an incoming element by local name. Demanding a
 *       namespace on a response property buys no safety and costs fidelity the first time the
 *       provider answers in a namespace we did not predict — a versioned one, or the SOAP body's
 *       default.
 * </ul>
 *
 * <p>So the direction has to be known per model, and this writer will not guess it. It is declared
 * on the SD with {@link WireExtensions#DIRECTION} ({@code valueCode} {@code request} or
 * {@code response}) and is required: a wire-mode SD without it fails the run. The alternatives were
 * weighed and rejected —
 *
 * <ul>
 *   <li>a <b>generator flag</b> would force one run per direction and silently mislabel a model the
 *       day it moves between runs, with no trace in the model itself;
 *   <li>a <b>name convention</b> ({@code *Request} / {@code *Response}) ties wire semantics to an
 *       identifier, and breaks on the first type that is named for the operation rather than the
 *       direction, or that both paths share.
 * </ul>
 *
 * The direction is a fact about the message, so it travels with the message.
 *
 * <h2>{@code @JsonPropertyOrder}, emitted explicitly</h2>
 *
 * There is no {@code @JsonPropertyOrder} anywhere in Forge today: wire order is an implicit
 * invariant held up by the order someone typed the components in. This writer makes it explicit, on
 * every record it emits. The annotation is redundant the day it is written and that is the point —
 * it states the contract the registry enforces, it survives an alphabetising refactor or a
 * conversion to a POJO, and it gives a reviewer a single line to diff against the WSDL's
 * {@code xsd:sequence} instead of counting components. It costs one line per type in a file nobody
 * hand-edits.
 *
 * <h2>Repeating elements</h2>
 *
 * A repeating element is emitted as {@code List<T>} with
 * {@code @JacksonXmlElementWrapper(useWrapping = false)}, because the X-Road idiom models the
 * wrapper as its own type — {@code <teenused><item/><item/></teenused>} is a {@code Teenused}
 * record holding an unwrapped {@code List<RtaTeenus> item}. Letting Jackson synthesise the wrapper
 * instead would emit {@code <item><item/></item>}.
 */
final class WireRecordWriter implements ModelWriter {

    private static final ClassName XML_ROOT =
            ClassName.get("tools.jackson.dataformat.xml.annotation", "JacksonXmlRootElement");
    private static final ClassName XML_PROPERTY =
            ClassName.get("tools.jackson.dataformat.xml.annotation", "JacksonXmlProperty");
    private static final ClassName XML_TEXT =
            ClassName.get("tools.jackson.dataformat.xml.annotation", "JacksonXmlText");
    private static final ClassName XML_WRAPPER =
            ClassName.get("tools.jackson.dataformat.xml.annotation", "JacksonXmlElementWrapper");
    private static final ClassName PROPERTY_ORDER =
            ClassName.get("com.fasterxml.jackson.annotation", "JsonPropertyOrder");
    private static final ClassName JSON_DESERIALIZE =
            ClassName.get("tools.jackson.databind.annotation", "JsonDeserialize");
    private static final ClassName STD_CONVERTER = ClassName.get("tools.jackson.databind.util", "StdConverter");
    private static final ClassName JSON_NODE = ClassName.get("tools.jackson.databind", "JsonNode");
    private static final ClassName GENERATED = ClassName.get("javax.annotation.processing", "Generated");

    /** palantir-java-format's line limit, the point at which a component wraps. */
    private static final int MAX_LINE = 120;

    private final LogicalModelSpec spec;

    WireRecordWriter(LogicalModelSpec spec) {
        this.spec = spec;
    }

    @Override
    public void write(LogicalModel model) throws IOException {
        if (model.extendsPeer()) {
            throw new GenerationException("wire model " + model.sdName()
                    + " has a logical baseDefinition (" + model.superClass()
                    + "), which a record cannot extend. Inline the base type's elements into this"
                    + " model: whether an xsd:extension puts the base particles before or after the"
                    + " derived ones is the author's call, and guessing it produces a reordered"
                    + " sequence the registry rejects.");
        }
        WireDirection direction = WireDirection.fromCode(
                LogicalModelEmitter.extension(model.root(), WireExtensions.DIRECTION, "valueCode"));
        if (direction == null) {
            throw new GenerationException("wire model " + model.sdName() + " does not declare "
                    + WireExtensions.DIRECTION + " (valueCode: request | response). The direction decides"
                    + " whether the namespace is repeated on every property, and there is no safe default.");
        }

        String pkg = model.type().packageName();
        String typeName = model.type().simpleName();
        SourceNames names = new SourceNames(pkg, typeName, declaredNames(typeName, model.fields()));

        // Only a message is ever a document root, and a message is the model that names its root
        // element: @JacksonXmlRootElement is consulted nowhere else, and stamping it on a data type
        // states an element name the type will never be serialised under. 18 of the 56 hand-written
        // X-Road records carry it — the requests and the responses, not the types they are built
        // from.
        String rootName = LogicalModelEmitter.extension(model.root(), WireExtensions.WIRE_NAME, "valueString");
        boolean message = rootName != null && !rootName.isEmpty();
        String namespace = namespaceRef(model, names);

        // Body first: rendering is what registers the imports.
        StringBuilder body = new StringBuilder();
        renderRecord(body, names, typeName, model.fields(), direction, namespace, 0);

        StringBuilder out = new StringBuilder();
        out.append("package ").append(pkg).append(";\n\n");
        if (message) names.use(XML_ROOT);
        names.use(PROPERTY_ORDER);
        names.use(GENERATED);
        for (String imp : names.imports()) {
            out.append("import ").append(imp).append(";\n");
        }
        out.append('\n');
        appendJavadoc(
                out,
                "",
                model.fields(),
                message
                        ? "{@code " + rootName + "} — generated wire message."
                        : "{@code " + typeName + "} — generated wire type.",
                message
                        ? null
                        : "<p>Carries no {@code @JacksonXmlRootElement}: it declares no"
                                + " {@code wire-name}, so it is a type a message is built from\n"
                                + "rather than a message, and is never a document root.",
                JavadocText.continuation(model.doc()),
                "<p>Generated by {@code " + spec.generatorName() + "} from\n{@code " + model.url() + "}.",
                "<p>Do not hand-edit — regenerate from the logical model. The component order is the\n"
                        + "schema's element order and is load-bearing: a reordered sequence is rejected.");
        if (message) {
            out.append("@")
                    .append(names.ref(XML_ROOT))
                    .append("(localName = \"")
                    .append(rootName)
                    .append("\", namespace = ")
                    .append(namespace)
                    .append(")\n");
        }
        if (!model.fields().isEmpty()) {
            out.append(propertyOrder(names, model.fields())).append('\n');
        }
        out.append("@")
                .append(names.ref(GENERATED))
                .append("(\"")
                .append(spec.generatorName())
                .append("\")\n");
        out.append(body);

        Path target = spec.outputDir().resolve(pkg.replace('.', '/')).resolve(typeName + ".java");
        Files.createDirectories(target.getParent());
        Files.writeString(target, out.toString(), StandardCharsets.UTF_8);
    }

    /** The top-level type and every nested record the file will declare, at any depth. */
    private static Set<String> declaredNames(String typeName, List<ModelField> fields) {
        Set<String> out = new HashSet<>();
        out.add(typeName);
        collectNested(fields, out);
        return out;
    }

    private static void collectNested(List<ModelField> fields, Set<String> out) {
        for (ModelField f : fields) {
            if (f.isGroup()) {
                out.add(f.nestedName());
                collectNested(f.children(), out);
            }
        }
    }

    /**
     * Render {@code public record Name(components) { nested… }} at {@code depth} levels of
     * indentation. The root record's own annotations are written by the caller, which has the file
     * header to assemble around them; a nested record's are written here.
     */
    private void renderRecord(
            StringBuilder out,
            SourceNames names,
            String typeName,
            List<ModelField> fields,
            WireDirection direction,
            String namespace,
            int depth) {
        String indent = "    ".repeat(depth);
        String inner = indent + "    ";

        if (fields.isEmpty()) {
            out.append(indent).append("public record ").append(typeName).append("() {}\n");
            return;
        }

        boolean text = fields.stream().anyMatch(f -> f.wireForm() == WireForm.TEXT);
        if (text) {
            out.append(indent)
                    .append("@")
                    .append(names.ref(JSON_DESERIALIZE))
                    .append("(converter = ")
                    .append(typeName)
                    .append(".FromXml.class)\n");
        }
        out.append(indent).append("public record ").append(typeName).append("(\n");
        for (int i = 0; i < fields.size(); i++) {
            ModelField field = fields.get(i);
            String annotations = componentAnnotations(names, field, direction, namespace);
            String declaration = names.ref(LogicalModelEmitter.fieldType(field)) + " " + field.name();
            String tail = i == fields.size() - 1 ? "" : ",";
            String oneLine = inner + "    " + annotations + " " + declaration + tail;
            if (oneLine.length() <= MAX_LINE) {
                out.append(oneLine).append('\n');
            } else {
                // What palantir does with a signature that will not fit: the annotations on their
                // own line, the component indented one step further.
                out.append(inner).append("    ").append(annotations).append('\n');
                out.append(inner)
                        .append("            ")
                        .append(declaration)
                        .append(tail)
                        .append('\n');
            }
        }

        List<ModelField> groups = fields.stream().filter(ModelField::isGroup).toList();
        if (text) {
            trimLastNewline(out);
            out.append(") {\n\n");
            renderTextConverter(out, names, typeName, fields, inner);
            out.append(indent).append("}\n");
            return;
        }
        if (groups.isEmpty()) {
            // Close the component list and the (empty) body on the last component's line.
            trimLastNewline(out);
            out.append(") {}\n");
            return;
        }
        trimLastNewline(out);
        out.append(") {\n");
        for (ModelField group : groups) {
            out.append('\n');
            appendJavadoc(out, inner, group.children(), JavadocText.render(group.doc()));
            if (!group.children().isEmpty()) {
                out.append(inner).append(propertyOrder(names, group.children())).append('\n');
            }
            renderRecord(out, names, group.nestedName(), group.children(), direction, namespace, depth + 1);
        }
        out.append(indent).append("}\n");
    }

    /**
     * Write a javadoc comment at {@code indent} from the paragraphs given — nulls dropped, so a
     * caller can pass {@code JavadocText.render(…)} straight through — plus one {@code @param} per
     * component that the SD describes, in component order.
     *
     * <p>Nothing is written when there is nothing to say: a record whose SD carries no prose at all
     * and whose caller passes no boilerplate gets no empty comment. Component order is the schema's
     * order, so the {@code @param} list doubles as a second reading of the sequence.
     */
    /**
     * The reader for a record carrying an element's text ({@code xsd:simpleContent}).
     *
     * <p>Jackson writes {@code @JacksonXmlText} on a record component correctly but cannot read it
     * back: the XML module names the text property {@code ""}, and a record's canonical constructor
     * has no parameter of that name ("Could not find creator property with name ''", 2.18). An
     * explicit {@code @JsonCreator} cannot name a parameter {@code ""} either. So the element is
     * read as a tree -- text-only arrives as a scalar, text with attributes as an object whose text
     * sits under {@code ""} -- and converted here. A simpleContent type has no child elements, so
     * every other field is an attribute of a simple type.
     */
    private void renderTextConverter(
            StringBuilder out, SourceNames names, String typeName, List<ModelField> fields, String indent) {
        String in = indent + "    ";
        String node = names.ref(JSON_NODE);
        out.append(indent)
                .append("static final class FromXml extends ")
                .append(names.ref(STD_CONVERTER))
                .append("<")
                .append(node)
                .append(", ")
                .append(typeName)
                .append("> {\n");
        out.append(in).append("@Override\n");
        out.append(in)
                .append("public ")
                .append(typeName)
                .append(" convert(")
                .append(node)
                .append(" xml) {\n");
        List<String> args = new ArrayList<>();
        for (ModelField field : fields) {
            if (field.list() || field.isGroup()) {
                throw new GenerationException(typeName + "." + field.name()
                        + ": a record holding an element's text can only carry attributes beside it,"
                        + " not a repeated or nested field");
            }
            String source = field.wireForm() == WireForm.TEXT
                    ? "xml.isObject() ? xml.get(\"\") : xml"
                    : "xml.isObject() ? xml.get(\"" + field.wireName() + "\") : null";
            args.add(parse(names, field, "(" + source + ")"));
        }
        out.append(in).append("    return new ").append(typeName).append("(\n");
        for (int i = 0; i < args.size(); i++) {
            out.append(in).append("            ").append(args.get(i)).append(i == args.size() - 1 ? ");\n" : ",\n");
        }
        out.append(in).append("}\n\n");
        out.append(in).append("private static String text(").append(node).append(" n) {\n");
        out.append(in).append("    return n == null || n.isNull() ? null : n.asString();\n");
        out.append(in).append("}\n");
        if (args.stream().anyMatch(a -> a.startsWith("map("))) {
            out.append('\n');
            out.append(in)
                    .append("private static <T> T map(String s, java.util.function.Function<String, T> parse) {\n");
            out.append(in).append("    return s == null ? null : parse.apply(s);\n");
            out.append(in).append("}\n");
        }
        out.append(indent).append("}\n");
    }

    /** {@code text(node)} parsed into the field's Java type. */
    private static String parse(SourceNames names, ModelField field, String node) {
        String raw = "text" + node;
        String type = field.type().toString();
        return switch (type) {
            case "java.lang.String" -> raw;
            case "java.lang.Integer" -> "map(" + raw + ", Integer::valueOf)";
            case "java.lang.Long" -> "map(" + raw + ", Long::valueOf)";
            case "java.lang.Boolean" -> "map(" + raw + ", Boolean::valueOf)";
            case "java.math.BigDecimal" -> "map(" + raw + ", java.math.BigDecimal::new)";
            case "java.time.LocalDate" -> "map(" + raw + ", java.time.LocalDate::parse)";
            default ->
                throw new GenerationException("attribute or text " + field.name() + " is typed " + type
                        + ", which the text-record reader does not parse. Add it to WireRecordWriter.parse().");
        };
    }

    private static void appendJavadoc(StringBuilder out, String indent, List<ModelField> fields, String... paragraphs) {
        List<String> blocks = new ArrayList<>();
        for (String paragraph : paragraphs) {
            if (paragraph != null && !paragraph.isBlank()) blocks.add(paragraph);
        }
        List<String> tags = new ArrayList<>();
        for (ModelField field : fields) {
            String tag = JavadocText.blockTag("@param " + field.name(), field.doc());
            if (tag != null) tags.add(tag);
        }
        if (blocks.isEmpty() && tags.isEmpty()) return;
        if (!tags.isEmpty()) blocks.add(String.join("\n", tags));

        out.append(indent).append("/**\n");
        for (int i = 0; i < blocks.size(); i++) {
            if (i > 0) out.append(indent).append(" *\n");
            for (String line : blocks.get(i).split("\n", -1)) {
                out.append(indent).append(" *");
                if (!line.isEmpty()) out.append(' ').append(line);
                out.append('\n');
            }
        }
        out.append(indent).append(" */\n");
    }

    private static void trimLastNewline(StringBuilder out) {
        if (!out.isEmpty() && out.charAt(out.length() - 1) == '\n') {
            out.setLength(out.length() - 1);
        }
    }

    private String componentAnnotations(
            SourceNames names, ModelField field, WireDirection direction, String namespace) {
        List<String> parts = new ArrayList<>();
        if (field.wireForm() == WireForm.TEXT) {
            // The parent element's own text: no name and no namespace of its own.
            return "@" + names.ref(XML_TEXT);
        }
        StringBuilder property = new StringBuilder("@").append(names.ref(XML_PROPERTY));
        if (field.wireForm() == WireForm.ATTRIBUTE) {
            // Unqualified whatever the direction: the schemas leave attributeFormDefault at its
            // default, and a namespaced attribute is a different attribute to the registry.
            return property.append("(isAttribute = true, localName = \"")
                    .append(field.wireName())
                    .append("\")")
                    .toString();
        }
        property.append("(localName = \"").append(field.wireName()).append('"');
        if (direction == WireDirection.REQUEST) {
            property.append(", namespace = ").append(namespace);
        }
        parts.add(property.append(')').toString());
        if (field.list()) {
            parts.add("@" + names.ref(XML_WRAPPER) + "(useWrapping = false)");
        }
        return String.join(" ", parts);
    }

    private String propertyOrder(SourceNames names, List<ModelField> fields) {
        String list = fields.stream().map(f -> "\"" + f.wireName() + "\"").collect(Collectors.joining(", "));
        return "@" + names.ref(PROPERTY_ORDER) + "({" + list + "})";
    }

    /**
     * The namespace expression: the run's constant where it holds the model's namespace, otherwise
     * whatever the model declares, otherwise the run's configuration.
     *
     * <p>A model's own {@code wire-namespace} is authoritative over the run's default — that is
     * what lets one run emit a versioned or second producer's namespace. But when it is the very
     * URI the configured constant holds, emitting it inline would put a second copy of the string
     * next to hand-written records that read the constant, which is the drift
     * {@link WireOptions#constant(com.squareup.javapoet.ClassName, String, String)} exists to
     * prevent.
     */
    private String namespaceRef(LogicalModel model, SourceNames names) {
        WireOptions wire = spec.wireOptions();
        String override = LogicalModelEmitter.extension(model.root(), WireExtensions.NAMESPACE, "valueUri");
        boolean declared = override != null && !override.isEmpty();
        // Decide before naming the holder: names.ref registers an import as a side effect, so
        // computing the constant expression for a model that then emits a literal leaves an
        // unused import of the namespace holder in the file.
        boolean useConstant = wire.namespaceHolder() != null && (!declared || override.equals(wire.constantValue()));
        if (useConstant) {
            return names.ref(wire.namespaceHolder()) + "." + wire.namespaceField();
        }
        return "\"" + (declared ? override : wire.namespaceLiteral()) + "\"";
    }
}
