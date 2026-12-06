package org.helex.forge.wearable.imp.polar;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.stream.Stream;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import org.helex.forge.wearable.polar.PolarExercise;
import tools.jackson.databind.JsonNode;

/**
 * Parser for a Polar Flow export {@code training-session_*.json} file (one
 * recorded workout). Maps the session summary onto {@link PolarExercise} so
 * historical workouts — which the AccessLink API can't backfill — flow through
 * the same model as API-pulled exercises. The dense per-exercise sample streams
 * (under {@code exercises[].samples}) are not emitted here yet; the summary is
 * what the review needs.
 */
public final class PolarTrainingSessionExportJsonParser implements WearableParser<PolarExercise> {

    @Override
    public Stream<PolarExercise> parse(InputStream input) throws IOException {
        JsonNode s = JsonStreamingHelpers.readWhole(input);
        // The session envelope has a nested identifier + a top-level startTime/stopTime.
        JsonNode idNode = s.get("identifier");
        if (idNode == null && !s.hasNonNull("startTime")) return Stream.empty();

        PolarExercise e = new PolarExercise();
        e.setId(idNode != null ? text(idNode, "id") : null);
        e.setUploadTime(JsonStreamingHelpers.parseOffsetDateTime(text(s, "created")));
        e.setDevice(childText(s, "product", "modelName"));
        e.setDeviceId(text(s, "deviceId"));

        Integer offsetMin = s.hasNonNull("timezoneOffsetMinutes")
                ? s.get("timezoneOffsetMinutes").asInt(0)
                : null;
        e.setStartTimeUtcOffset(offsetMin);
        e.setStartTime(offsetDateTime(text(s, "startTime"), offsetMin));

        if (s.hasNonNull("durationMillis")) {
            e.setDuration(Duration.ofMillis(s.get("durationMillis").asLong(0L)).toString());
        }
        if (s.hasNonNull("calories")) e.setCalories(s.get("calories").asInt(0));
        if (s.hasNonNull("hrAvg")) e.setHeartRateAverage(s.get("hrAvg").asInt(0));
        if (s.hasNonNull("hrMax")) e.setHeartRateMaximum(s.get("hrMax").asInt(0));
        e.setSport(childText(s, "sport", "id"));

        JsonNode load = s.get("trainingLoadReport");
        if (load != null && load.hasNonNull("cardioLoad")) e.setTrainingLoad(toDecimal(load.get("cardioLoad")));

        if (s.hasNonNull("fatPercentage"))
            e.setFatPercentage(s.get("fatPercentage").asInt(0));
        if (s.hasNonNull("carboPercentage"))
            e.setCarbohydratePercentage(s.get("carboPercentage").asInt(0));
        if (s.hasNonNull("proteinPercentage"))
            e.setProteinPercentage(s.get("proteinPercentage").asInt(0));

        JsonNode exercises = s.get("exercises");
        if (exercises != null && exercises.isArray() && !exercises.isEmpty()) {
            e.setHasRoute(exercises.get(0).has("routes")
                    && !exercises.get(0).get("routes").isEmpty());
        }
        return Stream.of(e);
    }

    private static OffsetDateTime offsetDateTime(String localDateTime, Integer offsetMinutes) {
        if (localDateTime == null || localDateTime.isBlank()) return null;
        ZoneOffset offset = offsetMinutes == null ? ZoneOffset.UTC : ZoneOffset.ofTotalSeconds(offsetMinutes * 60);
        return LocalDateTime.parse(localDateTime).atOffset(offset);
    }

    private static String childText(JsonNode n, String child, String field) {
        JsonNode c = n.get(child);
        return c == null || c.isNull() ? null : text(c, field);
    }

    private static String text(JsonNode n, String f) {
        JsonNode v = n.get(f);
        return v == null || v.isNull() ? null : v.asString("");
    }

    private static BigDecimal toDecimal(JsonNode v) {
        return v.isBigDecimal() ? v.decimalValue() : new BigDecimal(v.asString(""));
    }
}
