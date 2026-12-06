package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import org.helex.forge.Fixtures;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.registry.ForgeRegistry;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.ValidationError;
import org.helex.forge.validator.ForgeValidator;
import org.junit.jupiter.api.Test;

/** Round-trip of the typed R5 {@link EvidenceVariable} characteristic tree against spec examples. */
class EvidenceVariableTest {

    private static final ForgeValidator VALIDATOR = new ForgeValidator(new ForgeRegistry(), TerminologyClient.NOOP);

    @Test
    void eligibilityCriteriaExampleRoundTripsTheCharacteristicTree() {
        EvidenceVariable.R5 ev = Fixtures.assertRoundTrip(
                "evidencevariable-example-eligibility-criteria-diabetes-surgery.json", EvidenceVariable.R5.class);

        assertThat(ev.getName())
                .isEqualTo(
                        "StudyEligibilityCriteriaEligibilityCriteriaForBariatricSurgeryRandomizedTrialDiabetesSurgeryStudy");
        assertThat(ev.getStatus()).isEqualTo("active");
        assertThat(ev.getActual()).isTrue();
        assertThat(ev.getEffectivePeriod().getStart().getYear()).isEqualTo(2008);
        assertThat(ev.getEffectivePeriod().getEnd().getMonthValue()).isEqualTo(12);
        assertThat(ev.getCharacteristic()).hasSize(17);

        EvidenceVariable.R5.Characteristic age = ev.getCharacteristic().get(0);
        assertThat(age.getExclude()).isFalse();
        EvidenceVariable.R5.Characteristic.ByTypeAndValue byType = age.getDefinitionByTypeAndValue();
        assertThat(byType.getType().getCoding().get(0).getCode()).isEqualTo("397669002");
        assertThat(byType.getValueRange().getLow().getValue()).isEqualByComparingTo("30");
        assertThat(byType.getValueRange().getHigh().getValue()).isEqualByComparingTo("67");
        assertThat(age.getTimeFromEvent().get(0).getEventId()).isEqualTo("EligibilityVisit");
        assertThat(age.getTimeFromEvent().get(0).getQuantity().getValue()).isEqualByComparingTo("0");

        EvidenceVariable.R5.Characteristic diabetes = ev.getCharacteristic().get(1);
        EvidenceVariable.R5.Characteristic.ByCombination allOf = diabetes.getDefinitionByCombination();
        assertThat(allOf.getCode()).isEqualTo("all-of");
        assertThat(allOf.getCharacteristic()).hasSize(3);
        assertThat(allOf.getCharacteristic().get(1).getDefinitionCodeableConcept())
                .isNotNull();

        assertThat(ev.getCharacteristic().get(6).getLinkId()).isEqualTo("EligibilityVisit");
        EvidenceVariable.R5.Characteristic cardiovascular =
                ev.getCharacteristic().get(7);
        assertThat(cardiovascular.getExclude()).isTrue();
        assertThat(cardiovascular.getDefinitionByCombination().getCode()).isEqualTo("any-of");
        EvidenceVariable.R5.Characteristic.TimeFromEvent pastSixMonths =
                cardiovascular.getTimeFromEvent().get(0);
        assertThat(pastSixMonths.getRange().getLow().getValue()).isEqualByComparingTo("-6");
        assertThat(pastSixMonths.getRange().getLow().getCode()).isEqualTo("mo");
        assertThat(pastSixMonths.getNote().get(0).getText()).startsWith("occurrence within the range");

        EvidenceVariable.R5.Characteristic.ByTypeAndValue anemia =
                ev.getCharacteristic().get(14).getDefinitionByTypeAndValue();
        assertThat(anemia.getValueQuantity().getComparator()).isEqualTo("<=");
        assertThat(anemia.getValueQuantity().getValue()).isEqualByComparingTo("-1");
        assertThat(anemia.getOffset().getCoding().get(0).getCode()).isNotBlank();
        assertThat(VALIDATOR.validate(ev, "")).isEmpty();
    }

    @Test
    void outcomeExampleRoundTripsHandlingExcludeAndTimeFromEvent() {
        EvidenceVariable.R5 ev = Fixtures.assertRoundTrip(
                "evidencevariable-example-alive-independent-90day.json", EvidenceVariable.R5.class);

        assertThat(ev.getName()).isEqualTo("AliveAndNotFunctionallyDependentAt90Days");
        assertThat(ev.getActual()).isFalse();
        assertThat(ev.getHandling()).isEqualTo("dichotomous");
        assertThat(ev.getCharacteristic()).hasSize(2);
        EvidenceVariable.R5.Characteristic dependent = ev.getCharacteristic().get(0);
        assertThat(dependent.getExclude()).isTrue();
        assertThat(dependent.getDefinitionCodeableConcept().getCoding().get(0).getCode())
                .isEqualTo("718705001");
        EvidenceVariable.R5.Characteristic.TimeFromEvent at90 =
                dependent.getTimeFromEvent().get(0);
        assertThat(at90.getEventCodeableConcept().getCoding().get(0).getCode()).isEqualTo("study-start");
        assertThat(at90.getQuantity().getValue()).isEqualByComparingTo("90");
        assertThat(at90.getQuantity().getCode()).isEqualTo("d");
        assertThat(VALIDATOR.validate(ev, "")).isEmpty();
    }

