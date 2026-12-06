package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInterval;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCDistanceRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code distance} section. HC's distance type
 * is {@code Length} stored as metres (the bare numeric is metres).
 *
 * <pre>
 *   {
 *     "distance": [
 *       { "startTime": "2024-01-15T08:00:00.000",
 *         "endTime":   "2024-01-15T08:30:00.000",
 *         "startZoneOffset": "+02:00",
 *         "endZoneOffset":   "+02:00",
 *         "distance": 1456.7,
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCDistanceRecordJsonParser implements WearableParser<HCDistanceRecord> {

    @Override
    public Stream<HCDistanceRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCDistanceRecordJsonParser::decode, "distance");
    }

    static HCDistanceRecord decode(JsonNode n) {
        HCDistanceRecord r = fillInterval(new HCDistanceRecord(), n);
        r.setDistance(decimal(n, "distance"));
        return r;
    }
}
