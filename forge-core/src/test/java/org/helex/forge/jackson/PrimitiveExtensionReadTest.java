package org.helex.forge.jackson;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.helex.forge.Fixtures;
import org.helex.forge.datatype.Element;
import org.helex.forge.datatype.Extension;
import org.helex.forge.datatype.FhirDate;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.resource.Bundle;
import org.helex.forge.resource.Patient;
import org.junit.jupiter.api.Test;

/**
 * Primitive extensions — {@code "_birthDate": {"extension": […]}} beside {@code "birthDate"} — are
 * read into the side-map of the object that owns the field, and so survive a round trip. Before,
 * they were written but skipped on read.
 */
class PrimitiveExtensionReadTest {

    private static final String BIRTH_TIME = "http://hl7.org/fhir/StructureDefinition/patient-birthTime";

    @Test
    void readsTheCompanionOfAPrimitive() {
        String json = "{\"gender\":\"male\",\"birthDate\":\"1973-02-10\",\"_birthDate\":{\"extension\":[{\"url\":\""
                + BIRTH_TIME
                + "\",\"valueDateTime\":\"1973-02-10T14:35:00Z\"}]}}";

        Patient.R5 patient = ForgeMapper.fromJson(json, Patient.R5.class);

        assertThat(patient.getBirthDate()).isEqualTo(FhirDate.parse("1973-02-10"));
        Element companion = patient.getPrimitiveElement("birthDate");
        assertThat(companion).isNotNull();
        assertThat(companion.getExtension()).singleElement().satisfies(extension -> {
            assertThat(extension.getUrl()).isEqualTo(BIRTH_TIME);
            assertThat(extension.getValueDateTime()).isNotNull();
        });
        assertThat(patient.getPrimitiveElement("gender")).isNull();
        assertThat(Fixtures.tree(ForgeMapper.toJson(patient))).isEqualTo(Fixtures.tree(json));
    }

    @Test
    void readsACompanionWithoutAValue() {
        // FHIR allows the extension alone — "we do not know the birth date, and here is why".
        String json = "{\"_birthDate\":{\"extension\":[{\"url\":"
                + "\"http://hl7.org/fhir/StructureDefinition/data-absent-reason\",\"valueCode\":\"unknown\"}]}}";

        Patient.R5 patient = ForgeMapper.fromJson(json, Patient.R5.class);

        assertThat(patient.getBirthDate()).isNull();
        assertThat(patient.getPrimitiveElement("birthDate").getExtension())
                .extracting(Extension::getValueCode)
                .containsExactly("unknown");
        assertThat(ForgeMapper.toJson(patient)).isEqualTo(json);
    }

    @Test
    void readsTheIdOfAPrimitive() {
        String json = "{\"gender\":\"male\",\"_gender\":{\"id\":\"g1\"}}";

        Patient.R5 patient = ForgeMapper.fromJson(json, Patient.R5.class);

        assertThat(patient.getPrimitiveElement("gender").getId()).isEqualTo("g1");
        assertThat(ForgeMapper.toJson(patient)).isEqualTo(json);
    }

    @Test
    void readsTheCompanionsOfARepeatingPrimitive() {
        // One entry per value, null where a value has nothing attached.
        String json = "{\"family\":\"Bambus\",\"given\":[\"Indrek\",\"Jaan\"],"
                + "\"_given\":[null,{\"extension\":[{\"url\":\"http://example.org/called\",\"valueBoolean\":true}]}]}";

        HumanName name = ForgeMapper.fromJson(json, HumanName.class);

        assertThat(name.getGiven()).containsExactly("Indrek", "Jaan");
        List<Element> companions = name.getPrimitiveElements("given");
        assertThat(companions).hasSize(2);
        assertThat(companions.get(0)).isNull();
        assertThat(companions.get(1).getExtension())
                .singleElement()
                .satisfies(extension -> assertThat(extension.getValueBoolean()).isTrue());
        assertThat(name.getPrimitiveElement("given")).isNull();
        assertThat(ForgeMapper.toJson(name)).isEqualTo(json);
    }

