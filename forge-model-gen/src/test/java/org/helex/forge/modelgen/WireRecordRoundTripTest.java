package org.helex.forge.modelgen;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.squareup.javapoet.ClassName;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import tools.jackson.dataformat.xml.XmlMapper;

/**
 * The wire carrier, end to end: a small logical model is generated into a record, the record is
 * compiled, an instance is serialised with an {@code XmlMapper}, and the resulting document is
 * checked for element order.
 *
 * <p>Order is asserted with {@code indexOf} on the serialised XML, never with {@code contains}. A
 * {@code contains} assertion is satisfied by a document whose elements are in any order at all,
 * which is the one failure that matters here: a registry rejects a reordered {@code xsd:sequence},
 * and the test that was meant to catch it would stay green. The fixture's elements are deliberately
 * not in alphabetical order, so a sort anywhere in the pipeline shows up.
 */
class WireRecordRoundTripTest {

    private static final String SUB = "probe";

    /** zulu, alpha, mike — not alphabetical, so an accidental sort is visible. */
    private static SdFixtures orderProbe() {
        return SdFixtures.logical(SUB, "OrderProbeRequest")
                .element("zulu", "string")
                .element("alpha", "string")
                .element("mike", "integer")
                .element("items", "BackboneElement")
                .list("items.item", "string");
    }

    private static LogicalModelSpec.Builder wireSpec(Path input, Path output) {
        return SdFixtures.spec(input, output)
                .generatorName("forge-probe-gen")
                .basePackage("org.helex.forge.modelgen.wire")
                .style(ModelStyle.WIRE_RECORD)
                .wireOptions(WireOptions.constant(ClassName.get("org.helex.forge.modelgen", "ProbeNs"), "NS"));
    }

    private static Path generate(Path tmp, SdFixtures sd) throws IOException {
        Path input = tmp.resolve("sd");
        sd.writeTo(input);
        Path out = tmp.resolve("gen");
        new LogicalModelEmitter(wireSpec(input, out).build()).run();
        return out;
    }

    private static String source(Path out, String name) throws IOException {
        return Files.readString(out.resolve("org/helex/forge/modelgen/wire/" + SUB + "/" + name + ".java"));
    }

    @Test
    void serialisesComponentsInTheSchemasElementOrder(@TempDir Path tmp) throws Exception {
        Path out = generate(tmp, orderProbe().wireRequest("order_probe"));
        ClassLoader loader = GeneratedSources.compile(out, tmp.resolve("classes"));

        Class<?> type = loader.loadClass("org.helex.forge.modelgen.wire.probe.OrderProbeRequest");
        Class<?> items = loader.loadClass("org.helex.forge.modelgen.wire.probe.OrderProbeRequest$Items");
        Object itemsValue = single(items).newInstance(List.of("first", "second"));
        Object message = single(type).newInstance("Z", "A", 7, itemsValue);

        String xml = new XmlMapper().writeValueAsString(message);

        // Order, by position in the document. `contains` cannot see a reordering; this can.
        int zulu = xml.indexOf("zulu");
        int alpha = xml.indexOf("alpha");
        int mike = xml.indexOf("mike");
        int itemsAt = xml.indexOf("items");
        assertThat(zulu).as("zulu present in %s", xml).isGreaterThanOrEqualTo(0);
        assertThat(zulu).as("zulu before alpha in %s", xml).isLessThan(alpha);
        assertThat(alpha).as("alpha before mike in %s", xml).isLessThan(mike);
        assertThat(mike).as("mike before items in %s", xml).isLessThan(itemsAt);

        // The repeating element is unwrapped inside its own wrapper type: two sibling <item>
        // elements under <items>, not Jackson's synthesised <item><item>…</item></item>.
        assertThat(xml.indexOf("first")).isLessThan(xml.indexOf("second"));
        assertThat(countOccurrences(xml, "<item>")).isEqualTo(2);

        // And back: the annotations have to bind in both directions, or the record is only half a
        // wire type. Jackson reads a record through its canonical constructor.
        Object parsed = new XmlMapper().readValue(xml, type);
        assertThat(parsed).isEqualTo(message);
    }

