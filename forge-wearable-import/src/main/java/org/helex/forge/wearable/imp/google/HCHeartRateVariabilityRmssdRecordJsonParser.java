package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCHeartRateVariabilityRmssdRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code heartRateVariabilityRmssd} section —
 * RMSSD (root-mean-square of successive differences) in milliseconds, the
 * canonical short-term HRV metric.
 *
 * <pre>
 *   {
 *     "heartRateVariabilityRmssd": [
 *       { "time": "2024-01-15T07:00:00.000",
 *         "zoneOffset": "+02:00",
 *         "heartRateVariabilityMillis": 38.2,
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCHeartRateVariabilityRmssdRecordJsonParser
        implements WearableParser<HCHeartRateVariabilityRmssdRecord> {

    @Override
    public Stream<HCHeartRateVariabilityRmssdRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(
                input, HCHeartRateVariabilityRmssdRecordJsonParser::decode, "heartRateVariabilityRmssd");
    }

    static HCHeartRateVariabilityRmssdRecord decode(JsonNode n) {
        HCHeartRateVariabilityRmssdRecord r = fillInstant(new HCHeartRateVariabilityRmssdRecord(), n);
        r.setHeartRateVariabilityMillis(decimal(n, "heartRateVariabilityMillis"));
        return r;
    }
}
