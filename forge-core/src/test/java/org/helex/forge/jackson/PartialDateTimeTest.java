package org.helex.forge.jackson;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import org.helex.forge.datatype.Extension;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Meta;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Timing;
import org.helex.forge.resource.Bundle;
import org.helex.forge.resource.Encounter;
import org.helex.forge.resource.RelatedPerson;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.databind.DatabindException;

/**
 * A FHIR {@code dateTime} that stops at the year, the month or the day — or has no offset — is read
 * into its {@code OffsetDateTime} field as the first instant at UTC, and written back as the text it
 * came as while the field is unchanged. A full timestamp is read as the instant at UTC, as it always
 * was, and written back with the offset and the fraction it came with.
 */
class PartialDateTimeTest {

    // ---- read ----

    @ParameterizedTest
    @CsvSource({
        "2021,                2021-01-01T00:00:00Z",
        "2021-11,             2021-11-01T00:00:00Z",
        "2021-11-23,          2021-11-23T00:00:00Z",
        "2021-11-23T10:15:30, 2021-11-23T10:15:30Z",
        "2021-11-23T10:15,    2021-11-23T10:15:00Z",
        "2024-02-29,          2024-02-29T00:00:00Z"
    })
    void readsAPartialDateTimeAsTheFirstInstantAtUtc(String text, String instant) {
        Period period = ForgeMapper.fromJson("{\"start\":\"" + text + "\"}", Period.class);

        assertThat(period.getStart()).isEqualTo(OffsetDateTime.parse(instant));
    }