    @Test
    void reorderingTheModelReordersTheDocument(@TempDir Path tmp) throws Exception {
        // The same three elements, declared the other way round. If the assertion above passed by
        // accident — because the emitter happens to sort, or because Jackson imposes its own order
        // — this test would produce the same document and fail.
        SdFixtures reversed = SdFixtures.logical(SUB, "OrderProbeRequest")
                .element("mike", "integer")
                .element("alpha", "string")
                .element("zulu", "string")
                .wireRequest("order_probe");
        Path out = generate(tmp, reversed);
        ClassLoader loader = GeneratedSources.compile(out, tmp.resolve("classes"));

        Class<?> type = loader.loadClass("org.helex.forge.modelgen.wire.probe.OrderProbeRequest");
        String xml = new XmlMapper().writeValueAsString(single(type).newInstance(7, "A", "Z"));

        assertThat(xml.indexOf("mike")).as("mike before alpha in %s", xml).isLessThan(xml.indexOf("alpha"));
        assertThat(xml.indexOf("alpha")).as("alpha before zulu in %s", xml).isLessThan(xml.indexOf("zulu"));
    }

    @Test
    void statesTheOrderExplicitlyAsWellAsImplyingItFromTheComponents(@TempDir Path tmp) throws IOException {
        Path out = generate(tmp, orderProbe().wireRequest("order_probe"));
        String java = source(out, "OrderProbeRequest");

        assertThat(java)
                .contains("@JsonPropertyOrder({\"zulu\", \"alpha\", \"mike\", \"items\"})")
                .contains("@JsonPropertyOrder({\"item\"})")
                .contains("public record OrderProbeRequest(")
                .contains("public record Items(");
    }

    @Test
    void aRequestRepeatsTheNamespaceOnEveryProperty(@TempDir Path tmp) throws IOException {
        Path out = generate(tmp, orderProbe().wireRequest("order_probe"));
        String java = source(out, "OrderProbeRequest");

        assertThat(java).contains("@JacksonXmlRootElement(localName = \"order_probe\", namespace = ProbeNs.NS)");
        assertThat(countOccurrences(java, "@JacksonXmlProperty(localName = "))
                .as("one property annotation per component, including the nested record's")
                .isEqualTo(5);
        assertThat(countOccurrences(java, "namespace = ProbeNs.NS"))
                .as("the root plus all five properties carry the namespace")
                .isEqualTo(6);
        assertThat(java).contains("@JacksonXmlElementWrapper(useWrapping = false)");
        assertThat(java).contains("import org.helex.forge.modelgen.ProbeNs;");
    }

    @Test
    void aResponseCarriesTheNamespaceOnTheRootOnly(@TempDir Path tmp) throws IOException {
        Path out = generate(
                tmp,
                SdFixtures.logical(SUB, "OrderProbeResponse")
                        .element("zulu", "string")
                        .element("alpha", "string")
                        .wireResponse("order_probeResponse"));
        String java = source(out, "OrderProbeResponse");

        assertThat(java)
                .contains("@JacksonXmlRootElement(localName = \"order_probeResponse\", namespace = ProbeNs.NS)");
        assertThat(countOccurrences(java, "namespace = ProbeNs.NS"))
                .as("the root element, and nothing else")
                .isEqualTo(1);
        assertThat(java).contains("@JacksonXmlProperty(localName = \"zulu\") String zulu,");
    }

    @Test
    void honoursAWireNameOverrideOnAnElement(@TempDir Path tmp) throws IOException {
        Path out = generate(
                tmp,
                SdFixtures.logical(SUB, "RenamedRequest")
                        .element("personalId", "string", "1", "isikukood")
                        .wireRequest("renamed"));
        String java = source(out, "RenamedRequest");

        assertThat(java)
                .contains("@JacksonXmlProperty(localName = \"isikukood\", namespace = ProbeNs.NS) String personalId")
                .contains("@JsonPropertyOrder({\"isikukood\"})");
    }

