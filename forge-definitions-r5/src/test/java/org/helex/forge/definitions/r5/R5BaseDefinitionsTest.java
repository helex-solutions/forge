package org.helex.forge.definitions.r5;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

/**
 * Guards the published subset the way a consumer reads it: from the classpath, through
 * {@code index.txt}. A HAPI validator given a StructureDefinition whose datatypes are missing
 * fails on the instance, not at load, so completeness has to be proven here.
 */
class R5BaseDefinitionsTest {

    private static final String DIR = "org/helex/forge/definitions/r5/";
    private static final String CORE = "http://hl7.org/fhir/StructureDefinition/";
    private static final ObjectMapper JSON = new ObjectMapper();

    private static List<String> index;
    private static final Map<String, JsonNode> byUrl = new HashMap<>();

    @BeforeAll
    static void load() throws IOException {
        index = read(DIR + "index.txt").lines().filter(l -> !l.isBlank()).toList();
        for (String name : index) {
            JsonNode res = JSON.readTree(read(DIR + name));
            byUrl.put(res.path("url").asString(), res);
        }
    }

    @Test
    void indexListsOnlyResourcesThatLoad() {
        assertThat(index).isNotEmpty().doesNotHaveDuplicates();
        // Case-insensitive filesystems (macOS, Windows) fold StructureDefinition-DataType.json and
        // StructureDefinition-datatype.json into one file — the build machine would decide the content.
        assertThat(index.stream().map(n -> n.toLowerCase(java.util.Locale.ROOT)).toList())
                .as("file names unique ignoring case")
                .doesNotHaveDuplicates();
        assertThat(byUrl).hasSameSizeAs(index);
    }

    @Test
    void everyRootShipsWithASnapshot() throws IOException {
        List<String> roots = Files.readAllLines(Path.of(System.getProperty("forge.definitions.roots"))).stream()
                .map(l -> l.replaceAll("#.*", "").strip())
                .filter(l -> !l.isEmpty())
                .toList();
        assertThat(roots).isNotEmpty();
        for (String root : roots) {
            JsonNode sd = byUrl.get(root.startsWith("http") ? root : CORE + root);
            assertThat(sd).as(root).isNotNull();
            assertThat(sd.path("snapshot").path("element").size())
                    .as(root + " snapshot")
                    .isPositive();
        }
    }

    @Test
    void closureIsComplete() {
        TreeSet<String> unresolved = new TreeSet<>();
        for (JsonNode res : byUrl.values()) {
            if (!"StructureDefinition".equals(res.path("resourceType").asString())) continue;
            String base = res.path("baseDefinition").asString("");
            if (!base.isEmpty() && !byUrl.containsKey(base)) unresolved.add(base);
            // HL7 extensions ship differential-only (HAPI snapshots them lazily); walk what is there.
            JsonNode elements = res.path("snapshot").path("element");
            if (elements.isEmpty()) elements = res.path("differential").path("element");
            for (JsonNode el : elements) {
                for (JsonNode type : el.path("type")) {
                    String code = type.path("code").asString();
                    if (code.startsWith("http://hl7.org/fhirpath/")) continue;
                    String url = code.startsWith("http") ? code : CORE + code;
                    if (!byUrl.containsKey(url)) unresolved.add(url);
                }
            }
        }
        assertThat(unresolved).as("types referenced but not shipped").isEmpty();
    }

    @Test
    void everyHl7ExtensionForgeModelsIsShipped() throws IOException {
        java.util.regex.Pattern typeForged = java.util.regex.Pattern.compile(
                "@TypeForged\\(url = \"(http://hl7\\.org/fhir/StructureDefinition/[^\"]+)\"");
        TreeSet<String> modelled = new TreeSet<>();
        try (var files = Files.list(Path.of(System.getProperty("forge.hl7.extensions")))) {
            for (Path f : files.filter(p -> p.toString().endsWith(".java")).toList()) {
                var m = typeForged.matcher(Files.readString(f));
                while (m.find()) modelled.add(m.group(1));
            }
        }
        assertThat(modelled).as("forge-hl7-extensions HL7 extension classes").hasSizeGreaterThan(500);
        TreeSet<String> missing = new TreeSet<>(modelled);
        missing.removeAll(byUrl.keySet());
        assertThat(missing)
                .as("HL7 extensions Forge models but forge-definitions-r5 does not ship")
                .isEmpty();
        for (String url : modelled) {
            JsonNode sd = byUrl.get(url);
            assertThat(sd.path("type").asString()).as(url).isEqualTo("Extension");
            assertThat(sd.has("snapshot")).as(url + " ships differential-only").isFalse();
            assertThat(sd.path("differential").path("element").size())
                    .as(url + " differential")
                    .isPositive();
        }
    }

