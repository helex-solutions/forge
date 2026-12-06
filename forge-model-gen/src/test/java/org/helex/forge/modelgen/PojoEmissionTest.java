package org.helex.forge.modelgen;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** The POJO carrier: field types, repeating elements, nested groups, parents, preservation. */
class PojoEmissionTest {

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
    void mapsPrimitivesRepeatsAndGroups(@TempDir Path tmp) throws IOException {
        Path out = emit(
                tmp,
                SdFixtures.logical("probe", "Sample")
                        .element("label", "string")
                        .element("count", "integer")
                        .element("amount", "decimal")
                        .element("when", "dateTime")
                        .list("tags", "string")
                        .list("points", "BackboneElement")
                        .element("points.x", "decimal")
                        .element("points.y", "decimal"));

        String java = source(out, "Sample");
        assertThat(java)
                .contains("private String label;")
                .contains("private Integer count;")
                .contains("private BigDecimal amount;")
                .contains("private OffsetDateTime when;")
                .contains("private List<String> tags;")
                .contains("private List<Points> points;")
                .contains("public static class Points extends BackboneElement")
                .contains("@Generated(\"forge-test-gen\")")
                // Raw JavaPoet: a single-member annotation whose member is not named `value`
                // comes out across three lines, and spotless collapses it in the consuming module.
                .contains("url = \"" + SdFixtures.url("probe", "Sample") + "\"")
                .contains("public class Sample extends Element");

        // Field order is the SD's element order, not alphabetical.
        assertThat(java.indexOf("private String label;")).isLessThan(java.indexOf("private Integer count;"));
        assertThat(java.indexOf("private Integer count;")).isLessThan(java.indexOf("private BigDecimal amount;"));
    }

    @Test
    void skipsElementsInheritedFromTheBaseType(@TempDir Path tmp) throws IOException {
        Path out = emit(
                tmp,
                SdFixtures.logical("probe", "Sample")
                        .element("id", "string")
                        .element("extension", "string")
                        .element("modifierExtension", "string")
                        .element("kept", "string"));

        String java = source(out, "Sample");
        assertThat(java).contains("private String kept;");
        assertThat(java).doesNotContain("private String id;").doesNotContain("private String extension;");
    }

    @Test
    void resolvesAParentThatIsAnotherModelInTheRunAndCollapsesAnythingElse(@TempDir Path tmp) throws IOException {
        Path out = emit(
                tmp,
                SdFixtures.logical("probe", "Parent").element("shared", "string"),
                SdFixtures.logical("probe", "Child")
                        .baseDefinition(SdFixtures.url("probe", "Parent"))
                        .element("own", "string"),
                SdFixtures.logical("probe", "Foreign")
                        .baseDefinition("http://hl7.org/fhir/StructureDefinition/Element")
                        .element("own", "string"));

        assertThat(source(out, "Child")).contains("public class Child extends Parent");
        assertThat(source(out, "Foreign")).contains("public class Foreign extends Element");
    }

    @Test
    void referencesAnotherModelByCanonicalAndByBareName(@TempDir Path tmp) throws IOException {
        Path out = emit(
                tmp,
                SdFixtures.logical("probe", "Quantity").element("value", "decimal"),
                SdFixtures.logical("probe", "Holder")
                        .element("byUrl", SdFixtures.url("probe", "Quantity"))
                        .element("byName", "Quantity"));

        assertThat(source(out, "Holder")).contains("private Quantity byUrl;").contains("private Quantity byName;");
    }

    @Test
    void leavesAHandWrittenFileAlone(@TempDir Path tmp) throws IOException {
        Path input = tmp.resolve("sd");
        SdFixtures.logical("probe", "Sample")
                .element("generatedField", "string")
                .writeTo(input);
        Path out = tmp.resolve("out");
        Path target = out.resolve("org/helex/forge/modelgen/probe/probe/Sample.java");
        Files.createDirectories(target.getParent());
        String handWritten = "package org.helex.forge.modelgen.probe.probe;\n\npublic class Sample {}\n";
        Files.writeString(target, handWritten);

        GenerationReport report =
                new LogicalModelEmitter(SdFixtures.spec(input, out).build()).run();

        assertThat(report.preserved()).containsExactly("probe/Sample");
        assertThat(report.emitted()).isEmpty();
        assertThat(Files.readString(target)).isEqualTo(handWritten);
    }

    @Test
    void doesNotMistakeAQuotedMarkerForTheRealOne(@TempDir Path tmp) throws IOException {
        // A file that documents why it has no marker has to quote the marker to do it. Under a
        // substring test the emitter reads that sentence as its own marker, claims the file, and
        // deletes the explanation — which is exactly what eleven hand-maintained forge-wearable
        // models did to the check this replaced.
        Path input = tmp.resolve("sd");
        SdFixtures.logical("probe", "Sample")
                .element("generatedField", "string")
                .writeTo(input);
        Path out = tmp.resolve("out");
        Path target = out.resolve("org/helex/forge/modelgen/probe/probe/Sample.java");
        Files.createDirectories(target.getParent());
        String handWritten = """
                package org.helex.forge.modelgen.probe.probe;

                /**
                 * Hand-maintained: deliberately carries no {@code @Generated("forge-test-gen")}
                 * marker, so the generator preserves this file.
                 */
                public class Sample {}
                """;
        Files.writeString(target, handWritten);

        GenerationReport report =
                new LogicalModelEmitter(SdFixtures.spec(input, out).build()).run();

        assertThat(report.preserved()).containsExactly("probe/Sample");
        assertThat(Files.readString(target)).isEqualTo(handWritten);
    }

    @Test
    void claimsAFileWhoseMarkerIsIndented(@TempDir Path tmp) throws IOException {
        // The marker is matched per stripped line, so indentation must not protect a file.
        Path input = tmp.resolve("sd");
        SdFixtures.logical("probe", "Sample")
                .element("generatedField", "string")
                .writeTo(input);
        Path out = tmp.resolve("out");
        Path target = out.resolve("org/helex/forge/modelgen/probe/probe/Sample.java");
        Files.createDirectories(target.getParent());
        Files.writeString(
                target,
                "package org.helex.forge.modelgen.probe.probe;\n\n"
                        + "    @Generated(\"forge-test-gen\")\n"
                        + "public class Sample {}\n");

        GenerationReport report =
                new LogicalModelEmitter(SdFixtures.spec(input, out).build()).run();

        assertThat(report.emitted()).containsExactly("probe/Sample");
        assertThat(Files.readString(target)).contains("private String generatedField;");
    }

    @Test
    void overwritesItsOwnEarlierOutput(@TempDir Path tmp) throws IOException {
        Path input = tmp.resolve("sd");
        Path out = tmp.resolve("out");
        SdFixtures.logical("probe", "Sample")
                .element("first", "string")
                .element("second", "string")
                .writeTo(input);
        new LogicalModelEmitter(SdFixtures.spec(input, out).build()).run();
        assertThat(source(out, "Sample")).contains("private String second;");

        // The field is removed from the model: the regenerated output must change.
        SdFixtures.logical("probe", "Sample").element("first", "string").writeTo(input);
        GenerationReport second =
                new LogicalModelEmitter(SdFixtures.spec(input, out).build()).run();

        assertThat(second.emitted()).containsExactly("probe/Sample");
        assertThat(source(out, "Sample")).contains("private String first;").doesNotContain("private String second;");
    }
}
