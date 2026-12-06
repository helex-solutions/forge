package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.groups.Tuple.tuple;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import org.helex.forge.Fixtures;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.ForgeRegistry;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.ValidationError;
import org.helex.forge.validator.ForgeValidator;
import org.junit.jupiter.api.Test;

/**
 * Round-trip of the typed R5 {@link Group} against spec examples, the R5-only slots, and the
 * characteristic.value[x] choice.
 */
class GroupTest {

    private static final ForgeValidator VALIDATOR = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);

    @Test
    void herdExampleRoundTripsMembershipAndCharacteristics() {
        Group.R5 g = Fixtures.assertRoundTrip("group-example.json", Group.R5.class);

        assertThat(g.getIdentifier().get(0).getValue()).isEqualTo("12345");
        assertThat(g.getType()).isEqualTo("animal");
        assertThat(g.getMembership()).isEqualTo("enumerated");
        assertThat(g.getCode().getText()).isEqualTo("Horse");
        assertThat(g.getName()).isEqualTo("John's herd");
        assertThat(g.getQuantity()).isEqualTo(25);
        assertThat(g.getCharacteristic())
                .extracting(
                        c -> c.getCode().getText(),
                        c -> c.getValueCodeableConcept().getText(),
                        Group.R5.Characteristic::getExclude)
                .containsExactly(tuple("gender", "mixed", false), tuple("owner", "John Smith", false));
        assertThat(g.getMember()).isNull();
        assertThat(VALIDATOR.validate(g, "")).isEmpty();
    }

    @Test
    void memberExampleRoundTripsMembersWithPeriodsAndInactive() {
        Group.R5 g = Fixtures.assertRoundTrip("group-example-member.json", Group.R5.class);

        assertThat(g.getType()).isEqualTo("person");
        assertThat(g.getMember()).hasSize(4);
        assertThat(g.getMember())
                .extracting(m -> m.getEntity().getReference())
                .containsExactly("Patient/pat1", "Patient/pat2", "Patient/pat3", "Patient/pat4");
        Group.R5.Member second = g.getMember().get(1);
        assertThat(second.getPeriod().getStart()).isEqualTo(OffsetDateTime.parse("2015-04-02T00:00:00Z"));
        assertThat(second.getInactive()).isTrue();
        assertThat(g.getMember().get(0).getInactive()).isNull();
        assertThat(VALIDATOR.validate(g, "")).isEmpty();
    }

    @Test
    void patientListAndBreedingHerdExamplesRoundTripReferenceValueAndExtension() {
        Group.R5 list = Fixtures.assertRoundTrip("group-example-patientlist.json", Group.R5.class);
        Group.R5.Characteristic attributed = list.getCharacteristic().get(0);
        assertThat(attributed.getCode().getCoding().get(0).getCode()).isEqualTo("attributed-to");
        assertThat(attributed.getValueReference().getReference()).isEqualTo("Practitioner/123");
        assertThat(attributed.getExclude()).isFalse();
        assertThat(VALIDATOR.validate(list, "")).isEmpty();

        Group.R5 herd = Fixtures.assertRoundTrip("group-example-herd1.json", Group.R5.class);
        assertThat(herd.getExtension().get(0).getValueReference().getDisplay()).isEqualTo("Peter Chalmers");
        assertThat(herd.getActive()).isTrue();
        assertThat(herd.getCode().getCoding()).extracting(Coding::getCode).containsExactly("388393002", "POR");
        assertThat(herd.getName()).isEqualTo("Breeding herd");
        assertThat(herd.getQuantity()).isEqualTo(2500);
        assertThat(herd.getCharacteristic().get(0).getValueCodeableConcept().getText())
                .isEqualTo("female");
        assertThat(VALIDATOR.validate(herd, "")).isEmpty();
    }

    @Test
    void r5OnlySlotsAndEveryValueSlotRoundTrip() {
        Group.R5 g = new Group.R5()
                .addIdentifier(new Identifier("http://example.org/groups", "adults-htn"))
                .setActive(true)
                .setType("person")
                .setMembership("definitional")
                .setCode(new CodeableConcept().setText("adults with hypertension"))
                .setName("Adults with hypertension")
                .setDescription("Adults **18+** with a hypertension diagnosis.")
                .setManagingEntity(new Reference("Organization", "panel"))
                .addCharacteristic(new Group.R5.Characteristic()
                        .setCode(new CodeableConcept().setText("age"))
                        .setValueRange(new Range()
                                .setLow(new Quantity()
                                        .setValue(new BigDecimal("18"))
                                        .setUnit("a")))
                        .setExclude(false)
                        .setPeriod(new Period().setStart(OffsetDateTime.parse("2026-01-01T00:00:00Z"))))
                .addCharacteristic(new Group.R5.Characteristic()
                        .setCode(new CodeableConcept().setText("pregnant"))
                        .setValueBoolean(true)
                        .setExclude(true))
                .addCharacteristic(new Group.R5.Characteristic()
                        .setCode(new CodeableConcept().setText("systolic"))
                        .setValueQuantity(
                                new Quantity().setValue(new BigDecimal("140")).setUnit("mm[Hg]"))
                        .setExclude(false))
                .addMember(new Group.R5.Member()
                        .setEntity(new Reference("Patient", "p1"))
                        .setInactive(false));

        String json = ForgeMapper.toJson(g);
        assertThat(json)
                .contains("\"membership\":\"definitional\"")
                .contains("\"description\"")
                .contains("\"valueRange\"")
                .contains("\"valueBoolean\":true")
                .contains("\"valueQuantity\"")
                .doesNotContain("\"actual\"");
        Group.R5 back = ForgeMapper.fromJson(json, Group.R5.class);
        assertThat(back.getMembership()).isEqualTo("definitional");
        assertThat(back.getManagingEntity().getReference()).isEqualTo("Organization/panel");
        assertThat(back.getCharacteristic().get(0).getValueRange().getLow().getValue())
                .isEqualByComparingTo("18");
        assertThat(back.getCharacteristic().get(0).getPeriod().getStart())
                .isEqualTo(OffsetDateTime.parse("2026-01-01T00:00:00Z"));
        assertThat(back.getCharacteristic().get(1).getValueBoolean()).isTrue();
        assertThat(back.getCharacteristic().get(1).getExclude()).isTrue();
        assertThat(back.getCharacteristic().get(2).getValueQuantity().getUnit()).isEqualTo("mm[Hg]");
        assertThat(back.getMember().get(0).getInactive()).isFalse();
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
        assertThat(VALIDATOR.validate(back, "")).isEmpty();
    }

    @Test
    void characteristicCarriesExactlyOneValue() {
        Group.R5.Characteristic none = new Group.R5.Characteristic()
                .setCode(new CodeableConcept().setText("x"))
                .setExclude(false);
        assertThat(none.validate(null)).extracting(ValidationError::code).containsExactly("value-choice");

        Group.R5 g = new Group.R5()
                .setType("person")
                .setMembership("definitional")
                .addCharacteristic(none)
                .addCharacteristic(new Group.R5.Characteristic()
                        .setCode(new CodeableConcept().setText("y"))
                        .setValueBoolean(true)
                        .setValueReference(new Reference("Practitioner", "p"))
                        .setExclude(false))
                .addCharacteristic(new Group.R5.Characteristic()
                        .setCode(new CodeableConcept().setText("z"))
                        .setValueCodeableConcept(new CodeableConcept().setText("v"))
                        .setExclude(false));
        List<ValidationError> errors = VALIDATOR.validate(g, "");
        assertThat(errors)
                .extracting(ValidationError::path, ValidationError::code)
                .containsExactly(
                        tuple("characteristic[0].value", "value-choice"),
                        tuple("characteristic[1].value", "value-choice"));
    }
}
