package org.helex.forge.wearable.imp.polar;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import org.helex.forge.wearable.polar.PolarExercise;
import org.helex.forge.wearable.polar.PolarSampleSet;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Polar training-day envelope that the Polar connector composes
 * from the AccessLink API and POSTs to {@code /api/wear/uploads} as
 * {@code application/polar+json}:
 *
 * <pre>
 *   {
 *     "polar-user-id": "12345678",
 *     "exercises": [
 *       {
 *         "summary": { ...GET /v3/exercises/{id}... },
 *         "samples": [ { "recording-rate": 1, "sample-type": "0", "data": "120,123,..." } ]
 *       }
 *     ]
 *   }
 * </pre>
 *
 * <p>Each exercise yields one {@link PolarExercise} (summary) plus one
 * {@link PolarSampleSet} per signal run — a heterogeneous {@code Object} stream,
 * matching the Apple parser's shape. The wear module derives the
 * {@code resource_type} partition from each POJO's simple class name, so the two
 * types land in the {@code PolarExercise} and {@code PolarSampleSet} partitions
 * respectively.
 *
 * <p>The day payload is small — samples arrive already run-packed as a single
 * comma-delimited string — so this parser reads the whole tree rather than
 * streaming; there is no gigabyte-scale hot path here (unlike Apple exports).
 */
public final class PolarTrainingJsonParser implements WearableParser<Object> {

    /** Polar AccessLink sample-type code → (canonical name, unit). */
    private static final Map<String, String[]> SAMPLE_TYPES = Map.ofEntries(
            Map.entry("0", new String[] {"HEART_RATE", "bpm"}),
            Map.entry("1", new String[] {"SPEED", "km/h"}),
            Map.entry("2", new String[] {"CADENCE", "rpm"}),
            Map.entry("3", new String[] {"ALTITUDE", "m"}),
            Map.entry("4", new String[] {"POWER", "W"}),
            Map.entry("5", new String[] {"POWER_PEDALING_INDEX", "%"}),
            Map.entry("6", new String[] {"POWER_LEFT_RIGHT_BALANCE", "%"}),
            Map.entry("7", new String[] {"AIR_PRESSURE", "hpa"}),
            Map.entry("8", new String[] {"RUNNING_CADENCE", "spm"}),
            Map.entry("9", new String[] {"TEMPERATURE", "C"}),
            Map.entry("10", new String[] {"DISTANCE", "m"}),
            Map.entry("11", new String[] {"RR_INTERVAL", "ms"}));

    @Override
    public Stream<Object> parse(InputStream input) throws IOException {
        JsonNode root = JsonStreamingHelpers.readWhole(input);
        JsonNode exercises = root.get("exercises");
        if (exercises == null || !exercises.isArray()) {
            return Stream.empty();
        }
        List<Object> out = new ArrayList<>();
        for (JsonNode ex : exercises) {
            JsonNode summary = ex.get("summary");
            PolarExercise exercise = decodeExercise(summary);
            if (exercise != null) out.add(exercise);

            OffsetDateTime origin = exercise == null ? null : exercise.getStartTime();
            String exerciseId = exercise == null ? null : exercise.getId();
            JsonNode samples = ex.get("samples");
            if (samples != null && samples.isArray()) {
                for (JsonNode s : samples) {
                    PolarSampleSet set = decodeSampleSet(s, exerciseId, origin);
                    if (set != null) out.add(set);
                }
            }
        }
        return out.stream();
    }

