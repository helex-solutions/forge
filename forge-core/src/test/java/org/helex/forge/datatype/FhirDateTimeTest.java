package org.helex.forge.datatype;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.resource.Condition;
import org.helex.forge.resource.Patient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * {@link FhirDateTime}: a FHIR {@code dateTime} that stays as precise as it was given, with the
 * offset it was given — and is the plain string in JSON whichever mapper reads or writes it.
 */
class FhirDateTimeTest {

    /** A mapper without ForgeModule on Jackson 2's defaults, as a consumer that kept them builds it. */
    private static final tools.jackson.databind.json.JsonMapper JACKSON2_DEFAULTS =
            tools.jackson.databind.json.JsonMapper.builderWithJackson2Defaults()
                    .disable(tools.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                    .changeDefaultPropertyInclusion(incl ->
                            incl.withValueInclusion(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_EMPTY))
                    .build();

    private static final tools.jackson.databind.json.JsonMapper JACKSON3 =
            tools.jackson.databind.json.JsonMapper.builder()
                    .disable(tools.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                    .changeDefaultPropertyInclusion(incl ->
                            incl.withValueInclusion(com.fasterxml.jackson.annotation.JsonInclude.Include.NON_EMPTY))
                    .build();

    // ---- the value ----

    @ParameterizedTest
    @CsvSource({
        // text,                              precision, first instant
        "2023,                                YEAR,      2023-01-01T00:00:00Z",
        "2023-12,                             MONTH,     2023-12-01T00:00:00Z",
        "2023-12-28,                          DAY,       2023-12-28T00:00:00Z",
        "2026-09-30T10:44:40+03:00,           TIMESTAMP, 2026-09-30T10:44:40+03:00",
        "2026-09-30T10:44:40Z,                TIMESTAMP, 2026-09-30T10:44:40Z",
        "2026-09-30T10:44:40-00:00,           TIMESTAMP, 2026-09-30T10:44:40Z",
        "2026-01-01T00:30:00+02:00,           TIMESTAMP, 2026-01-01T00:30:00+02:00",
        "2026-09-30T10:44:40.000+03:00,       TIMESTAMP, 2026-09-30T10:44:40+03:00",
        "2026-09-30T10:44:40.123456789+03:00, TIMESTAMP, 2026-09-30T10:44:40.123456789+03:00",
        "2026-09-30T10:44:40.5Z,              TIMESTAMP, 2026-09-30T10:44:40.5Z",
        // what servers send beyond the specification: no offset, no seconds, a compact offset
        "2026-09-30T10:44:40,                 SECOND,    2026-09-30T10:44:40Z",
        "2026-09-30T10:44:40.250,             MILLISECOND, 2026-09-30T10:44:40.250Z",
        "2026-09-30T10:44,                    MINUTE,    2026-09-30T10:44:00Z",
        "2026-09-30T10:44+03:00,              TIMESTAMP, 2026-09-30T10:44:00+03:00",
        "2026-09-30T10:44:40+0300,            TIMESTAMP, 2026-09-30T10:44:40+03:00",
        "2026-09-30T10:44:40+03,              TIMESTAMP, 2026-09-30T10:44:40+03:00"
    })
    void keepsThePrecisionAndTheOffsetItWasGiven(String text, DatePrecision precision, String instant) {
        FhirDateTime dateTime = FhirDateTime.parse(text);
        OffsetDateTime expected = OffsetDateTime.parse(instant);

        assertThat(dateTime).hasToString(text);
        assertThat(dateTime.getPrecision()).isEqualTo(precision);
        // The offset is the one sent, not UTC: exact equality, not "the same instant".
        assertThat(dateTime.toOffsetDateTime().toString()).isEqualTo(expected.toString());
    }

    @Test
    void tellsTheLocalDayAndTimeOfAnOffsetTimestamp() {
        // Half past midnight in Tallinn on New Year's Day is still 31 December at UTC. The day a
        // person died is the local one.
        FhirDateTime death = FhirDateTime.parse("2026-01-01T00:30:00+02:00");

        assertThat(death.toLocalDate()).hasToString("2026-01-01");
        assertThat(death.getTime()).isEqualTo(LocalTime.of(0, 30));
        assertThat(death.getOffset()).isEqualTo(ZoneOffset.ofHours(2));
        assertThat(death.toFhirDate()).hasToString("2026-01-01");
        assertThat(death.toOffsetDateTime().toInstant()).hasToString("2025-12-31T22:30:00Z");
    }

    @Test
    void aDateHasNoTimeAndNoOffset() {
        FhirDateTime month = FhirDateTime.parse("2023-12");

        assertThat(month.getTime()).isNull();
        assertThat(month.getOffset()).isNull();
        assertThat(month.toLocalDate()).hasToString("2023-12-01");
        assertThat(month.toFhirDate()).isEqualTo(FhirDate.parse("2023-12"));
        assertThat(FhirDateTime.parse("2023").toFhirDate()).isEqualTo(FhirDate.parse("2023"));
        assertThat(FhirDateTime.of(FhirDate.parse("2023-12"))).isEqualTo(month);
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "2023-13",
                "2023-02-30",
                "23-12-28",
                "2026-09-30T24:00:00+03:00",
                "2026-09-30T10:60:00Z",
                "2026-09-30T10:44:61Z",
                "2026-09-30 10:44:40+03:00",
                "2026-09-30T10:44:40 +03:00",
                "2026-09-30T10:44:40+25:00",
                "2026-09-30T10+03:00",
                "2026-09-30T10:44:40.+03:00",
                "2026-09T10:44:40Z",
                "0000-01-01T00:00:00Z",
                "tomorrow"
            })
    void refusesWhatIsNotADateTime(String text) {
        assertThatThrownBy(() -> FhirDateTime.parse(text))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(text);
    }

    @Test
    void nothingIsNoDateTime() {
        assertThat(FhirDateTime.parse(null)).isNull();
        assertThat(FhirDateTime.parse(" ")).isNull();
        assertThat(FhirDateTime.of((OffsetDateTime) null)).isNull();
        assertThat(FhirDateTime.of((FhirDate) null)).isNull();
    }

    @Test
    void anInstantBuiltInCodeKeepsItsOffset() {
        assertThat(FhirDateTime.of(OffsetDateTime.parse("2026-09-30T10:44:40+03:00")))
                .hasToString("2026-09-30T10:44:40+03:00");
        assertThat(FhirDateTime.of(OffsetDateTime.parse("2026-09-30T07:44:40Z")))
                .hasToString("2026-09-30T07:44:40Z");
    }

    @Test
    void theSameInstantWrittenDifferentlyIsADifferentValue() {
        FhirDateTime tallinn = FhirDateTime.parse("2026-09-30T10:44:40+03:00");
        FhirDateTime utc = FhirDateTime.parse("2026-09-30T07:44:40Z");

        assertThat(tallinn).isNotEqualTo(utc);
        assertThat(tallinn.toOffsetDateTime().toInstant())
                .isEqualTo(utc.toOffsetDateTime().toInstant());
        assertThat(tallinn).isEqualTo(FhirDateTime.parse("2026-09-30T10:44:40+03:00"));
        assertThat(tallinn).hasSameHashCodeAs(FhirDateTime.parse("2026-09-30T10:44:40+03:00"));
    }

    @Test
    void sortsByInstantThenCoarserFirst() {
        List<FhirDateTime> sorted = Stream.of(
                        "2026-09-30T10:44:40+03:00", "2026", "2026-09-30", "2026-09-30T06:00:00Z", "2025-12")
                .map(FhirDateTime::parse)
                .sorted()
                .toList();

        assertThat(sorted)
                .extracting(FhirDateTime::toString)
                .containsExactly("2025-12", "2026", "2026-09-30", "2026-09-30T06:00:00Z", "2026-09-30T10:44:40+03:00");
    }

    // ---- JSON: a plain string under every mapper ----

    @ParameterizedTest
    @ValueSource(
            strings = {
                "2023",
                "2023-12",
                "2023-12-28",
                "2026-01-01T00:30:00+02:00",
                "2026-09-30T10:44:40.000+03:00",
                "2026-09-30T07:44:40Z"
            })
    void isAPlainStringUnderEveryMapper(String text) throws Exception {
        String json = "{\"deceasedDateTime\":\"" + text + "\"}";

        Patient.R5 forge = ForgeMapper.fromJson(json, Patient.R5.class);
        Patient.R5 jackson2Defaults = JACKSON2_DEFAULTS.readValue(json, Patient.R5.class);
        Patient.R5 jackson3 = JACKSON3.readValue(json, Patient.R5.class);

        assertThat(forge.getDeceasedDateTime()).isEqualTo(FhirDateTime.parse(text));
        assertThat(ForgeMapper.toJson(forge)).isEqualTo(json);
        assertThat(JACKSON2_DEFAULTS.writeValueAsString(jackson2Defaults)).isEqualTo(json);
        assertThat(JACKSON3.writeValueAsString(jackson3)).isEqualTo(json);
    }

    @Test
    void aDateTimeThatIsNotOneFailsTheReadUnderEveryMapper() {
        String json = "{\"deceasedDateTime\":\"2023-13\"}";

        assertThatThrownBy(() -> ForgeMapper.instance().readValue(json, Patient.class))
                .isInstanceOf(tools.jackson.databind.DatabindException.class)
                .hasMessageContaining("2023-13");
        assertThatThrownBy(() -> JACKSON3.readValue(json, Patient.R5.class))
                .isInstanceOf(tools.jackson.core.JacksonException.class);
    }

    @Test
    void theOnsetOfAConditionKeepsItsPrecision() {
        // "It started in spring 2019" is a month; a neighbouring dateTime of the same resource is
        // an ordinary OffsetDateTime and keeps its text only through ForgeMapper.
        String json = "{\"resourceType\":\"Condition\",\"onsetDateTime\":\"2019-04\","
                + "\"abatementDateTime\":\"2019-06\",\"recordedDate\":\"2019-06-03T09:00:00+03:00\"}";

        Condition.R5 condition = (Condition.R5) ForgeMapper.readResource(json);

        assertThat(condition.getOnsetDateTime()).isEqualTo(FhirDateTime.parse("2019-04"));
        assertThat(condition.getOnsetDateTime().getPrecision()).isEqualTo(DatePrecision.MONTH);
        assertThat(condition.getAbatementDateTime()).isEqualTo(OffsetDateTime.parse("2019-06-01T00:00:00Z"));
        assertThat(ForgeMapper.writeResource(condition)).isEqualTo(json);
    }
}
