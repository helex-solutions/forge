package org.helex.forge.definitions.r6;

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
 * Guards the published R6 subset ({@code hl7.fhir.r6.core#6.0.0-snapshot1}) the way a consumer
 * reads it: from the classpath, through {@code index.txt}, as {@code R5BaseDefinitionsTest} does
 * for R5. A HAPI validator given a StructureDefinition whose datatypes are missing
 * fails on the instance, not at load, so completeness has to be proven here.
 */
class R6BaseDefinitionsTest {

    private static final String DIR = "org/helex/forge/definitions/r6/";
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

    /**
     * Terminology outside the required-binding closure, listed in {@code extra-terminology.txt} because an emr
     * module emits codes from it (lab blood bank: BiologicallyDerivedProduct.productCategory / productStatus,
     * both EXAMPLE bindings in R5 and R6). Each listed resource ships, and a listed ValueSet's included CodeSystems ship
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

    @Test
    void everyStructureDefinitionIsOfR6() {
        assertThat(byUrl.values())
                .filteredOn(res ->
                        "StructureDefinition".equals(res.path("resourceType").asString()))
                .isNotEmpty()
                .allSatisfy(sd -> assertThat(sd.path("fhirVersion").asString())
                        .as(sd.path("url").asString())
                        .isEqualTo("6.0.0-snapshot1"));
    }

    /**
     * R6's own {@code Account.covers}: forge-definitions-r5 ships it as the cross-version extension
     * {@code http://hl7.org/fhir/6.0/StructureDefinition/extension-Account.covers}; here it is an element
     * of the base definition.
     */
    @Test
    void accountCoversIsAnElementOfR6sAccount() {
        JsonNode account = byUrl.get(CORE + "Account");
        assertThat(account).isNotNull();
        assertThat(account.path("snapshot").path("element"))
                .extracting(el -> el.path("path").asString())
                .contains("Account.covers");
        assertThat(byUrl).doesNotContainKey("http://hl7.org/fhir/6.0/StructureDefinition/extension-Account.covers");
    }

    @Test
    void narrativeIsStripped() {
        assertThat(byUrl.values()).noneMatch(res -> res.has("text"));
    }

    private static String read(String path) throws IOException {
        try (InputStream in = R6BaseDefinitionsTest.class.getClassLoader().getResourceAsStream(path)) {
            assertThat(in).as(path).isNotNull();
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