    /**
     * An {@code xsd:simpleContent} type -- text plus attributes -- round-trips as one element. KIRST's
     * {@code ContentRef} is this shape (a base64 attachment body beside an {@code href}); before
     * {@code wire-form} it generated as an empty record and the body never reached the wire.
     */
    @Test
    void writesAnAttributeAndTheElementsTextInsteadOfChildElements(@TempDir Path tmp) throws Exception {
        Path out = generate(
                tmp,
                SdFixtures.logical(SUB, "AttachmentRequest")
                        .element("name", "string")
                        .element("content", "BackboneElement")
                        .formed("content.value", "base64Binary", "text")
                        .formed("content.href", "string", "attribute")
                        .wireRequest("attachment"));
        String java = source(out, "AttachmentRequest");
        assertThat(java)
                .contains("@JacksonXmlText String value")
                .contains("@JacksonXmlProperty(isAttribute = true, localName = \"href\") String href");

        ClassLoader loader = GeneratedSources.compile(out, tmp.resolve("classes"));
        Class<?> type = loader.loadClass("org.helex.forge.modelgen.wire.probe.AttachmentRequest");
        Class<?> content = loader.loadClass("org.helex.forge.modelgen.wire.probe.AttachmentRequest$Content");
        Object message = single(type).newInstance("a.pdf", single(content).newInstance("QUJD", "ref-1"));

        String xml = new XmlMapper().writeValueAsString(message);
        assertThat(xml)
                .as("the body is the element's text and href its attribute, in %s", xml)
                .containsPattern("<content [^>]*href=\"ref-1\"[^>]*>QUJD</content>");
        assertThat(new XmlMapper().readValue(xml, type)).isEqualTo(message);
    }

    /** An attribute beside child elements -- KIRST's erkkaartBatch: a required batch_id and a row_count. */
    @Test
    void readsAndWritesAnAttributeBesideChildElements(@TempDir Path tmp) throws Exception {
        Path out = generate(
                tmp,
                SdFixtures.logical(SUB, "BatchResponse")
                        .element("batch", "BackboneElement")
                        .list("batch.row", "string")
                        .formed("batch.batchId", "string", "attribute")
                        .formed("batch.rowCount", "integer", "attribute")
                        .wireResponse("batch_response"));
        ClassLoader loader = GeneratedSources.compile(out, tmp.resolve("classes"));
        Class<?> type = loader.loadClass("org.helex.forge.modelgen.wire.probe.BatchResponse");
        Class<?> batch = loader.loadClass("org.helex.forge.modelgen.wire.probe.BatchResponse$Batch");
        Object message = single(type).newInstance(single(batch).newInstance(List.of("r1", "r2"), "B-7", 2));

        String xml = new XmlMapper().writeValueAsString(message);
        assertThat(xml).containsPattern("<batch [^>]*batchId=\"B-7\"[^>]*rowCount=\"2\"");
        assertThat(new XmlMapper().readValue(xml, type)).isEqualTo(message);
    }

    @Test
    void honoursANamespaceOverrideOnTheModel(@TempDir Path tmp) throws IOException {
        Path out = generate(
                tmp,
                SdFixtures.logical(SUB, "OtherProducerRequest")
                        .element("zulu", "string")
                        .wireRequest("other")
                        .extensionUri(WireExtensions.NAMESPACE, "http://other.x-road.test"));
        String java = source(out, "OtherProducerRequest");

        assertThat(java).contains("namespace = \"http://other.x-road.test\"").doesNotContain("ProbeNs");
    }

