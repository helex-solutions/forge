package org.helex.forge.wearable.imp.samsung;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.decimal;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.fillEnvelope;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.imp.WearableParser;
import org.helex.forge.wearable.samsung.SHHeartRateRecord;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Samsung Health Data SDK export's {@code heartRate} section.
 *
 * <p>Each record is a single instantaneous-or-aggregated bpm reading with
 * optional min/max bounds (when the source aggregates over a window) and a
 * coded {@code measurementContext} qualifier (manual, exercise, sleep, …).
 *
 * <pre>
 *   {
 *     "heartRate": [
 *       { "uid": "…",
 *         "startTime": "2024-01-15T08:00:00.000+02:00",
 *         "endTime":   "2024-01-15T08:00:00.000+02:00",
 *         "zoneOffset": "+02:00",
 *         "beatsPerMinute": 72,
 *         "min": 70, "max": 75,
 *         "measurementContext": "resting",
 *         "device": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class SHHeartRateRecordJsonParser implements WearableParser<SHHeartRateRecord> {

    @Override
    public Stream<SHHeartRateRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, SHHeartRateRecordJsonParser::decode, "heartRate");
    }

    static SHHeartRateRecord decode(JsonNode n) {
        SHHeartRateRecord r = fillEnvelope(new SHHeartRateRecord(), n);
        r.setBeatsPerMinute(decimal(n, "beatsPerMinute"));
        r.setMin(decimal(n, "min"));
        r.setMax(decimal(n, "max"));
        r.setMeasurementContext(text(n, "measurementContext"));
        return r;
    }
}