    @Test
    void companionsSetInCodeAreWrittenAndCanBeForgotten() {
        HumanName name = new HumanName().addGiven("Indrek").addGiven("Jaan");
        Element second = new HumanName().setId("g2");
        name.setPrimitiveElements("given", java.util.Arrays.asList(null, second));

        assertThat(ForgeMapper.toJson(name))
                .isEqualTo("{\"given\":[\"Indrek\",\"Jaan\"],\"_given\":[null,{\"id\":\"g2\"}]}");

        name.setPrimitiveElements("given", null);
        assertThat(name.getPrimitiveElements("given")).isNull();
        assertThat(ForgeMapper.toJson(name)).isEqualTo("{\"given\":[\"Indrek\",\"Jaan\"]}");
    }

    @Test
    void readsCompanionsAtEveryDepthOfTheWireForm() {
        String json = "{\"resourceType\":\"Bundle\",\"type\":\"searchset\",\"_type\":{\"id\":\"t\"},\"entry\":[{"
                + "\"resource\":{\"resourceType\":\"Patient\",\"contained\":[{\"resourceType\":\"Organization\","
                + "\"name\":\"Anija Vallavalitsus\",\"_name\":{\"id\":\"n\"}}],"
                + "\"name\":[{\"given\":[\"Indrek\"],\"_given\":[{\"id\":\"g\"}]}],"
                + "\"birthDate\":\"1973\",\"_birthDate\":{\"id\":\"b\"}}}]}";

        Bundle.R5 bundle = (Bundle.R5) ForgeMapper.readResource(json);

        Patient.R5 patient = (Patient.R5) bundle.getEntry().get(0).getResource();
        assertThat(bundle.getPrimitiveElement("type").getId()).isEqualTo("t");
        assertThat(patient.getPrimitiveElement("birthDate").getId()).isEqualTo("b");
        assertThat(patient.getName().get(0).getPrimitiveElements("given").get(0).getId())
                .isEqualTo("g");
        assertThat(patient.getContained().get(0).getPrimitiveElement("name").getId())
                .isEqualTo("n");
        assertThat(Fixtures.tree(ForgeMapper.writeResource(bundle))).isEqualTo(Fixtures.tree(json));
    }

    @Test
    void leavesOtherUnknownPropertiesAlone() {
        // Not a companion: an unknown element, an underscore alone, a companion that is no object.
        Patient.R5 patient = ForgeMapper.fromJson(
                "{\"gender\":\"male\",\"shoeSize\":43,\"_\":{\"id\":\"x\"},\"_gender\":null,\"_active\":\"yes\"}",
                Patient.R5.class);

        assertThat(patient.getGender()).isEqualTo("male");
        assertThat(patient.getPrimitiveElement("gender")).isNull();
        assertThat(patient.getPrimitiveElement("active")).isNull();
        assertThat(ForgeMapper.toJson(patient)).isEqualTo("{\"gender\":\"male\"}");
    }

    @Test
    void aMapperWithoutForgeModuleSkipsCompanionsAsBefore() throws Exception {
        String json = "{\"gender\":\"male\",\"_gender\":{\"id\":\"g1\"},\"name\":[{\"given\":[\"Indrek\"],"
                + "\"_given\":[{\"id\":\"g\"}]}]}";
        tools.jackson.databind.json.JsonMapper jackson2 =
                tools.jackson.databind.json.JsonMapper.builderWithJackson2Defaults()
                        .disable(tools.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                        .build();
        tools.jackson.databind.json.JsonMapper jackson3 = tools.jackson.databind.json.JsonMapper.builder()
                .disable(tools.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .build();

        Patient.R5 read2 = jackson2.readValue(json, Patient.R5.class);
        Patient.R5 read3 = jackson3.readValue(json, Patient.R5.class);

        assertThat(read2.getPrimitiveElement("gender")).isNull();
        assertThat(read2.getName().get(0).getPrimitiveElements("given")).isNull();
        assertThat(read3.getPrimitiveElement("gender")).isNull();
        assertThat(read3.getName().get(0).getPrimitiveElements("given")).isNull();
        // What ForgeMapper read, another mapper still writes: the @JsonAnyGetter is on the class.
        Patient.R5 forge = ForgeMapper.fromJson(json, Patient.R5.class);
        assertThat(jackson3.readTree(jackson3.writeValueAsString(forge))
                        .get("_gender")
                        .get("id")
                        .asString())
                .isEqualTo("g1");
    }
}
