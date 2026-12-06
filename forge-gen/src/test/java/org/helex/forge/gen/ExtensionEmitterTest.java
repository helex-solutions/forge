package org.helex.forge.gen;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import picocli.CommandLine;

/**
 * End-to-end tests for the {@code --emit-extensions} path. Synthetic Extension
 * StructureDefinitions are packed into a zip and fed through {@link ForgeGenerator}; output Java
 * source and the optional manifest are asserted on disk.
 */
class ExtensionEmitterTest {

    @Test
    void emitsSimpleExtension(@TempDir Path tmp) throws Exception {
        Path bundle = writeZip(
                tmp.resolve("bundle.zip"), "ext.json", simpleExtensionSd("my-ehak", "Coding", "Estonian EHAK code"));
        Path output = tmp.resolve("out");
        Path manifest = tmp.resolve("manifest.tsv");

        int exit = new CommandLine(new ForgeGenerator())
                .execute(
                        "--input",
                        bundle.toString(),
                        "--output",
                        output.toString(),
                        "--emit-extensions",
                        "--extension-package",
                        "org.helex.forge.extension.fixtures",
                        "--extension-manifest",
                        manifest.toString());
        assertThat(exit).isZero();

        Path emitted = output.resolve("org/helex/forge/extension/fixtures/MyEhakExtension.java");
        assertThat(Files.exists(emitted))
                .as("file %s should be emitted", emitted)
                .isTrue();

        String source = Files.readString(emitted);
        assertThat(source).contains("class MyEhakExtension");
        assertThat(source).contains("extends ExtensionModel");
        assertThat(source).contains("@TypeForged");
        assertThat(source).contains("@Generated(\"forge-gen\")");
        assertThat(source).contains("private Coding value;");
        assertThat(source).contains("https://example.org/StructureDefinition/my-ehak");

        assertThat(Files.readString(manifest))
                .contains("MyEhakExtension\thttps://example.org/StructureDefinition/my-ehak");
    }

    @Test
    void emitsComplexExtensionWithInnerClasses(@TempDir Path tmp) throws Exception {
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "ext.json", complexExtensionSd());
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute(
                        "--input",
                        bundle.toString(),
                        "--output",
                        output.toString(),
                        "--emit-extensions",
                        "--extension-package",
                        "org.helex.forge.extension.fixtures");
        assertThat(exit).isZero();

