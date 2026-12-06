package org.helex.forge.resource;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.helex.forge.Fixtures;
import org.helex.forge.datatype.Age;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.Reference;
import org.helex.forge.jackson.ForgeMapper;
import org.junit.jupiter.api.Test;

/** Round-trip of the typed R5 {@link ActivityDefinition} against the spec example and the R5-only slots. */
class ActivityDefinitionTest {

    @Test
    void referralExampleRoundTrips() {
        ActivityDefinition.R5 ad =
                Fixtures.assertRoundTrip("activitydefinition-example.json", ActivityDefinition.R5.class);

        assertThat(ad.getUrl())
                .isEqualTo("http://motivemi.com/artifacts/ActivityDefinition/referralPrimaryCareMentalHealthEx");
        assertThat(ad.getIdentifier()).hasSize(2);
        assertThat(ad.getVersion()).isEqualTo("1.1.0");
        assertThat(ad.getStatus()).isEqualTo("active");
        assertThat(ad.getExperimental()).isTrue();
        assertThat(ad.getDate().getYear()).isEqualTo(2017);
        assertThat(ad.getUseContext()).hasSize(7);
        assertThat(ad.getJurisdiction().get(0).getCoding().get(0).getCode()).isEqualTo("US");
        assertThat(ad.getEffectivePeriod().getEnd().getMonthValue()).isEqualTo(12);
        assertThat(ad.getRelatedArtifact()).extracting("type").containsExactly("citation", "predecessor");
        assertThat(ad.getKind()).isEqualTo("ServiceRequest");
        assertThat(ad.getCode().getCoding().get(0).getCode()).isEqualTo("306206005");
        assertThat(ad.getParticipant()).hasSize(1);
        assertThat(ad.getParticipant().get(0).getType()).isEqualTo("practitioner");
    }

    @Test
    void r5OnlySlotsRoundTrip() {
        ActivityDefinition.R5 ad = new ActivityDefinition.R5()
                .setUrl("http://example.org/ActivityDefinition/bp")
                .setStatus("active")
                .setVersionAlgorithmCoding(new Coding()
                        .setSystem("http://hl7.org/fhir/version-algorithm")
                        .setCode("semver"))
                .setSubjectCodeableConcept(new CodeableConcept().setText("Patient"))
                .setCopyrightLabel("CC0")
                .setKind("ServiceRequest")
                .setTimingAge(new Age(new BigDecimal("18"), "a"))
                .setAsNeededCodeableConcept(new CodeableConcept().setText("when symptomatic"))
                .setLocation(CodeableReference.of(new Reference("Location", "7")))
                .setProductCodeableConcept(new CodeableConcept().setText("Amlodipine 5 mg"))
                .setSpecimenRequirement(java.util.List.of("http://example.org/SpecimenDefinition/blood"))
                .setObservationRequirement(java.util.List.of("http://example.org/ObservationDefinition/bp"))
                .setObservationResultRequirement(
                        java.util.List.of("http://example.org/ObservationDefinition/bp-result"))
                .addParticipant(new ActivityDefinition.R5.Participant()
                        .setType("practitioner")
                        .setTypeCanonical("http://example.org/CapabilityStatement/gp")
                        .setRole(new CodeableConcept().setText("GP"))
                        .setFunction(new CodeableConcept().setText("performer")))
                .addDynamicValue(new ActivityDefinition.DynamicValue()
                        .setPath("occurrenceDateTime")
                        .setExpression(new Expression().setLanguage("text/cql").setExpression("Now()")));

        String json = ForgeMapper.toJson(ad);
        assertThat(json)
                .contains("\"versionAlgorithmCoding\"")
                .contains("\"subjectCodeableConcept\"")
                .contains("\"copyrightLabel\":\"CC0\"")
                .contains("\"timingAge\"")
                .contains("\"asNeededCodeableConcept\"")
                .contains("\"location\":{\"reference\":{\"reference\":\"Location/7\"")
                .contains("\"productCodeableConcept\"")
                .contains("\"specimenRequirement\":[\"http://example.org/SpecimenDefinition/blood\"]")
                .contains("\"typeCanonical\"")
                .contains("\"dynamicValue\"");

        ActivityDefinition.R5 back = ForgeMapper.fromJson(json, ActivityDefinition.R5.class);
        assertThat(back.getVersionAlgorithmCoding().getCode()).isEqualTo("semver");
        assertThat(back.getTimingAge().getValue()).isEqualByComparingTo("18");
        assertThat(back.getLocation().getReference().getReference()).isEqualTo("Location/7");
        assertThat(back.getObservationResultRequirement())
                .containsExactly("http://example.org/ObservationDefinition/bp-result");
        assertThat(back.getParticipant().get(0).getFunction().getText()).isEqualTo("performer");
        assertThat(back.getDynamicValue().get(0).getPath()).isEqualTo("occurrenceDateTime");
        assertThat(back.getDynamicValue().get(0).getExpression().getExpression())
                .isEqualTo("Now()");
        assertThat(ForgeMapper.toJson(back)).isEqualTo(json);
    }
}
