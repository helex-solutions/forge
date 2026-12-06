package org.helex.forge.wearable.imp.samsung;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.decimal;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.fillEnvelope;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.integer;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.imp.WearableParser;
import org.helex.forge.wearable.samsung.SHExerciseSession;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Samsung Health Data SDK export's {@code exerciseSession}
 * section — the top-level workout record produced by Galaxy Watch / Samsung
 * Health "Start exercise". Each session bounds the workout interval and
 * carries summary aggregates (active duration, distance, calories, mean /
 * min / max heart rate, max speed).
 *
 * <pre>
 *   {
 *     "exerciseSession": [
 *       { "uid": "…",
 *         "startTime": "2024-01-15T06:00:00.000+02:00",
 *         "endTime":   "2024-01-15T06:32:30.000+02:00",
 *         "zoneOffset": "+02:00",
 *         "exerciseType": "running",
 *         "activeDurationSeconds": 1830,
 *         "totalDurationSeconds":  1950,
 *         "distanceMeters": 5200,
 *         "energyKcal":     312,
 *         "steps":          5420,
 *         "meanHeartRateBpm": 152,
 *         "minHeartRateBpm":  102,
 *         "maxHeartRateBpm":  178,
 *         "maxSpeedMetersPerSec": 4.2 }
 *     ]
 *   }
 * </pre>
 */
public final class SHExerciseSessionJsonParser implements WearableParser<SHExerciseSession> {

    @Override
    public Stream<SHExerciseSession> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, SHExerciseSessionJsonParser::decode, "exerciseSession");
    }

    static SHExerciseSession decode(JsonNode n) {
        SHExerciseSession r = fillEnvelope(new SHExerciseSession(), n);
        r.setExerciseType(text(n, "exerciseType"));
        r.setActiveDurationSeconds(integer(n, "activeDurationSeconds"));
        r.setTotalDurationSeconds(integer(n, "totalDurationSeconds"));
        r.setDistanceMeters(decimal(n, "distanceMeters"));
        r.setEnergyKcal(decimal(n, "energyKcal"));
        r.setSteps(integer(n, "steps"));
        r.setMeanHeartRateBpm(decimal(n, "meanHeartRateBpm"));
        r.setMinHeartRateBpm(decimal(n, "minHeartRateBpm"));
        r.setMaxHeartRateBpm(decimal(n, "maxHeartRateBpm"));
        r.setMaxSpeedMetersPerSec(decimal(n, "maxSpeedMetersPerSec"));
        return r;
    }
}