    static PolarExercise decodeExercise(JsonNode s) {
        if (s == null || s.isNull()) return null;
        PolarExercise e = new PolarExercise();
        e.setId(text(s, "id"));
        e.setUploadTime(JsonStreamingHelpers.parseOffsetDateTime(text(s, "upload-time")));
        e.setPolarUser(text(s, "polar-user"));
        if (s.hasNonNull("transaction-id"))
            e.setTransactionId(s.get("transaction-id").asLong(0L));
        e.setDevice(text(s, "device"));
        e.setDeviceId(text(s, "device-id"));

        Integer offsetMin = s.hasNonNull("start-time-utc-offset")
                ? s.get("start-time-utc-offset").asInt(0)
                : null;
        e.setStartTimeUtcOffset(offsetMin);
        e.setStartTime(offsetDateTime(text(s, "start-time"), offsetMin));

        e.setDuration(text(s, "duration"));
        if (s.hasNonNull("calories")) e.setCalories(s.get("calories").asInt(0));
        if (s.hasNonNull("distance")) e.setDistance(toDecimal(s.get("distance")));

        JsonNode hr = s.get("heart-rate");
        if (hr != null && !hr.isNull()) {
            if (hr.hasNonNull("average"))
                e.setHeartRateAverage(hr.get("average").asInt(0));
            if (hr.hasNonNull("maximum"))
                e.setHeartRateMaximum(hr.get("maximum").asInt(0));
        }

        if (s.hasNonNull("training-load")) e.setTrainingLoad(toDecimal(s.get("training-load")));
        e.setSport(text(s, "sport"));
        e.setDetailedSportInfo(text(s, "detailed-sport-info"));
        if (s.hasNonNull("has-route")) e.setHasRoute(s.get("has-route").asBoolean(false));
        if (s.hasNonNull("fat-percentage"))
            e.setFatPercentage(s.get("fat-percentage").asInt(0));
        if (s.hasNonNull("carbohydrate-percentage"))
            e.setCarbohydratePercentage(s.get("carbohydrate-percentage").asInt(0));
        if (s.hasNonNull("protein-percentage"))
            e.setProteinPercentage(s.get("protein-percentage").asInt(0));
        if (s.hasNonNull("running-index"))
            e.setRunningIndex(s.get("running-index").asInt(0));
        return e;
    }

    static PolarSampleSet decodeSampleSet(JsonNode s, String exerciseId, OffsetDateTime origin) {
        if (s == null || s.isNull()) return null;
        String code = text(s, "sample-type");
        PolarSampleSet set = new PolarSampleSet();
        set.setExerciseId(exerciseId);
        set.setSampleTypeCode(code);
        String[] meta = code == null ? null : SAMPLE_TYPES.get(code);
        set.setSampleType(meta == null ? code : meta[0]);
        set.setUnit(meta == null ? null : meta[1]);
        if (s.hasNonNull("recording-rate"))
            set.setRecordingRate(s.get("recording-rate").asInt(0));
        set.setStartTime(origin);
        set.setValues(parseData(text(s, "data")));
        return set;
    }

    /** Split Polar's comma-delimited sample run into decimals; blank/"null" tokens become null entries. */
    static List<BigDecimal> parseData(String data) {
        if (data == null || data.isBlank()) return List.of();
        String[] tokens = data.split(",");
        List<BigDecimal> out = new ArrayList<>(tokens.length);
        for (String tok : tokens) {
            String t = tok.trim();
            if (t.isEmpty() || "null".equalsIgnoreCase(t)) {
                out.add(null);
            } else {
                out.add(new BigDecimal(t));
            }
        }
        return out;
    }

    /** Combine Polar's zone-less local start-time with its minute offset into an OffsetDateTime. */
    private static OffsetDateTime offsetDateTime(String localDateTime, Integer offsetMinutes) {
        if (localDateTime == null || localDateTime.isBlank()) return null;
        ZoneOffset offset = offsetMinutes == null ? ZoneOffset.UTC : ZoneOffset.ofTotalSeconds(offsetMinutes * 60);
        return LocalDateTime.parse(localDateTime).atOffset(offset);
    }

    private static String text(JsonNode n, String f) {
        JsonNode v = n.get(f);
        return v == null || v.isNull() ? null : v.asString("");
    }

    private static BigDecimal toDecimal(JsonNode v) {
        if (v.isBigDecimal()) return v.decimalValue();
        return new BigDecimal(v.asString(""));
    }
}
