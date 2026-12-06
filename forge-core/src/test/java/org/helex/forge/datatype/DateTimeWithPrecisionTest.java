package org.helex.forge.datatype;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import org.helex.forge.jackson.ForgeMapper;
import org.helex.forge.validation.ValidationError;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * {@link DateTimeWithPrecision}: a moment as the parts of it that are known, with the precision as
 * a {@code date-precision-vs} code of its own.
 */
class DateTimeWithPrecisionTest {

    /** {@code parts} is year, month, day, hour, minute, second, millisecond — as many as are known. */
    private static DateTimeWithPrecision of(String precision, String timezone, Integer... parts) {
        Integer[] all = java.util.Arrays.copyOf(parts, 7);
        return new DateTimeWithPrecision()
                .setYear(all[0])
                .setMonth(all[1])
                .setDay(all[2])
                .setHour(all[3])
                .setMinute(all[4])
                .setSecond(all[5])
                .setMillisecond(all[6])
                .setTimezone(timezone == null ? null : ZoneOffset.of(timezone))
                .setPrecision(precision);
    }

    private static Integer[] parts(String text) {
        if (text == null) {
            return new Integer[0];
        }
        String[] split = text.trim().split(" ");
        Integer[] parts = new Integer[split.length];
        for (int i = 0; i < split.length; i++) {
            parts[i] = "-".equals(split[i]) ? null : Integer.valueOf(split[i]);
        }
        return parts;
    }

    // ---- every precision: what it holds, and what FHIR is given ----

    @ParameterizedTest
    @CsvSource(
            nullValues = "-",
            value = {
                // precision,  parts (y m d h min s ms), timezone, first day,  FHIR date,  FHIR dateTime
                "year,         1973,                     -,      1973-01-01, 1973,       1973",
                "month,        1973 2,                   -,      1973-02-01, 1973-02,    1973-02",
                "day,          1973 2 10,                -,      1973-02-10, 1973-02-10, 1973-02-10",
                "hour,         1973 2 10 7,              -,      1973-02-10, 1973-02-10, 1973-02-10T07:00:00",
                "minute,       1973 2 10 7 30,           -,      1973-02-10, 1973-02-10, 1973-02-10T07:30:00",
                "second,       1973 2 10 7 30 15,        -,      1973-02-10, 1973-02-10, 1973-02-10T07:30:15",
                "millisecond,  1973 2 10 7 30 15 40,     -,      1973-02-10, 1973-02-10, 1973-02-10T07:30:15.040",
                "timestamp,    1973 2 10 7 30 15,        +02:00, 1973-02-10, 1973-02-10, 1973-02-10T07:30:15+02:00",
                "timestamp,    1973 2 10 7 30 15 0,      Z,      1973-02-10, 1973-02-10, 1973-02-10T07:30:15.000Z"
            })
    void eachPrecisionIsValidAndHasItsFhirForm(
            String precision, String parts, String timezone, String firstDay, String fhirDate, String fhirDateTime) {
        DateTimeWithPrecision value = of(precision, timezone, parts(parts));

        assertThat(value.validate(null)).isEmpty();
        assertThat(value.precisionOf()).isEqualTo(DatePrecision.ofCode(precision));
        assertThat(value.toLocalDate()).isEqualTo(LocalDate.parse(firstDay));
        assertThat(value.toFhirDate()).hasToString(fhirDate);
        assertThat(value.toFhirDateTime()).hasToString(fhirDateTime);
    }

    @Test
    void theCodesAreThoseOfTheValueSetCoarsestFirst() {
        assertThat(DatePrecision.values())
                .extracting(DatePrecision::code)
                .containsExactly("year", "month", "day", "hour", "minute", "second", "millisecond", "timestamp");
        assertThat(DatePrecision.ofCode("AAA")).isNull();
        assertThat(DatePrecision.DAY.hasTime()).isFalse();
        assertThat(DatePrecision.HOUR.hasTime()).isTrue();
    }

    @Test
    void anUnknownPartIsAbsentNotFilledIn() {
        DateTimeWithPrecision year = of("year", null, 1973);

        assertThat(year.getMonth()).isNull();
        assertThat(year.getDay()).isNull();
        assertThat(year.toLocalTime()).isNull();
        assertThat(ForgeMapper.toJson(year)).isEqualTo("{\"year\":1973,\"precision\":\"year\"}");
        assertThat(of("minute", null, 1973, 2, 10, 7, 30).toLocalTime()).isEqualTo(LocalTime.of(7, 30));
    }

    // ---- from FHIR ----

    @ParameterizedTest
    @CsvSource(
            nullValues = "-",
            value = {
                // FHIR text,                   precision,   parts,                timezone
                "1973,                          year,        1973,                 -",
                "1973-02,                       month,       1973 2,               -",
                "1973-02-10,                    day,         1973 2 10,            -",
                "1973-02-10T07:30,              minute,      1973 2 10 7 30,       -",
                "1973-02-10T07:30:15,           second,      1973 2 10 7 30 15,    -",
                "1973-02-10T07:30:15.040,       millisecond, 1973 2 10 7 30 15 40, -",
                "1973-02-10T07:30:15+02:00,     timestamp,   1973 2 10 7 30 15,    +02:00",
                "1973-02-10T07:30:15.040+02:00, timestamp,   1973 2 10 7 30 15 40, +02:00",
                "1973-02-10T07:30:15.0409Z,     timestamp,   1973 2 10 7 30 15 40, Z",
                "1973-02-10T07:30+02:00,        timestamp,   1973 2 10 7 30 0,     +02:00"
            })
    void isBuiltFromAFhirDateTimeAsPreciselyAsItWasGiven(String text, String precision, String parts, String timezone) {
        DateTimeWithPrecision value = DateTimeWithPrecision.of(FhirDateTime.parse(text));
        DateTimeWithPrecision expected = of(precision, timezone, parts(parts));

        assertThat(ForgeMapper.toJson(value)).isEqualTo(ForgeMapper.toJson(expected));
        assertThat(value.validate(null)).isEmpty();
    }

