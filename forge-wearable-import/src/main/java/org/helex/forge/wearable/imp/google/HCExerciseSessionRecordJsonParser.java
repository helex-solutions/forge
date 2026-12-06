package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.parseLocalDateTime;
import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInterval;
import static org.helex.forge.wearable.imp.google.HCDecoders.integer;
import static org.helex.forge.wearable.imp.google.HCDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCExerciseSessionRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code exerciseSession} section — the
 * top-level workout record. Each session bounds the workout interval and
 * carries optional inlined {@code segments} (sub-intervals with a typed
 * activity, e.g. running → walking → running) and {@code laps} (split
 * timestamps with optional length-meters).
 *
 * <pre>
 *   {
 *     "exerciseSession": [
 *       { "startTime": "2024-01-15T06:00:00.000",
 *         "endTime":   "2024-01-15T06:32:30.000",
 *         "startZoneOffset": "+02:00",
 *         "endZoneOffset":   "+02:00",
 *         "exerciseType": "running",
 *         "title": "Morning run",
 *         "notes": "Felt great.",
 *         "totalDistance": 6200.0, "totalActiveCalories": 410.0,
 *         "heartRateAverage": 142, "heartRateMinimum": 96, "heartRateMaximum": 171,
 *         "segments": [
 *           { "startTime": "2024-01-15T06:00:00.000",
 *             "endTime":   "2024-01-15T06:15:00.000",
 *             "segmentType": "running", "repetitions": 0 }
 *         ],
 *         "laps": [
 *           { "startTime": "2024-01-15T06:00:00.000",
 *             "endTime":   "2024-01-15T06:08:00.000",
 *             "length": 1000 }
 *         ],
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCExerciseSessionRecordJsonParser implements WearableParser<HCExerciseSessionRecord> {

    @Override
    public Stream<HCExerciseSessionRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCExerciseSessionRecordJsonParser::decode, "exerciseSession");
    }

    static HCExerciseSessionRecord decode(JsonNode n) {
        HCExerciseSessionRecord r = fillInterval(new HCExerciseSessionRecord(), n);
        r.setExerciseType(text(n, "exerciseType"));
        r.setTitle(text(n, "title"));
        r.setNotes(text(n, "notes"));
        // Totals the sending app summed from the records inside the session (PHR.09).
        r.setTotalDistance(decimal(n, "totalDistance"));
        r.setTotalActiveCalories(decimal(n, "totalActiveCalories"));
        r.setHeartRateAverage(decimal(n, "heartRateAverage"));
        r.setHeartRateMinimum(decimal(n, "heartRateMinimum"));
        r.setHeartRateMaximum(decimal(n, "heartRateMaximum"));

        JsonNode segments = n.get("segments");
        if (segments != null && segments.isArray()) {
            List<HCExerciseSessionRecord.Segments> out = new ArrayList<>(segments.size());
            for (JsonNode s : segments) {
                HCExerciseSessionRecord.Segments seg = new HCExerciseSessionRecord.Segments();
                seg.setStartTime(parseLocalDateTime(text(s, "startTime")));
                seg.setEndTime(parseLocalDateTime(text(s, "endTime")));
                seg.setSegmentType(text(s, "segmentType"));
                seg.setRepetitions(integer(s, "repetitions"));
                out.add(seg);
            }
            r.setSegments(out);
        }

        JsonNode laps = n.get("laps");
        if (laps != null && laps.isArray()) {
            List<HCExerciseSessionRecord.Laps> out = new ArrayList<>(laps.size());
            for (JsonNode l : laps) {
                HCExerciseSessionRecord.Laps lap = new HCExerciseSessionRecord.Laps();
                lap.setStartTime(parseLocalDateTime(text(l, "startTime")));
                lap.setEndTime(parseLocalDateTime(text(l, "endTime")));
                lap.setLength(decimal(l, "length"));
                out.add(lap);
            }
            r.setLaps(out);
        }
        return r;
    }
}