    @Test
    void readsAFullTimestampAsTheSameInstantAtUtc() {
        // The value is whatever the standard deserializer made of it in 0.30.0: the instant, at UTC.
        Period period = ForgeMapper.fromJson(
                "{\"start\":\"2021-11-23T10:15:30+02:00\",\"end\":\"2021-11-23T10:15:30Z\"}", Period.class);

        assertThat(period.getStart()).isEqualTo(OffsetDateTime.parse("2021-11-23T08:15:30Z"));
        assertThat(period.getStart().getOffset()).isEqualTo(ZoneOffset.UTC);
        assertThat(period.getEnd()).isEqualTo(OffsetDateTime.parse("2021-11-23T10:15:30Z"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"2021-13", "2021-02-30", "21-11-23", "2021-11-23T25:00:00", "yesterday", "202a"})
    void refusesWhatIsNotADateTime(String text) {
        assertThatThrownBy(() -> ForgeMapper.instance().readValue("{\"start\":\"" + text + "\"}", Period.class))
                .isInstanceOf(DatabindException.class);
    }

    // ---- write ----

    @ParameterizedTest
    @ValueSource(strings = {"2021", "2021-11", "2021-11-23", "2021-11-23T10:15:30"})
    void writesAnUnchangedValueAsTheTextItCameAs(String text) {
        String json = "{\"start\":\"" + text + "\"}";

        assertThat(ForgeMapper.toJson(ForgeMapper.fromJson(json, Period.class))).isEqualTo(json);
    }

    @Test
    void writesAValueSetAfterwardsAsAFullTimestamp() {
        Period period = ForgeMapper.fromJson("{\"start\":\"2021-11-23\",\"end\":\"2023-12-28\"}", Period.class);

        period.setStart(OffsetDateTime.parse("2022-01-05T08:00:00Z"));

        assertThat(ForgeMapper.toJson(period)).isEqualTo("{\"start\":\"2022-01-05T08:00:00Z\",\"end\":\"2023-12-28\"}");
    }

    @Test
    void keepsTheTextWhenTheSameValueIsSetAgain() {
        Period period = ForgeMapper.fromJson("{\"start\":\"2021-11-23\"}", Period.class);

        period.setStart(OffsetDateTime.parse("2021-11-23T00:00:00Z"));

        assertThat(ForgeMapper.toJson(period)).isEqualTo("{\"start\":\"2021-11-23\"}");
    }

    @Test
    void aValueBuiltInCodeIsWrittenAsAFullTimestamp() {
        Period period = new Period().setStart(OffsetDateTime.parse("2021-11-23T00:00:00Z"));

        assertThat(ForgeMapper.toJson(period)).isEqualTo("{\"start\":\"2021-11-23T00:00:00Z\"}");
    }

    @Test
    void keepsTheTextOnTheObjectThatOwnsTheField() {
        // Two periods and an extension inside one resource: each remembers its own text.
        String json = "{\"identifier\":[{\"value\":\"K0307337\",\"period\":{\"end\":\"2023-12-28\"}},"
                + "{\"value\":\"x\",\"period\":{\"start\":\"2020\",\"end\":\"2021-06-30T12:00:00Z\"}}],"
                + "\"period\":{\"start\":\"1995-10-21\"}}";

        RelatedPerson.R5 person = ForgeMapper.fromJson(json, RelatedPerson.R5.class);

        assertThat(person.getIdentifier())
                .extracting(Identifier::getPeriod)
                .extracting(Period::getEnd)
                .containsExactly(
                        OffsetDateTime.parse("2023-12-28T00:00:00Z"), OffsetDateTime.parse("2021-06-30T12:00:00Z"));
        assertThat(ForgeMapper.toJson(person)).isEqualTo(json);
        Extension extension = ForgeMapper.fromJson("{\"url\":\"u\",\"valueDateTime\":\"2021-11\"}", Extension.class);
        assertThat(ForgeMapper.toJson(extension)).isEqualTo("{\"url\":\"u\",\"valueDateTime\":\"2021-11\"}");
    }

    @Test
    void aPartialValueOfAResourceFieldSurvivesTheWireForm() {
        String json = "{\"resourceType\":\"Encounter\",\"plannedStartDate\":\"2023\"}";

        Encounter.R5 encounter = (Encounter.R5) ForgeMapper.readResource(json);

        assertThat(encounter.getPlannedStartDate()).isEqualTo(OffsetDateTime.parse("2023-01-01T00:00:00Z"));
        assertThat(ForgeMapper.writeResource(encounter)).isEqualTo(json);
    }

    // ---- a full timestamp: the offset and the fraction it came with ----

    @ParameterizedTest
    @CsvSource({
        // text as sent,                        value read (always the instant at UTC)
        "2026-09-30T10:44:40+03:00,             2026-09-30T07:44:40Z",
        "2026-09-30T10:44:40-05:00,             2026-09-30T15:44:40Z",
        "2026-09-30T10:44:40+00:00,             2026-09-30T10:44:40Z",
        "2026-09-30T10:44:40-00:00,             2026-09-30T10:44:40Z",
        "2026-09-30T10:44:40Z,                  2026-09-30T10:44:40Z",
        // a death shortly after midnight local time is the previous day, and year, at UTC
        "2026-01-01T00:30:00+02:00,             2025-12-31T22:30:00Z",
        "2026-09-30T10:44:40.000+03:00,         2026-09-30T07:44:40Z",
        "2026-09-30T10:44:40.000Z,              2026-09-30T10:44:40Z",
        "2026-09-30T10:44:40.120Z,              2026-09-30T10:44:40.12Z",
        "2026-09-30T10:44:40.123456789+03:00,   2026-09-30T07:44:40.123456789Z",
        // not FHIR, but what the standard deserializer always accepted
        "2026-09-30T10:44:40+0300,              2026-09-30T07:44:40Z",
        "2026-09-30T10:44+03:00,                2026-09-30T07:44:00Z"
    })
    void aFullTimestampIsWrittenBackAsItCame(String text, String instant) {
        String json = "{\"start\":\"" + text + "\"}";

        Period period = ForgeMapper.fromJson(json, Period.class);

        assertThat(period.getStart()).isEqualTo(OffsetDateTime.parse(instant));
        assertThat(period.getStart().getOffset()).isEqualTo(ZoneOffset.UTC);
        assertThat(ForgeMapper.toJson(period)).isEqualTo(json);
        // ...and what was written reads back to the same value and the same text.
        Period again = ForgeMapper.fromJson(ForgeMapper.toJson(period), Period.class);
        assertThat(again.getStart()).isEqualTo(period.getStart());
        assertThat(ForgeMapper.toJson(again)).isEqualTo(json);
    }

    @Test
    void keepsNoTextForATimestampThatIsWrittenTheSameAnyway() {
        Period period = ForgeMapper.fromJson("{\"start\":\"2026-09-30T10:44:40Z\"}", Period.class);

        assertThat(period.getPrimitiveText("start", period.getStart())).isNull();
        assertThat(ForgeMapper.toJson(period)).isEqualTo("{\"start\":\"2026-09-30T10:44:40Z\"}");
    }

    @Test
    void aTimestampSetAfterwardsIsWrittenAsItIs() {
        Period period = ForgeMapper.fromJson("{\"start\":\"2026-09-30T10:44:40+03:00\"}", Period.class);

        period.setStart(OffsetDateTime.parse("2026-10-01T09:00:00+03:00"));

        // A value built in code keeps the offset it was built with — as before.
        assertThat(ForgeMapper.toJson(period)).isEqualTo("{\"start\":\"2026-10-01T09:00:00+03:00\"}");
    }

    @Test
    void theSameInstantSetWithAnotherOffsetCountsAsChanged() {
        Period period = ForgeMapper.fromJson("{\"start\":\"2026-09-30T10:44:40+03:00\"}", Period.class);

        period.setStart(OffsetDateTime.parse("2026-09-30T09:44:40+02:00"));

        assertThat(ForgeMapper.toJson(period)).isEqualTo("{\"start\":\"2026-09-30T09:44:40+02:00\"}");
    }

    @Test
    void aValueCopiedToAnotherObjectTakesItsTextOnlyWhenTheTextIsCopiedToo() {
        Period read = ForgeMapper.fromJson("{\"start\":\"2026-09-30T10:44:40+03:00\"}", Period.class);
        OffsetDateTime start = read.getStart();

        Period valueOnly = new Period().setStart(start);
        Period withText = new Period().setStart(start);
        withText.setPrimitiveText("start", read.getPrimitiveText("start", start), start);

        assertThat(ForgeMapper.toJson(valueOnly)).isEqualTo("{\"start\":\"2026-09-30T07:44:40Z\"}");
        assertThat(ForgeMapper.toJson(withText)).isEqualTo("{\"start\":\"2026-09-30T10:44:40+03:00\"}");
    }

    @Test
    void anInstantKeepsItsTextToo() {
        // meta.lastUpdated and Bundle.timestamp are FHIR instants in the same Java type.
        String json = "{\"lastUpdated\":\"2026-09-30T10:44:40.000+03:00\"}";

        Meta meta = ForgeMapper.fromJson(json, Meta.class);

        assertThat(meta.getLastUpdated()).isEqualTo(OffsetDateTime.parse("2026-09-30T07:44:40Z"));
        assertThat(ForgeMapper.toJson(meta)).isEqualTo(json);
    }

    @Test
    void anOffsetSurvivesInsideABundleAndInAContainedResource() {
        String json = "{\"resourceType\":\"Bundle\",\"type\":\"history\","
                + "\"timestamp\":\"2026-10-02T11:15:30+03:00\","
                + "\"entry\":[{\"resource\":{\"resourceType\":\"Patient\","
                + "\"meta\":{\"versionId\":\"3\",\"lastUpdated\":\"2026-09-30T10:44:40+03:00\"},"
                + "\"contained\":[{\"resourceType\":\"Organization\","
                + "\"meta\":{\"lastUpdated\":\"2026-01-01T00:30:00+02:00\"}}]},"
                + "\"response\":{\"status\":\"200\",\"lastModified\":\"2026-09-30T10:44:40+03:00\"}}]}";

        Bundle.R5 bundle = (Bundle.R5) ForgeMapper.readResource(json);

        assertThat(bundle.getEntry().get(0).getResource().getMeta().getLastUpdated())
                .isEqualTo(OffsetDateTime.parse("2026-09-30T07:44:40Z"));
        assertThat(ForgeMapper.writeResource(bundle)).isEqualTo(json);
    }

    @ParameterizedTest
    @ValueSource(
            strings = {
                "2026-09-30T24:00:00+03:00",
                "2026-09-30 10:44:40+03:00",
                "2026-09-30T10:44:40 +03:00",
                "2026-09-30T10:44:40+25:00"
            })
    void stillRefusesWhatIsNotATimestamp(String text) {
        assertThatThrownBy(() -> ForgeMapper.instance().readValue("{\"start\":\"" + text + "\"}", Period.class))
                .isInstanceOf(DatabindException.class);
    }

    // ---- what is not covered ----

    @Test
    void aDateFieldStaysStrict() {
        // A LocalDate field is a full date or nothing. The few dates known only in part —
        // Patient.birthDate — are a FhirDate instead (FhirDateTest).
        assertThatThrownBy(() ->
                        ForgeMapper.instance().readValue("{\"url\":\"u\",\"valueDate\":\"1973-02\"}", Extension.class))
                .isInstanceOf(DatabindException.class);
        Extension full = ForgeMapper.fromJson("{\"url\":\"u\",\"valueDate\":\"1973-02-10\"}", Extension.class);
        assertThat(full.getValueDate()).hasToString("1973-02-10");
        assertThat(ForgeMapper.toJson(full)).isEqualTo("{\"url\":\"u\",\"valueDate\":\"1973-02-10\"}");
    }

    @Test
    void aListOfDateTimesIsWrittenBackAsItCame() {
        String json = "{\"event\":[\"2026-09-30T10:44:40+03:00\",\"2021-11-23\",\"2021-11-23T08:00:00Z\"]}";
        Timing timing = ForgeMapper.fromJson(json, Timing.class);

        assertThat(timing.getEvent())
                .containsExactly(
                        OffsetDateTime.parse("2026-09-30T07:44:40Z"),
                        OffsetDateTime.parse("2021-11-23T00:00:00Z"),
                        OffsetDateTime.parse("2021-11-23T08:00:00Z"));
        assertThat(ForgeMapper.toJson(timing)).isEqualTo(json);
    }

    @Test
    void aListOfDateTimesChangedAfterwardsIsWrittenAsFullTimestamps() {
        Timing timing = ForgeMapper.fromJson("{\"event\":[\"2021-11-23\"]}", Timing.class);

        timing.setEvent(new java.util.ArrayList<>(timing.getEvent()));
        timing.getEvent().add(OffsetDateTime.parse("2022-01-05T08:00:00Z"));

        assertThat(ForgeMapper.toJson(timing))
                .isEqualTo("{\"event\":[\"2021-11-23T00:00:00Z\",\"2022-01-05T08:00:00Z\"]}");
    }

    @Test
    void aListOfDateTimesStillRefusesWhatIsNotADateTime() {
        assertThatThrownBy(() -> ForgeMapper.instance().readValue("{\"event\":[\"yesterday\"]}", Timing.class))
                .isInstanceOf(DatabindException.class);
    }

    @Test
    void aMapperWithoutForgeModuleBehavesAsBefore() throws Exception {
        tools.jackson.databind.json.JsonMapper jackson3 = tools.jackson.databind.json.JsonMapper.builder()
                .disable(tools.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .build();

        // Reading a day-only dateTime still fails there...
        assertThatThrownBy(() -> jackson3.readValue("{\"start\":\"2021-11-23\"}", Period.class))
                .isInstanceOf(tools.jackson.core.JacksonException.class);
        // ...and an object read by ForgeMapper carries nothing new into its output: the kept text
        // is not a property, so that mapper writes the value, as it always did.
        Period day = ForgeMapper.fromJson("{\"start\":\"2021-11-23\"}", Period.class);
        assertThat(jackson3.readTree(jackson3.writeValueAsString(day)).propertyNames())
                .containsExactly("start");
        Period offset = ForgeMapper.fromJson("{\"start\":\"2026-09-30T10:44:40+03:00\"}", Period.class);
        assertThat(jackson3.readTree(jackson3.writeValueAsString(offset)).propertyNames())
                .containsExactly("start");
        assertThat(OffsetDateTime.parse(jackson3.readTree(jackson3.writeValueAsString(offset))
                        .get("start")
                        .asString()))
                .isEqualTo(OffsetDateTime.parse("2026-09-30T07:44:40Z"));
    }
}