    @Test
    void refusesAModelThatDoesNotDeclareItsDirection(@TempDir Path tmp) {
        assertThatThrownBy(() -> generate(tmp, orderProbe()))
                .isInstanceOf(GenerationException.class)
                .hasMessageContaining("does not declare")
                .hasMessageContaining(WireExtensions.DIRECTION);
    }

    @Test
    void refusesAModelWithALogicalParent(@TempDir Path tmp) throws IOException {
        Path input = tmp.resolve("sd");
        SdFixtures.logical(SUB, "BaseRequest")
                .element("shared", "string")
                .wireRequest("base")
                .writeTo(input);
        SdFixtures.logical(SUB, "DerivedRequest")
                .baseDefinition(SdFixtures.url(SUB, "BaseRequest"))
                .element("own", "string")
                .wireRequest("derived")
                .writeTo(input);

        assertThatThrownBy(() -> new LogicalModelEmitter(
                                wireSpec(input, tmp.resolve("gen")).build())
                        .run())
                .isInstanceOf(GenerationException.class)
                .hasMessageContaining("a record cannot extend")
                .hasMessageContaining("Inline the base type's elements");
    }

    /** The canonical constructor — a record has exactly one. */
    private static Constructor<?> single(Class<?> type) {
        Constructor<?>[] constructors = type.getDeclaredConstructors();
        assertThat(constructors).as("%s has one constructor", type.getName()).hasSize(1);
        return constructors[0];
    }

    private static int countOccurrences(String haystack, String needle) {
        int count = 0;
        for (int i = haystack.indexOf(needle); i >= 0; i = haystack.indexOf(needle, i + needle.length())) {
            count++;
        }
        return count;
    }

    @Test
    void documentsTheRecordAndItsComponentsInSchemaOrder(@TempDir Path tmp) throws IOException {
        Path out = generate(
                tmp,
                SdFixtures.logical(SUB, "DocProbeRequest")
                        .wireRequest("doc_probe")
                        .title("Document probe")
                        .description("Query by `isikukood`.")
                        .documented("zulu", "string", "The zulu field.", null)
                        .documented("alpha", "string", "The alpha field.", null)
                        .documented("mike", "integer", "The mike field.", null)
                        .documented("items", "BackboneElement", "The item wrapper.", null)
                        .element("items.item", "string", "*", null, "One item.", null));
        String java = source(out, "DocProbeRequest");

        assertThat(java).contains(" * <p>Document probe").contains(" * <p>Query by {@code isikukood}.");
        // @param order is the component order is the schema's element order. Asserted by position:
        // a reordered tag list would read as documentation of a sequence we do not send.
        int zulu = java.indexOf("@param zulu");
        int alpha = java.indexOf("@param alpha");
        int mike = java.indexOf("@param mike");
        int items = java.indexOf("@param items");
        assertThat(zulu).as("zulu documented in %s", java).isGreaterThanOrEqualTo(0);
        assertThat(zulu).isLessThan(alpha);
        assertThat(alpha).isLessThan(mike);
        assertThat(mike).isLessThan(items);
        // The nested record documents its own components, and the wrapper element's own prose
        // lands on it rather than on the root.
        String nested = java.substring(java.indexOf("public record DocProbeRequest("));
        assertThat(nested).contains("     * The item wrapper.").contains("     * @param item One item.");
    }

    @Test
    void generatesJavadocThatCompilesEvenFromHostileProse(@TempDir Path tmp) throws Exception {
        // Everything an IG author can legitimately write that javadoc reads as something else.
        // Asserting on the text cannot prove this; the compiler can.
        String hostile = "One <WorkoutStatistics> where a & b, and the C idiom /*x*/, "
                + "bound to `Patient.identifier`, holding `{\"a\": 1}`, filed by @author "
                + "and queried at 10 > 9.";
        Path out = generate(
                tmp,
                SdFixtures.logical(SUB, "HostileRequest")
                        .wireRequest("hostile")
                        .title(hostile)
                        .description("Second paragraph.\n\n" + hostile)
                        .documented("isikukood", "string", hostile, "Also: " + hostile)
                        .documented("items", "BackboneElement", hostile, null)
                        .element("items.item", "string", "*", null, hostile, null));

        // -Werror, because doclint reports most of its findings as warnings.
        GeneratedSources.compile(out, tmp.resolve("classes"), "-Xdoclint:all,-missing", "-Werror");

        assertThat(source(out, "HostileRequest")).contains("&lt;WorkoutStatistics&gt;");
    }