    @Test
    void r5OnlySlotsRoundTrip() {
        EvidenceVariable.R5 ev = new EvidenceVariable.R5()
                .setUrl("http://example.org/EvidenceVariable/adults")
                .setStatus("active")
                .setVersionAlgorithmCoding(new Coding("http://hl7.org/fhir/version-algorithm", "semver"))
                .setShortTitle("Adults")
                .setCopyrightLabel("CC0")
                .setActual(true)
                .setHandling("continuous")
                .addCategory(new EvidenceVariable.R5.Category()
                        .setName("young")
                        .setValueRange(new Range()
                                .setLow(new Quantity().setValue(new BigDecimal("18")))
                                .setHigh(new Quantity().setValue(new BigDecimal("40")))))
                .addCategory(new EvidenceVariable.R5.Category()
                        .setName("other")
                        .setValueCodeableConcept(new CodeableConcept().setText("older")))
                .addCharacteristic(new EvidenceVariable.R5.Characteristic()
                        .setLinkId("age")
                        .setDefinitionExpression(
                                new Expression().setLanguage("text/cql").setExpression("AgeInYears() >= 18"))
                        .setInstancesQuantity(new Quantity().setValue(new BigDecimal("1")))
                        .setDurationRange(new Range().setLow(new Quantity().setValue(new BigDecimal("2"))))
                        .addTimeFromEvent(new EvidenceVariable.R5.Characteristic.TimeFromEvent()
                                .setEventDateTime(OffsetDateTime.of(2024, 1, 1, 0, 0, 0, 0, ZoneOffset.UTC))
                                .setQuantity(new Quantity().setValue(new BigDecimal("0")))))
                .addCharacteristic(new EvidenceVariable.R5.Characteristic()
                        .setDefinitionByCombination(new EvidenceVariable.R5.Characteristic.ByCombination()
                                .setCode("at-least")
                                .setThreshold(2)
                                .addCharacteristic(new EvidenceVariable.R5.Characteristic().setDefinitionId("age"))
                                .addCharacteristic(new EvidenceVariable.R5.Characteristic()
                                        .setDefinitionCanonical("http://example.org/EvidenceVariable/obese"))
                                .addCharacteristic(new EvidenceVariable.R5.Characteristic()
                                        .setDefinitionReference(new Reference("EvidenceVariable", "smoker")))))
                .addCharacteristic(new EvidenceVariable.R5.Characteristic()
                        .setDefinitionByTypeAndValue(new EvidenceVariable.R5.Characteristic.ByTypeAndValue()
                                .setType(new CodeableConcept().setText("consent"))
                                .addMethod(new CodeableConcept().setText("questionnaire"))
                                .setDevice(new Reference("Device", "d1"))
                                .setValueBoolean(true)));

        String json = ForgeMapper.toJson(ev);
        assertThat(json)
                .contains("\"versionAlgorithmCoding\"")
                .contains("\"shortTitle\":\"Adults\"")
                .contains("\"actual\":true")
                .contains("\"handling\":\"continuous\"")
                .contains("\"instancesQuantity\"")
                .contains("\"durationRange\"")
                .contains("\"eventDateTime\":\"2024-01-01T00:00:00Z\"")
                .contains("\"threshold\":2")
                .contains("\"valueBoolean\":true")
                .doesNotContain("jurisdiction")
                .doesNotContain("topic");
        EvidenceVariable.R5 back = ForgeMapper.fromJson(json, EvidenceVariable.R5.class);
        assertThat(back.getCategory().get(0).getValueRange().getHigh().getValue())
                .isEqualByComparingTo("40");
        assertThat(back.getCategory().get(1).getValueCodeableConcept().getText())
                .isEqualTo("older");
        EvidenceVariable.R5.Characteristic age = back.getCharacteristic().get(0);
        assertThat(age.getDefinitionExpression().getExpression()).isEqualTo("AgeInYears() >= 18");
        assertThat(age.getTimeFromEvent().get(0).getEventDateTime().getYear()).isEqualTo(2024);
        EvidenceVariable.R5.Characteristic.ByCombination atLeast =
                back.getCharacteristic().get(1).getDefinitionByCombination();
        assertThat(atLeast.getCharacteristic())
                .extracting(
                        EvidenceVariable.R5.Characteristic::getDefinitionId,
                        EvidenceVariable.R5.Characteristic::getDefinitionCanonical)
                .containsExactly(
                        org.assertj.core.groups.Tuple.tuple("age", null),
                        org.assertj.core.groups.Tuple.tuple(null, "http://example.org/EvidenceVariable/obese"),
                        org.assertj.core.groups.Tuple.tuple(null, null));
        assertThat(atLeast.getCharacteristic().get(2).getDefinitionReference().getReference())
                .isEqualTo("EvidenceVariable/smoker");
        EvidenceVariable.R5.Characteristic.ByTypeAndValue consent =
                back.getCharacteristic().get(2).getDefinitionByTypeAndValue();
        assertThat(consent.getMethod().get(0).getText()).isEqualTo("questionnaire");
        assertThat(consent.getDevice().getReference()).isEqualTo("Device/d1");
        assertThat(consent.getValueBoolean()).isTrue();
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
        assertThat(VALIDATOR.validate(back, "")).isEmpty();
    }

    @Test
    void nameRegexIsCnl0() {
        EvidenceVariable.R5 ev = new EvidenceVariable.R5().setStatus("draft").setName("not a machine name");
        assertThat(ev.validate(null)).extracting(ValidationError::code).containsExactly("cnl-0");
        assertThat(new EvidenceVariable.R5().setName("MachineName_1").validate(null))
                .isEmpty();
    }
}