        Path emitted = output.resolve("org/helex/forge/extension/fixtures/SampleComplexExtension.java");
        String source = Files.readString(emitted);
        assertThat(source).contains("class SampleComplexExtension");
        assertThat(source).contains("public static class FirstPart");
        assertThat(source).contains("public static class SecondPart");
        assertThat(source).contains("private FirstPart firstPart;");
        assertThat(source).contains("private SecondPart secondPart;");
        // Each inner carries its own typed value.
        assertThat(source).contains("private String value;");
        assertThat(source).contains("private Integer value;");
    }

    @Test
    void skipsNonExtensionStructureDefinitions(@TempDir Path tmp) throws Exception {
        // A resource SD in the bundle alongside an Extension — only the Extension should emit.
        String resourceSd = "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"url\": \"http://example.org/StructureDefinition/Noise\",\n"
                + "  \"name\": \"Noise\", \"kind\": \"resource\", \"abstract\": false, \"type\": \"Noise\",\n"
                + "  \"snapshot\": { \"element\": [ { \"path\": \"Noise\", \"min\": 0, \"max\": \"*\" } ]}\n"
                + "}\n";
        String bundleJson = "{\n"
                + "  \"resourceType\": \"Bundle\",\n"
                + "  \"entry\": [\n"
                + "    { \"resource\": " + simpleExtensionSd("useful", "string", "Useful extension") + " },\n"
                + "    { \"resource\": " + resourceSd + " }\n"
                + "  ]\n"
                + "}\n";
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "bundle.json", bundleJson);
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute(
                        "--input",
                        bundle.toString(),
                        "--output",
                        output.toString(),
                        "--emit-extensions",
                        "--extension-package",
                        "org.helex.forge.extension.fixtures");
        assertThat(exit).isZero();

        assertThat(Files.exists(output.resolve("org/helex/forge/extension/fixtures/UsefulExtension.java")))
                .isTrue();
        assertThat(Files.exists(output.resolve("org/helex/forge/resource/Noise.java")))
                .as("resource SDs must not be emitted in extension mode")
                .isFalse();
    }

    @Test
    void doesNotOverwriteHandWrittenExtensionFile(@TempDir Path tmp) throws Exception {
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "ext.json", simpleExtensionSd("demo", "string", "Demo"));
        Path output = tmp.resolve("out");
        Path target = output.resolve("org/helex/forge/extension/fixtures/DemoExtension.java");
        Files.createDirectories(target.getParent());
        String handWritten = "// hand-written\n"
                + "package org.helex.forge.extension.fixtures;\n"
                + "public class DemoExtension {}\n";
        Files.writeString(target, handWritten);

        int exit = new CommandLine(new ForgeGenerator())
                .execute(
                        "--input",
                        bundle.toString(),
                        "--output",
                        output.toString(),
                        "--emit-extensions",
                        "--extension-package",
                        "org.helex.forge.extension.fixtures");
        assertThat(exit).isZero();
        assertThat(Files.readString(target))
                .as("files without @Generated(\"forge-gen\") must be preserved")
                .isEqualTo(handWritten);
    }

    @Test
    void dryRunDoesNotWriteFiles(@TempDir Path tmp) throws Exception {
        Path bundle = writeZip(tmp.resolve("bundle.zip"), "ext.json", simpleExtensionSd("demo", "string", "Demo"));
        Path output = tmp.resolve("out");

        int exit = new CommandLine(new ForgeGenerator())
                .execute("--input", bundle.toString(), "--output", output.toString(), "--emit-extensions", "--dry-run");
        assertThat(exit).isZero();
        assertThat(Files.exists(output)).isFalse();
    }

    @Test
    void camelCaseHandlesHyphensAndKeywords() {
        assertThat(ExtensionEmitter.camelCase("my-slice-name")).isEqualTo("mySliceName");
        assertThat(ExtensionEmitter.camelCase("class")).isEqualTo("class_");
        assertThat(ExtensionEmitter.camelCase("11179-ObjectClass")).isEqualTo("x11179ObjectClass");
        assertThat(ExtensionEmitter.camelCase("url")).isEqualTo("urlSub");
    }

    @Test
    void pascalCaseHandlesLeadingDigits() {
        assertThat(ExtensionEmitter.pascalCase("ee-ads-adr-id")).isEqualTo("EeAdsAdrId");
        assertThat(ExtensionEmitter.pascalCase("11179-name")).isEqualTo("X11179Name");
    }

    // -----------------------------------------------------------------------------------------

    private static Path writeZip(Path zipFile, String entryName, String content) throws Exception {
        Files.createDirectories(zipFile.getParent());
        try (var out = new ByteArrayOutputStream();
                var zip = new ZipOutputStream(out)) {
            zip.putNextEntry(new ZipEntry(entryName));
            zip.write(content.getBytes(StandardCharsets.UTF_8));
            zip.closeEntry();
            zip.finish();
            Files.write(zipFile, out.toByteArray());
        }
        return zipFile;
    }

    private static String simpleExtensionSd(String id, String valueTypeCode, String description) {
        return "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"id\": \"" + id + "\",\n"
                + "  \"url\": \"https://example.org/StructureDefinition/" + id + "\",\n"
                + "  \"name\": \"" + id + "\",\n"
                + "  \"title\": \"" + description + "\",\n"
                + "  \"description\": \"" + description + "\",\n"
                + "  \"kind\": \"complex-type\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"Extension\",\n"
                + "  \"differential\": { \"element\": [\n"
                + "    { \"path\": \"Extension\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"Extension.url\", \"fixedUri\": \"https://example.org/StructureDefinition/"
                + id + "\" },\n"
                + "    { \"path\": \"Extension.value[x]\", \"min\": 1, \"max\": \"1\",\n"
                + "      \"type\": [ { \"code\": \"" + valueTypeCode + "\" } ] }\n"
                + "  ]}\n"
                + "}\n";
    }

    private static String complexExtensionSd() {
        return "{\n"
                + "  \"resourceType\": \"StructureDefinition\",\n"
                + "  \"id\": \"sample-complex\",\n"
                + "  \"url\": \"https://example.org/StructureDefinition/sample-complex\",\n"
                + "  \"name\": \"sample-complex\",\n"
                + "  \"description\": \"A two-part extension.\",\n"
                + "  \"kind\": \"complex-type\",\n"
                + "  \"abstract\": false,\n"
                + "  \"type\": \"Extension\",\n"
                + "  \"differential\": { \"element\": [\n"
                + "    { \"path\": \"Extension\", \"min\": 0, \"max\": \"*\" },\n"
                + "    { \"path\": \"Extension.extension\", \"sliceName\": \"first-part\", \"min\": 0, \"max\": \"1\","
                + "      \"short\": \"first\" },\n"
                + "    { \"path\": \"Extension.extension.value[x]\",\n"
                + "      \"type\": [ { \"code\": \"string\" } ] },\n"
                + "    { \"path\": \"Extension.extension\", \"sliceName\": \"second-part\", \"min\": 0, \"max\": \"1\","
                + "      \"short\": \"second\" },\n"
                + "    { \"path\": \"Extension.extension.value[x]\",\n"
                + "      \"type\": [ { \"code\": \"integer\" } ] }\n"
                + "  ]}\n"
                + "}\n";
    }
}