    @Test
    void everyCrossVersionExtensionIsShippedDifferentialOnly() throws IOException {
        TreeSet<String> authored = new TreeSet<>();
        try (var files = Files.list(Path.of(System.getProperty("forge.cross.version")))) {
            for (Path f : files.filter(p -> p.toString().endsWith(".json")).toList()) {
                authored.add(JSON.readTree(Files.readString(f)).path("url").asString());
            }
        }
        assertThat(authored).as("forge-definitions-r5/cross-version").isNotEmpty();
        for (String url : authored) {
            assertThat(url).matches("http://hl7\\.org/fhir/\\d+\\.\\d+/StructureDefinition/extension-[A-Za-z.]+");
            JsonNode sd = byUrl.get(url);
            assertThat(sd).as(url + " shipped").isNotNull();
            assertThat(sd.path("type").asString()).as(url).isEqualTo("Extension");
            assertThat(sd.path("fhirVersion").asString()).as(url).isEqualTo("5.0.0");
            assertThat(sd.has("snapshot")).as(url + " ships differential-only").isFalse();
        }
    }

    /**
     * Terminology outside the required-binding closure, listed in {@code extra-terminology.txt} because an emr
     * module emits codes from it (lab blood bank: BiologicallyDerivedProduct.productCategory / productStatus,
     * both EXAMPLE bindings in R5). Each listed resource ships, and a listed ValueSet's included CodeSystems ship
     * with their concepts, or HAPI reports "Unknown Code System" for valid codes.
     */
    @Test
    void everyExtraTerminologyCanonicalIsShipped() throws IOException {
        List<String> extra = Files.readAllLines(Path.of(System.getProperty("forge.extra.terminology"))).stream()
                .map(l -> l.replaceAll("#.*", "").strip())
                .filter(l -> !l.isEmpty())
                .toList();
        assertThat(extra)
                .contains(
                        "http://hl7.org/fhir/ValueSet/product-category",
                        "http://hl7.org/fhir/ValueSet/biologicallyderived-product-status");
        for (String url : extra) {
            JsonNode res = byUrl.get(url);
            assertThat(res).as(url + " shipped").isNotNull();
            assertThat(res.path("resourceType").asString()).as(url).isIn("ValueSet", "CodeSystem");
            for (JsonNode include : res.path("compose").path("include")) {
                String system = include.path("system").asString("");
                if (system.isEmpty()) continue;
                JsonNode cs = byUrl.get(system);
                assertThat(cs).as(url + " includes " + system + ", shipped").isNotNull();
                assertThat(cs.path("concept").size()).as(system + " concepts").isPositive();
            }
        }
    }

    /**
     * R6 {@code Account.covers} (0..* Reference(Encounter | EpisodeOfCare)) on an R5 Account — a consuming
     * accounting module projects a treatment account's encounters with it. HAPI resolves a {@code /6.0/} URL only
     * from a loaded definition; without one it reports "invalid Version '6.0'".
     */
    @Test
    void accountCoversCrossVersionExtension() {
        String url = "http://hl7.org/fhir/6.0/StructureDefinition/extension-Account.covers";
        JsonNode sd = byUrl.get(url);
        assertThat(sd).as(url).isNotNull();
        assertThat(sd.path("baseDefinition").asString()).isEqualTo(CORE + "Extension");
        assertThat(sd.path("derivation").asString()).isEqualTo("constraint");
        assertThat(sd.path("context")).hasSize(1);
        assertThat(sd.path("context").get(0).path("type").asString()).isEqualTo("element");
        assertThat(sd.path("context").get(0).path("expression").asString()).isEqualTo("Account");

        Map<String, JsonNode> elements = new HashMap<>();
        sd.path("differential")
                .path("element")
                .forEach(el -> elements.put(el.path("id").asString(), el));
        assertThat(elements.get("Extension").path("min").asInt()).isZero();
        assertThat(elements.get("Extension").path("max").asString()).isEqualTo("*");
        assertThat(elements.get("Extension.url").path("fixedUri").asString()).isEqualTo(url);
        JsonNode value = elements.get("Extension.value[x]");
        assertThat(value.path("type")).hasSize(1);
        assertThat(value.path("type").get(0).path("code").asString()).isEqualTo("Reference");
        assertThat(value.path("type").get(0).path("targetProfile"))
                .extracting(JsonNode::asText)
                .containsExactly(CORE + "Encounter", CORE + "EpisodeOfCare");
        // The context and the reference targets must themselves be shipped for HAPI to check them.
        assertThat(byUrl).containsKeys(CORE + "Account", CORE + "Encounter", CORE + "EpisodeOfCare");
    }

    @Test
    void narrativeIsStripped() {
        assertThat(byUrl.values()).noneMatch(res -> res.has("text"));
    }

    private static String read(String path) throws IOException {
        try (InputStream in = R5BaseDefinitionsTest.class.getClassLoader().getResourceAsStream(path)) {
            assertThat(in).as(path).isNotNull();
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
