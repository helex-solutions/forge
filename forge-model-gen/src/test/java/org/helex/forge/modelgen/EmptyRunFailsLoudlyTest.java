package org.helex.forge.modelgen;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * The failure mode of a code generator is silence. Each case here would otherwise emit nothing,
 * print nothing a build reads, exit 0 and leave the stale committed output compiling — so each one
 * has to throw.
 */
class EmptyRunFailsLoudlyTest {

    private static LogicalModelEmitter emitter(Path input, Path output) {
        return new LogicalModelEmitter(SdFixtures.spec(input, output).build());
    }

    @Test
    void anInputDirectoryThatIsNotThere(@TempDir Path tmp) {
        Path missing = tmp.resolve("not-here");
        assertThatThrownBy(() -> emitter(missing, tmp.resolve("out")).run())
                .isInstanceOf(GenerationException.class)
                .hasMessageContaining("not a directory")
                .hasMessageContaining("not-here");
    }

    @Test
    void anInputDirectoryWithNoStructureDefinitionFiles(@TempDir Path tmp) throws IOException {
        Path input = tmp.resolve("sd");
        Files.createDirectories(input);
        Files.writeString(input.resolve("ValueSet-something.json"), "{}");
        Files.writeString(input.resolve("notes.txt"), "nothing to see");

        assertThatThrownBy(() -> emitter(input, tmp.resolve("out")).run())
                .isInstanceOf(GenerationException.class)
                .hasMessageContaining("no StructureDefinition-*.json files");
    }

    @Test
    void structureDefinitionsThatAreNotLogical(@TempDir Path tmp) throws IOException {
        Path input = tmp.resolve("sd");
        SdFixtures.logical("probe", "Resourceish")
                .kind("resource")
                .element("a", "string")
                .writeTo(input);
        SdFixtures.logical("probe", "Complexish")
                .kind("complex-type")
                .element("a", "string")
                .writeTo(input);

        assertThatThrownBy(() -> emitter(input, tmp.resolve("out")).run())
                .isInstanceOf(GenerationException.class)
                .hasMessageContaining("no logical StructureDefinition matched")
                .hasMessageContaining("2 SD file(s) read, 2 not logical");
    }

    @Test
    void aLogicalStructureDefinitionWhoseUrlDoesNotMatchThePattern(@TempDir Path tmp) throws IOException {
        Path input = tmp.resolve("sd");
        Files.createDirectories(input);
        Files.writeString(input.resolve("StructureDefinition-foreign-Thing.json"), """
                {"resourceType":"StructureDefinition","name":"Thing","kind":"logical",
                 "url":"https://example.org/fhir/StructureDefinition/Thing",
                 "differential":{"element":[{"path":"Thing"},
                   {"path":"Thing.a","min":0,"max":"1","type":[{"code":"string"}]}]}}
                """);

        assertThatThrownBy(() -> emitter(input, tmp.resolve("out")).run())
                .isInstanceOf(GenerationException.class)
                .hasMessageContaining("no logical StructureDefinition matched")
                .hasMessageContaining("1 with a non-matching url");
    }

    @Test
    void aNonMatchingUrlAlongsideMatchingOnesIsReportedNotSwallowed(@TempDir Path tmp) throws IOException {
        Path input = tmp.resolve("sd");
        SdFixtures.logical("probe", "Good").element("a", "string").writeTo(input);
        Files.writeString(input.resolve("StructureDefinition-typo-Bad.json"), """
                {"resourceType":"StructureDefinition","name":"Bad","kind":"logical",
                 "url":"https://helex.test/fhir/StructureDefinitions/probe/Bad",
                 "differential":{"element":[{"path":"Bad"}]}}
                """);

        GenerationReport report = emitter(input, tmp.resolve("out")).run();

        assertThat(report.emitted()).containsExactly("probe/Good");
        assertThat(report.urlMismatch())
                .as("the typo'd canonical is named, not counted")
                .containsExactly("https://helex.test/fhir/StructureDefinitions/probe/Bad");
    }
}
