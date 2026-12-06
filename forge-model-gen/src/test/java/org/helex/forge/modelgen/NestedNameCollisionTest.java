package org.helex.forge.modelgen;

import static org.assertj.core.api.Assertions.assertThat;

import com.squareup.javapoet.ClassName;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * A repeated list nested inside a repeated list, which is where a member type wants the simple name
 * of one of its own enclosing types.
 *
 * <p>JLS 8.1 forbids that, and the shape is not exotic: Retseptikeskus reaches it in
 * {@code statistikaAsutuseJargi.item.statistikaArstiJargi.item}, where the inner {@code item} wants
 * an {@code Item} record whose grandparent is already {@code Item}. javac's report for it names a
 * type two levels up ("record Item is already defined in record StatistikaAsutuseJargi") and reads
 * like a duplicate sibling, so the test compiles what it generates rather than asserting on the
 * text: the defect was never in the text's shape, only in whether javac would take it.
 */
class NestedNameCollisionTest {

    private static final String SUB = "probe";

    /** outer.item.inner.item — the inner `item` is a grandchild of an `item`. */
    private static SdFixtures listInsideList() {
        return SdFixtures.logical(SUB, "ListInListRequest")
                .element("outer", "BackboneElement")
                .list("outer.item", "BackboneElement")
                .element("outer.item.kood", "string")
                .element("outer.item.inner", "BackboneElement")
                .list("outer.item.inner.item", "BackboneElement")
                .element("outer.item.inner.item.silt", "string");
    }

    private static Path generate(Path tmp, SdFixtures sd) throws IOException {
        Path input = tmp.resolve("sd");
        sd.writeTo(input);
        Path out = tmp.resolve("gen");
        new LogicalModelEmitter(SdFixtures.spec(input, out)
                        .generatorName("forge-probe-gen")
                        .basePackage("org.helex.forge.modelgen.wire")
                        .style(ModelStyle.WIRE_RECORD)
                        .wireOptions(WireOptions.constant(ClassName.get("org.helex.forge.modelgen", "ProbeNs"), "NS"))
                        .build())
                .run();
        return out;
    }

    @Test
    void aListInsideAListCompiles(@TempDir Path tmp) throws IOException {
        Path out = generate(tmp, listInsideList().wireRequest("list_in_list"));

        // The whole point: javac accepts it. Before the fix this threw on the duplicate name.
        GeneratedSources.compile(out, tmp.resolve("classes"));
    }

    @Test
    void theInnerRecordIsRenamedAfterItsParentAndTheOuterOneIsNot(@TempDir Path tmp) throws IOException {
        Path out = generate(tmp, listInsideList().wireRequest("list_in_list"));
        String source =
                Files.readString(out.resolve("org/helex/forge/modelgen/wire/" + SUB + "/ListInListRequest.java"));

        // The outer nesting keeps the plain capitalised segment, as every other model's does:
        // renaming happens only where a name would collide, so no existing model's names move.
        assertThat(source).contains("public record Item(");
        // The inner one, whose grandparent is already `Item`, carries its parent's name instead.
        assertThat(source).contains("public record InnerItem(");
        // Exactly one `Item` record is declared -- the outer one. If the fix had renamed both, or
        // neither, this count would not be 1.
        assertThat(source.split("public record Item\\(", -1)).hasSize(2);
    }

    /**
     * An element named after a JDK type the file uses: rets's {@code ravimvormidResponse} has an
     * inline {@code <list>} of repeated {@code <item>} strings, which becomes a nested {@code List}
     * record and, imported {@code java.util.List} or not, takes that simple name for the file.
     */
    @Test
    void aNestedRecordNamedListLeavesJavaUtilListUsable(@TempDir Path tmp) throws IOException {
        Path out = generate(
                tmp,
                SdFixtures.logical(SUB, "ListNamedResponse")
                        .wireResponse("list_named_response")
                        .element("keha", "BackboneElement")
                        .element("keha.list", "BackboneElement")
                        .list("keha.list.item", "string"));
        String source =
                Files.readString(out.resolve("org/helex/forge/modelgen/wire/" + SUB + "/ListNamedResponse.java"));

        assertThat(source).contains("public record List(");
        // The JDK type is spelled out rather than imported, so it cannot resolve to the record.
        assertThat(source).contains("java.util.List<String> item").doesNotContain("import java.util.List;");

        GeneratedSources.compile(out, tmp.resolve("classes"));
    }
}
