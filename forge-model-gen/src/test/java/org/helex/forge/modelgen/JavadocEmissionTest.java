package org.helex.forge.modelgen;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * The prose an IG author writes, carried into the generated POJO.
 *
 * <p>A generated model that documents nothing makes the IG the only place the meaning of a field is
 * written down, and a reader of the Java has to go and find it. {@code forge-wearable} shows what
 * happens next: eleven models had their documentation hand-written into the generated file, which
 * cost them their {@code @Generated} marker and with it any claim to follow the IG (forge#110).
 *
 * <p>The last test here is the one that protects the extraction's central promise — an SD with no
 * prose produces no comment, so a model generated from a prose-free SD is byte-for-byte what it was
 * before javadoc existed. {@code WearableOutputByteIdentityTest} is the same claim at the scale of
 * 105 files.
 */
class JavadocEmissionTest {

    private static Path emit(Path tmp, SdFixtures... sds) throws IOException {
        Path input = tmp.resolve("sd");
        for (SdFixtures sd : sds) {
            sd.writeTo(input);
        }
        Path out = tmp.resolve("out");
        new LogicalModelEmitter(SdFixtures.spec(input, out).build()).run();
        return out;
    }

    private static String source(Path out, String name) throws IOException {
        return Files.readString(out.resolve("org/helex/forge/modelgen/probe/probe/" + name + ".java"));
    }

    @Test
    void documentsTheClassFromTheSdsTitleAndDescription(@TempDir Path tmp) throws IOException {
        Path out = emit(
                tmp,
                SdFixtures.logical("probe", "Sample")
                        .title("Workout statistics")
                        .description("One `HKWorkoutStatistics` per <quantity> type.")
                        .element("label", "string"));

        assertThat(source(out, "Sample"))
                .contains(" * Workout statistics")
                .contains(" * <p>One {@code HKWorkoutStatistics} per &lt;quantity&gt; type.");
    }

    @Test
    void documentsAFieldFromItsShortAndDefinition(@TempDir Path tmp) throws IOException {
        Path out = emit(
                tmp,
                SdFixtures.logical("probe", "Sample")
                        .documented("label", "string", "The label.", "The label the device reported.")
                        .element("plain", "string"));
        String java = source(out, "Sample");

        assertThat(java).contains("     * The label.").contains("     * <p>The label the device reported.");
        // The field with nothing said about it keeps nothing said about it.
        int plain = java.indexOf("private String plain;");
        assertThat(java.substring(java.indexOf("private String label;"), plain)).doesNotContain("/**");
    }

    @Test
    void keepsOneParagraphWhenTheDefinitionRepeatsTheShort(@TempDir Path tmp) throws IOException {
        // The commonest shape in a hand-written IG, and the reason prose is deduplicated rather
        // than concatenated: otherwise every field would carry the same sentence twice.
        Path out = emit(
                tmp, SdFixtures.logical("probe", "Sample").documented("label", "string", "The label.", "The label."));

        assertThat(source(out, "Sample")).contains(" * The label.").doesNotContain("<p>The label.");
    }

    @Test
    void documentsANestedGroupOnBothTheTypeAndTheField(@TempDir Path tmp) throws IOException {
        Path out = emit(
                tmp,
                SdFixtures.logical("probe", "Sample")
                        .documented("points", "BackboneElement", "A sampled point.", null)
                        .documented("points.x", "decimal", "X coordinate.", null));
        String java = source(out, "Sample");

        // Once on the nested type, which is what a reader opens, and once on the field, which is
        // what they see at the use site.
        assertThat(java.split("A sampled point\\.")).hasSize(3);
        assertThat(java).contains("         * X coordinate.");
    }

    @Test
    void emitsNoCommentAtAllWhenTheSdCarriesNoProse(@TempDir Path tmp) throws IOException {
        Path out = emit(
                tmp,
                SdFixtures.logical("probe", "Sample")
                        .element("label", "string")
                        .element("points", "BackboneElement")
                        .element("points.x", "decimal"));

        assertThat(source(out, "Sample")).doesNotContain("/**").doesNotContain("*/");
    }
}
