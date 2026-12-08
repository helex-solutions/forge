package org.helex.forge.jackson;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Meta;
import org.helex.forge.resource.Patient;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * FHIR fixes element order and HAPI emits exactly that, so Forge has to as well — otherwise a Forge
 * resource does not diff against a HAPI one and reads as arbitrary next to the spec.
 */
class ForgeElementOrderTest {

    @Test
    @DisplayName("the order is resourceType, then Resource, then DomainResource, then the resource's own")
    void followsTheSpecLayering() {
        List<String> order = ForgeElementOrder.of(Patient.class);

        assertThat(order.subList(0, 5)).containsExactly("resourceType", "id", "meta", "implicitRules", "language");
        assertThat(order.subList(5, 9)).containsExactly("text", "contained", "extension", "modifierExtension");
        // https://build.fhir.org/patient.html, in its own order.
        assertThat(order.subList(9, 15))
                .containsExactly("identifier", "active", "name", "telecom", "gender", "birthDate");
    }

    @Test
    @DisplayName("the @JsonAnyGetter carrier for primitive extensions is not an element")
    void excludesTheAnyGetterCarrier() {
        // Any.notSoPrimitives backs the `_birthDate`-style members, which are written under their
        // own names — the carrier itself has no place on the wire, or in the order.
        assertThat(ForgeElementOrder.of(Patient.class)).doesNotContain("notSoPrimitives");
    }

    @Test
    @DisplayName("serialization emits the elements in that order, not alphabetically or subclass-first")
    void serializesInOrder() {
        Patient.R5 patient = new Patient.R5()
                .setIdentifier(List.of(new Identifier().setSystem("https://helex.org/sid/pid/ee/ni")))
                .setName(List.of(new HumanName().setFamily("Tamm")))
                .setGender("female");
        patient.setId("100");
        patient.setMeta(new Meta().setVersionId("1"));

        String json = ForgeMapper.toJson(patient);

        // The elements every resource shares used to land at the bottom, after the resource's own.
        assertThat(json.indexOf("\"id\"")).isLessThan(json.indexOf("\"identifier\""));
        assertThat(json.indexOf("\"meta\"")).isLessThan(json.indexOf("\"identifier\""));
        assertThat(json.indexOf("\"identifier\"")).isLessThan(json.indexOf("\"name\""));
        assertThat(json.indexOf("\"name\"")).isLessThan(json.indexOf("\"gender\""));
    }

    @Test
    @DisplayName("a bean Forge does not model keeps Jackson's own order rather than being shuffled")
    void leavesUnknownBeansAlone() throws Exception {
        // ForgeMapper keeps a class's own declaration order (Jackson 3 sorts alphabetically unless told
        // not to), so a blind sort by ForgeElementOrder would show here.
        String json = ForgeMapper.instance().writeValueAsString(new Unmodelled());

        assertThat(json).isEqualTo("{\"beta\":2,\"alpha\":1}");
    }

    /**
     * Declares beta before alpha, so a blind sort would be visible.
     *
     * <p>The fields are what fix that order. Jackson collects fields before getters, and the JVM
     * returns fields in declaration order; it returns methods in no particular order, so with getters
     * alone the expected JSON depended on the run (it failed CI once).
     */
    public static final class Unmodelled {
        private final int beta = 2;
        private final int alpha = 1;

        public int getBeta() {
            return beta;
        }

        public int getAlpha() {
            return alpha;
        }
    }
}
