package org.helex.forge.modelgen;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.squareup.javapoet.ClassName;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * What the element walk is rooted at, and what happens when it is rooted wrongly.
 *
 * <p>All three cases here are defects found by generating the KIRST wire layer from an FSH-authored
 * IG, and all three were silent. The emitter assumed element paths are rooted at the model's
 * {@code name}, which is true of the wearable IG; SUSHI roots a logical model's paths at its
 * kebab-case {@code id} and sets {@code type} to the full canonical URL, so neither field is the
 * root. Every path then read as "not under Msg", every model emitted as a correctly named, empty
 * record, and both runs reported "Written: 45" and "Written: 9" over 54 types carrying no fields at
 * all.
 *
 * <p>That is why {@link #failsWhenEveryPathIsExplainedAway} exists. The emitter already had an
 * invariant for dropped paths — every path must be emitted or explained — and it passed, because
 * "not under Msg" is an explanation. An accounting that demands a reason per path cannot notice
 * that every reason was the same one.
 */
class EmitterRootingTest {

    private static final String SUB = "probe";

    private static LogicalModelSpec.Builder wire(Path input, Path output) {
        return SdFixtures.spec(input, output)
                .generatorName("forge-probe-gen")
                .basePackage("org.helex.forge.modelgen.rooting")
                .style(ModelStyle.WIRE_RECORD)
                .wireOptions(WireOptions.constant(ClassName.get("org.helex.forge.modelgen", "ProbeNs"), "NS"));
    }

    private static Path run(Path tmp, LogicalModelSpec.Builder spec, SdFixtures sd) throws IOException {
        Path input = tmp.resolve("sd");
        sd.writeTo(input);
        Path out = tmp.resolve("gen");
        new LogicalModelEmitter(spec.inputDir(input).outputDir(out).build()).run();
        return out;
    }

    private static String source(Path out, String pkg, String name) throws IOException {
        return Files.readString(out.resolve("org/helex/forge/modelgen/" + pkg + "/" + SUB + "/" + name + ".java"));
    }

    /** The FSH shape: name Msg, paths rooted at the id. */
    @Test
    void walksPathsRootedAtTheModelsId(@TempDir Path tmp) throws IOException {
        SdFixtures sd = SdFixtures.logical(SUB, "Msg")
                .rootedAt("probe-msg")
                .wireRequest("msg")
                .element("zulu", "string")
                .element("alpha", "integer");

        String src = source(run(tmp, wire(tmp.resolve("x"), tmp.resolve("y")), sd), "rooting", "Msg");

        assertThat(src).contains("String zulu").contains("Integer alpha");
        assertThat(src).doesNotContain("public record Msg() {}");
    }

    /** A mis-rooted walk: paths that are all accounted for and all dropped. */
    @Test
    void failsWhenEveryPathIsExplainedAway(@TempDir Path tmp) {
        SdFixtures sd = SdFixtures.logical(SUB, "Msg")
                .wireRequest("msg")
                .rawElement("Elsewhere.zulu", "string")
                .rawElement("Elsewhere.alpha", "string");

        assertThatThrownBy(() -> run(tmp, wire(tmp.resolve("x"), tmp.resolve("y")), sd))
                .isInstanceOf(GenerationException.class)
                .hasMessageContaining("none became a field")
                .hasMessageContaining("Elsewhere.zulu");
    }

    /**
     * A wire record extends nothing, so {@code id} is an ordinary element. KIRST declares three of
     * them — {@code tvlTaType.id} and the supplement operation's {@code request.id}, all required —
     * and they were dropped as "inherited from the base type".
     */
    @Test
    void wireRecordKeepsAnIdElement(@TempDir Path tmp) throws IOException {
        SdFixtures sd = SdFixtures.logical(SUB, "WithId")
                .rootedAt("probe-with-id")
                .wireRequest("with_id")
                .element("id", "string")
                .element("zulu", "string");

        String src = source(run(tmp, wire(tmp.resolve("x"), tmp.resolve("y")), sd), "rooting", "WithId");

        assertThat(src).contains("String id");
        assertThat(src).contains("@JsonPropertyOrder({\"id\", \"zulu\"})");
    }

    /** The POJO carrier does inherit them, so it must still not shadow {@code Element.id}. */
    @Test
    void lombokPojoStillSkipsInheritedFields(@TempDir Path tmp) throws IOException {
        SdFixtures sd =
                SdFixtures.logical(SUB, "PojoWithId").element("id", "string").element("zulu", "string");

        LogicalModelSpec.Builder spec = SdFixtures.spec(tmp.resolve("x"), tmp.resolve("y"))
                .generatorName("forge-probe-gen")
                .basePackage("org.helex.forge.modelgen.pojorooting")
                .style(ModelStyle.LOMBOK_POJO);

        String src = source(run(tmp, spec, sd), "pojorooting", "PojoWithId");

        assertThat(src).contains("zulu");
        assertThat(src).doesNotContain(" id;");
    }
}
