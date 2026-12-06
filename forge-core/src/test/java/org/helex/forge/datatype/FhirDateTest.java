package org.helex.forge.datatype;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.resource.Patient;
import org.helex.forge.resource.Person;
import org.helex.forge.resource.Practitioner;
import org.helex.forge.resource.RelatedPerson;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * {@link FhirDate}: a FHIR {@code date} that stays the year, the month or the day it was given —
 * and is the plain string in JSON whichever mapper reads or writes it.
 */
class FhirDateTest {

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
        "1973,       YEAR,  1973-01-01, 1973-12-31",
        "1973-02,    MONTH, 1973-02-01, 1973-02-28",
        "2024-02,    MONTH, 2024-02-01, 2024-02-29",
        "1973-02-10, DAY,   1973-02-10, 1973-02-10",
        "2024-02-29, DAY,   2024-02-29, 2024-02-29",
        "0001,       YEAR,  0001-01-01, 0001-12-31"
    })
    void keepsThePrecisionItWasGiven(String text, DatePrecision precision, String firstDay, String lastDay) {
        FhirDate date = FhirDate.parse(text);

        assertThat(date).hasToString(text);
        assertThat(date.getPrecision()).isEqualTo(precision);
        assertThat(date.toLocalDate()).isEqualTo(LocalDate.parse(firstDay));
        assertThat(date.lastDay()).isEqualTo(LocalDate.parse(lastDay));
        assertThat(date.isComplete()).isEqualTo(precision == DatePrecision.DAY);
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "1973-13",
                "1973-00",
                "1973-02-30",
                "2023-02-29",
                "1973-2-1",
                "73-02-10",
                "19730210",
                "1973-02-10T00:00:00",
                "1973-02-10T00:00:00Z",
                "1973/02/10",
                "0000",
                "0000-01-01",
                "197a",
                "yesterday",
                "1973-",
                "-1973"
            })
    void refusesWhatIsNotADate(String text) {
        assertThatThrownBy(() -> FhirDate.parse(text))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(text);
    }

    @Test
    void nothingIsNoDate() {
        assertThat(FhirDate.parse(null)).isNull();
        assertThat(FhirDate.parse("")).isNull();
        assertThat(FhirDate.parse("  ")).isNull();
        assertThat(FhirDate.of((LocalDate) null)).isNull();
        assertThat(FhirDate.of((YearMonth) null)).isNull();
        assertThat(FhirDate.parse(" 1973-02 ")).hasToString("1973-02");
    }

    @Test
    void isBuiltFromJavaTimeValues() {
        assertThat(FhirDate.of(LocalDate.of(1973, 2, 10))).isEqualTo(FhirDate.parse("1973-02-10"));
        assertThat(FhirDate.of(YearMonth.of(1973, 2))).isEqualTo(FhirDate.parse("1973-02"));
        assertThat(FhirDate.ofYear(1973)).isEqualTo(FhirDate.parse("1973"));
        assertThat(FhirDate.ofYear(987)).hasToString("0987");
    }

    @Test
    void aYearIsNotItsFirstDay() {
        // Same first day, different facts: equality is on what was said.
        assertThat(FhirDate.parse("1973")).isNotEqualTo(FhirDate.parse("1973-01-01"));
        assertThat(FhirDate.parse("1973")).isNotEqualTo(FhirDate.parse("1973-01"));
        assertThat(FhirDate.parse("1973-02")).isEqualTo(FhirDate.parse("1973-02"));
        assertThat(FhirDate.parse("1973-02")).hasSameHashCodeAs(FhirDate.parse("1973-02"));
    }

    @Test
    void sortsByFirstDayThenCoarserFirst() {
        List<FhirDate> sorted = Stream.of("1973-02-10", "1973", "1972-12-31", "1973-01-01", "1973-01", "1974")
                .map(FhirDate::parse)
                .sorted()
                .toList();

        assertThat(sorted)
                .extracting(FhirDate::toString)
                .containsExactly("1972-12-31", "1973", "1973-01", "1973-01-01", "1973-02-10", "1974");
    }

    // ---- JSON: a plain string under every mapper ----

    @ParameterizedTest
    @ValueSource(strings = {"1973", "1973-02", "1973-02-10"})
    void isAPlainStringUnderEveryMapper(String text) throws Exception {
        String json = "{\"birthDate\":\"" + text + "\"}";

        Patient.R5 forge = ForgeMapper.fromJson(json, Patient.R5.class);
        Patient.R5 jackson2Defaults = JACKSON2_DEFAULTS.readValue(json, Patient.R5.class);
        Patient.R5 jackson3 = JACKSON3.readValue(json, Patient.R5.class);

        assertThat(forge.getBirthDate()).isEqualTo(FhirDate.parse(text));
        assertThat(jackson2Defaults.getBirthDate()).isEqualTo(FhirDate.parse(text));
        assertThat(jackson3.getBirthDate()).isEqualTo(FhirDate.parse(text));
        assertThat(ForgeMapper.toJson(forge)).isEqualTo(json);
        assertThat(JACKSON2_DEFAULTS.writeValueAsString(jackson2Defaults)).isEqualTo(json);
        assertThat(JACKSON3.writeValueAsString(jackson3)).isEqualTo(json);
    }

    @Test
    void anAbsentOrNullDateIsNoDateUnderEveryMapper() throws Exception {
        for (String json : List.of("{}", "{\"birthDate\":null}")) {
            assertThat(ForgeMapper.fromJson(json, Patient.class).getBirthDate()).isNull();
            assertThat(JACKSON2_DEFAULTS.readValue(json, Patient.R5.class).getBirthDate())
                    .isNull();
            assertThat(JACKSON3.readValue(json, Patient.R5.class).getBirthDate())
                    .isNull();
        }
    }

    @Test
    void aDateThatIsNotOneFailsTheReadUnderEveryMapper() {
        String json = "{\"birthDate\":\"1973-13\"}";

        assertThatThrownBy(() -> ForgeMapper.instance().readValue(json, Patient.class))
                .isInstanceOf(tools.jackson.databind.DatabindException.class)
                .hasMessageContaining("1973-13");
        assertThatThrownBy(() -> JACKSON2_DEFAULTS.readValue(json, Patient.R5.class))
                .isInstanceOf(tools.jackson.databind.DatabindException.class);
        assertThatThrownBy(() -> JACKSON3.readValue(json, Patient.R5.class))
                .isInstanceOf(tools.jackson.core.JacksonException.class);
    }

    @Test
    void everyBirthDateKeepsAPartialValue() {
        String json = "{\"birthDate\":\"1973-02\"}";

        assertThat(ForgeMapper.toJson(ForgeMapper.fromJson(json, Patient.class)))
                .isEqualTo(json);
        assertThat(ForgeMapper.toJson(ForgeMapper.fromJson(json, RelatedPerson.class)))
                .isEqualTo(json);
        assertThat(ForgeMapper.toJson(ForgeMapper.fromJson(json, Practitioner.class)))
                .isEqualTo(json);
        assertThat(ForgeMapper.toJson(ForgeMapper.fromJson(json, Person.class))).isEqualTo(json);
    }

    @Test
    void aPartialBirthDateSurvivesTheWireFormInsideABundle() {
        String json = "{\"resourceType\":\"Bundle\",\"type\":\"searchset\",\"entry\":["
                + "{\"resource\":{\"resourceType\":\"Patient\",\"birthDate\":\"1973\"}},"
                + "{\"resource\":{\"resourceType\":\"Patient\",\"birthDate\":\"1981-12-18\"}}]}";

        assertThat(ForgeMapper.writeResource(ForgeMapper.readResource(json))).isEqualTo(json);
    }
}