    @Test
    void carriesADoublyNestedSubtreeOntoTheWire(@TempDir Path tmp) throws Exception {
        // response.arved.arve.* — the shape an X-Road response actually has, and the shape the
        // one-level walk dropped in silence. Asserted on the document, because a record that is
        // missing a branch still compiles and still serialises.
        Path out = generate(
                tmp,
                SdFixtures.logical(SUB, "DeepResponse")
                        .wireResponse("deep_response")
                        .element("response", "BackboneElement")
                        .element("response.arved", "BackboneElement")
                        .list("response.arved.arve", "BackboneElement")
                        .element("response.arved.arve.arveHkId", "string")
                        .element("response.vead", "string"));
        assertThat(source(out, "DeepResponse")).contains("public record Arve(");

        ClassLoader loader = GeneratedSources.compile(out, tmp.resolve("classes"));
        String base = "org.helex.forge.modelgen.wire.probe.DeepResponse";
        Class<?> arve = loader.loadClass(base + "$Response$Arved$Arve");
        Class<?> arved = loader.loadClass(base + "$Response$Arved");
        Class<?> response = loader.loadClass(base + "$Response");
        Class<?> message = loader.loadClass(base);
        Object tree = single(message)
                .newInstance(single(response)
                        .newInstance(
                                single(arved)
                                        .newInstance(List.of(
                                                single(arve).newInstance("H1"),
                                                single(arve).newInstance("H2"))),
                                "none"));

        String xml = new XmlMapper().writeValueAsString(tree);

        assertThat(xml).contains("H1").contains("H2").contains("none");
        assertThat(countOccurrences(xml, "<arveHkId>"))
                .as("both rows in %s", xml)
                .isEqualTo(2);
        int arvedAt = xml.indexOf("<arved>");
        int arveAt = xml.indexOf("<arve>");
        int hkAt = xml.indexOf("<arveHkId>");
        assertThat(arvedAt).as("arved present in %s", xml).isGreaterThanOrEqualTo(0);
        assertThat(arvedAt).isLessThan(arveAt);
        assertThat(arveAt).isLessThan(hkAt);
        assertThat(new XmlMapper().readValue(xml, message)).isEqualTo(tree);
    }

    @Test
    void stampsARootElementOnAMessageOnly(@TempDir Path tmp) throws IOException {
        Path out = generate(
                tmp,
                SdFixtures.logical(SUB, "MessageProbeResponse")
                        .wireResponse("message_probe")
                        .element("kood", "string"));

        assertThat(source(out, "MessageProbeResponse"))
                .contains("@JacksonXmlRootElement(localName = \"message_probe\"")
                .contains("import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;");
    }

    @Test
    void leavesARootElementOffATypeAMessageIsBuiltFrom(@TempDir Path tmp) throws IOException {
        // No wire-name, so it is not a message. @JacksonXmlRootElement is read only at the document
        // root, so on such a type it states an element name it will never be serialised under.
        // 18 of the 56 hand-written X-Road records carry one; the other 38 are types like this.
        Path out = generate(
                tmp, SdFixtures.logical(SUB, "RtaDetail").wireType("response").element("kood", "string"));
        String java = source(out, "RtaDetail");

        assertThat(java)
                // The annotation, not the word: the header javadoc says why there is none.
                .doesNotContain("@JacksonXmlRootElement(")
                .doesNotContain("import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;")
                .contains("@JsonPropertyOrder({\"kood\"})")
                .contains("public record RtaDetail(");
    }
}
