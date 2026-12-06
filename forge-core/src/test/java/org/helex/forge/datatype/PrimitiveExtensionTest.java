package org.helex.forge.datatype;

import static org.assertj.core.api.Assertions.assertThat;

import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.resource.Patient;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;

/**
 * Proves that FHIR primitive extensions ({@code _birthDate}, {@code _gender}, …) round-trip
 * through Forge via {@code Any.notSoPrimitives}. Keeps Java scalars as the storage type
 * while still preserving the full FHIR extensibility semantics.
 */
class PrimitiveExtensionTest {

    @Test
    void patientBirthDateCarriesPrimitiveExtension() throws Exception {
        Extension extension = new Extension("http://example.org/birthDate-qualifier").setValueCode("estimated");

        Patient.R5 patient = new Patient.R5().setGender("male").setBirthDate(FhirDate.parse("1980-01-15"));
        patient.addPrimitiveExtension("birthDate", extension);

        String json = ForgeMapper.toJson(patient);

        JsonNode tree = ForgeMapper.instance().readTree(json);
        assertThat(tree.has("birthDate")).isTrue();
        assertThat(tree.get("birthDate").asString()).isEqualTo("1980-01-15");
        assertThat(tree.has("_birthDate"))
                .as("primitive extension should serialise as _birthDate")
                .isTrue();
        assertThat(tree.get("_birthDate").get("extension").get(0).get("url").asString())
                .isEqualTo("http://example.org/birthDate-qualifier");
    }

    @Test
    void primitiveElementAccessorsWork() {
        Patient.R5 p = new Patient.R5().setGender("male");

        Extension ext = new Extension("http://example.org/x").setValueString("hello");
        p.addPrimitiveExtension("gender", ext);

        Element carrier = p.getPrimitiveElement("gender");
        assertThat(carrier).isNotNull();
        assertThat(carrier.getExtension()).hasSize(1);
        assertThat(carrier.getExtension().get(0).getValueString()).isEqualTo("hello");
    }
}
