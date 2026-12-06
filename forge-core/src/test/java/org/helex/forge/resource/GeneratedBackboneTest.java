package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.jackson.ForgeMapper;
import org.junit.jupiter.api.Test;

/**
 * The backbone elements of generated resources, asserted by name.
 *
 * <p>Until forge-gen nested them, a backbone element degraded to a field typed
 * {@code BackboneElement}: {@code Observation.component} was a {@code List<BackboneElement>}, so
 * every {@code code} and {@code value[x]} a payload carried was read into a class that has no
 * field to hold it and written back empty. A consumer that needed those fields had to parse the
 * same payload twice — once typed, then again as raw JSON to recover what the typed model had
 * dropped. These tests are by name on purpose: a count of changed files moves even when the shape
 * that matters is still missing.
 *
 * <p>{@code Patient.contact} and {@code Organization.contact} are NOT here. Those two resources
 * are hand-written in forge-core and defer {@code contact} by hand, so the generator never touches
 * them; what the generator does with a backbone element of a resource is asserted on a Patient
 * StructureDefinition in {@code ForgeGeneratorTest} instead.
 */
class GeneratedBackboneTest {

    @Test
    void observationComponentIsANestedTypeThatHoldsItsOwnFields() {
        Observation.R5.Component component = new Observation.R5.Component()
                .setCode(new CodeableConcept().setText("Systolic"))
                .setValueQuantity(
                        new Quantity().setValue(new java.math.BigDecimal("107")).setUnit("mmHg"));

        assertThat(component).isInstanceOf(BackboneElement.class);
        assertThat(component.getCode().getText()).isEqualTo("Systolic");
        assertThat(component.getValueQuantity().getUnit()).isEqualTo("mmHg");
    }

    @Test
    void encounterParticipantIsANestedTypeThatHoldsItsOwnFields() {
        Encounter.R5.Participant participant = new Encounter.R5.Participant()
                .setActor(new org.helex.forge.datatype.Reference().setReference("Practitioner/1"));

        assertThat(participant).isInstanceOf(BackboneElement.class);
        assertThat(participant.getActor().getReference()).isEqualTo("Practitioner/1");
    }

    @Test
    void anObservationComponentSurvivesAJsonRoundTrip() {
        // The shape an Estonian MPI answer arrives in: the occupation / education / marital-status
        // answers are Observation.component entries, and before nesting both the code and the
        // value were lost on read.
        String json = """
                {
                  "resourceType": "Observation",
                  "status": "final",
                  "component": [
                    {
                      "code": { "coding": [ { "system": "http://loinc.org", "code": "11341-5" } ] },
                      "valueCodeableConcept": { "coding": [ { "code": "2221", "display": "Arst" } ] }
                    }
                  ]
                }
                """;

        Observation.R5 read = ForgeMapper.fromJson(json, Observation.R5.class);

        assertThat(read.getComponent()).hasSize(1);
        Observation.R5.Component component = read.getComponent().get(0);
        assertThat(component.getCode().getCoding())
                .extracting(Coding::getSystem, Coding::getCode)
                .containsExactly(org.assertj.core.groups.Tuple.tuple("http://loinc.org", "11341-5"));
        assertThat(component.getValueCodeableConcept().getCoding())
                .extracting(Coding::getCode, Coding::getDisplay)
                .containsExactly(org.assertj.core.groups.Tuple.tuple("2221", "Arst"));

        // Element serialises with NON_EMPTY, so a nested class whose fields are all unset would
        // vanish on write. These are set, and must come back.
        String written = ForgeMapper.toJson(read);
        assertThat(written).contains("11341-5").contains("2221").contains("Arst");
        assertThat(ForgeMapper.toJson(ForgeMapper.fromJson(written, Observation.class)))
                .as("write→read→write is stable")
                .isEqualTo(written);
    }

    @Test
    void aNestedClassWithNoFieldsSetIsStillOmittedOnWrite() {
        // The NON_EMPTY contract, stated: an unset backbone is absent from the JSON, so adding
        // nested types does not start writing empty objects into payloads that had none.
        Observation.R5 empty =
                new Observation.R5().setStatus("final").setComponent(List.of(new Observation.R5.Component()));

        assertThat(ForgeMapper.toJson(new Observation.R5().setStatus("final")))
                .as("an unset component is not written at all")
                .doesNotContain("component");
        assertThat(ForgeMapper.toJson(empty))
                .as("a component that is present but carries nothing writes as an empty object")
                .contains("\"component\":[{}]");
    }
}