    @Test
    void isBuiltFromAFhirDate() {
        DateTimeWithPrecision birth = DateTimeWithPrecision.of(FhirDate.parse("1973-02"));

        assertThat(birth.getPrecision()).isEqualTo("month");
        assertThat(birth.getYear()).isEqualTo(1973);
        assertThat(birth.getMonth()).isEqualTo(2);
        assertThat(birth.getDay()).isNull();
        assertThat(birth.toFhirDate()).isEqualTo(FhirDate.parse("1973-02"));
        assertThat(DateTimeWithPrecision.of((FhirDate) null)).isNull();
        assertThat(DateTimeWithPrecision.of((FhirDateTime) null)).isNull();
    }

    @Test
    void anEmptyValueHasNoFhirForm() {
        DateTimeWithPrecision empty = new DateTimeWithPrecision();

        assertThat(empty.validate(null)).isEmpty();
        assertThat(empty.toLocalDate()).isNull();
        assertThat(empty.toFhirDate()).isNull();
        assertThat(empty.toFhirDateTime()).isNull();
    }

    // ---- a date worked out from an age ----

    @Test
    void aDateWorkedOutFromAnAgeIsAYear() {
        Age forty = new Age();
        forty.setValue(new BigDecimal("40")).setCode("a").setSystem("http://unitsofmeasure.org");
        DateTimeWithPrecision birth = of("year", null, 1986).setAge(forty);

        assertThat(birth.validate(null)).isEmpty();
        assertThat(birth.toFhirDate()).hasToString("1986");

        birth.setMonth(1).setPrecision("month");
        assertThat(birth.validate(null)).extracting(ValidationError::code).containsExactly("dtp-7");
    }

    // ---- what does not fit together ----

    @ParameterizedTest
    @CsvSource(
            nullValues = "-",
            value = {
                // precision, parts,                 timezone, error,  path
                "-,          1973 2 10,             -,        dtp-1,  precision",
                "AAA,        1973 2 10,             -,        dtp-2,  precision",
                "day,        1973 2,                -,        dtp-3,  day",
                "month,      - 2,                   -,        dtp-3,  year",
                "minute,     1973 2 10 7,           -,        dtp-3,  minute",
                "year,       1973 2,                -,        dtp-4,  month",
                "day,        1973 2 10 7,           -,        dtp-4,  hour",
                "second,     1973 2 10 7 30 15 40,  -,        dtp-4,  millisecond",
                "day,        1973 2 30,             -,        dtp-5,  day",
                "month,      1973 13,               -,        dtp-5,  day",
                "hour,       1973 2 10 24,          -,        dtp-5,  hour",
                "timestamp,  1973 2 10 7 30 15,     -,        dtp-6,  timezone",
                "second,     1973 2 10 7 30 15,     +02:00,   dtp-6,  timezone"
            })
    void saysWhatDoesNotFitThePrecision(String precision, String parts, String timezone, String error, String path) {
        assertThat(of(precision, timezone, parts(parts)).validate(null))
                .singleElement()
                .satisfies(found -> {
                    assertThat(found.code()).isEqualTo(error);
                    assertThat(found.path()).isEqualTo(path);
                });
    }

    @Test
    void partsThatNameNoRealMomentHaveNoFhirForm() {
        assertThat(of("day", null, 1973, 2, 30).toLocalDate()).isNull();
        assertThat(of("day", null, 1973, 2, 30).toFhirDate()).isNull();
        assertThat(of("hour", null, 1973, 2, 10, 24).toFhirDateTime()).isNull();
    }

    // ---- JSON ----

    @Test
    void roundTripsAsAnObjectOfItsPartsAndItsPrecisionCode() {
        String json = "{\"year\":1973,\"month\":2,\"day\":10,\"hour\":7,\"minute\":30,\"second\":0,"
                + "\"timezone\":\"+02:00\",\"precision\":\"timestamp\"}";

        DateTimeWithPrecision value = ForgeMapper.fromJson(json, DateTimeWithPrecision.class);

        assertThat(value.getYear()).isEqualTo(1973);
        assertThat(value.getSecond()).isZero();
        assertThat(value.getMillisecond()).isNull();
        assertThat(value.getTimezone()).isEqualTo(ZoneOffset.ofHours(2));
        assertThat(value.getPrecision()).isEqualTo("timestamp");
        assertThat(value.validate(null)).isEmpty();
        assertThat(ForgeMapper.toJson(value)).isEqualTo(json);

        String fromAge = "{\"year\":1986,\"precision\":\"year\",\"age\":{\"value\":40,\"code\":\"a\"}}";
        assertThat(ForgeMapper.toJson(ForgeMapper.fromJson(fromAge, DateTimeWithPrecision.class)))
                .isEqualTo(fromAge);
    }
}
