package org.helex.forge.datatype;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import org.helex.forge.validation.ValidationError;
import org.junit.jupiter.api.Test;

/**
 * {@code validate()} cases for hand-written datatypes whose rules are more than a required
 * field — cross-slot choices and the spec's trd-* style invariants.
 */
class DatatypeValidateTest {

    @Test
    void triggerDefinitionTypeIsRequired() {
        assertThat(new TriggerDefinition().validate(null))
                .extracting(ValidationError::code)
                .containsExactly("trd-required");
    }

    @Test
    void triggerDefinitionAllowsAtMostOneTimingSlot() {
        TriggerDefinition two = new TriggerDefinition("periodic")
                .setTimingDate(LocalDate.of(2026, 1, 1))
                .setTimingDateTime(OffsetDateTime.of(2026, 1, 1, 8, 0, 0, 0, ZoneOffset.UTC));
        assertThat(two.validate(null)).extracting(ValidationError::code).containsExactly("timing-choice");

        TriggerDefinition one = new TriggerDefinition("periodic").setTimingTiming(new Timing());
        assertThat(one.validate(null)).isEmpty();
    }

    @Test
    void triggerDefinitionTimingAndDataAreExclusive() {
        TriggerDefinition t = new TriggerDefinition("data-changed")
                .setTimingDate(LocalDate.of(2026, 1, 1))
                .addData(new DataRequirement().setType("Observation"));
        assertThat(t.validate(null)).extracting(ValidationError::code).containsExactly("trd-1");
    }

    @Test
    void triggerDefinitionConditionNeedsData() {
        TriggerDefinition t = TriggerDefinition.namedEvent("admission")
                .setCondition(new Expression().setLanguage("text/fhirpath").setExpression("true"));
        assertThat(t.validate(null)).extracting(ValidationError::code).containsExactly("trd-2");
    }

    @Test
    void triggerDefinitionTypeDictatesWhatMustBePresent() {
        assertThat(new TriggerDefinition("named-event").validate(null))
                .extracting(ValidationError::code)
                .containsExactly("trd-3");
        assertThat(new TriggerDefinition("periodic").validate(null))
                .extracting(ValidationError::code)
                .containsExactly("trd-3");
        assertThat(new TriggerDefinition("data-added").validate(null))
                .extracting(ValidationError::code)
                .containsExactly("trd-3");
        assertThat(TriggerDefinition.namedEvent("Admission").validate(null)).isEmpty();
        assertThat(new TriggerDefinition("data-added")
                        .addData(new DataRequirement().setType("Encounter"))
                        .validate(null))
                .isEmpty();
    }
}
