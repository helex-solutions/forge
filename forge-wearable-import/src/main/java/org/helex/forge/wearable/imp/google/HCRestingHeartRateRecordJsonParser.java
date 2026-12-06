package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;
import static org.helex.forge.wearable.imp.google.HCDecoders.integer;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCRestingHeartRateRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code restingHeartRate} section. Resting HR
 * is a daily-aggregate spot value (one record per day on most exporters).
 *
 * <pre>
 *   {
 *     "restingHeartRate": [
 *       { "time": "2024-01-15T07:00:00.000",
 *         "zoneOffset": "+02:00",
 *         "beatsPerMinute": 62,
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCRestingHeartRateRecordJsonParser implements WearableParser<HCRestingHeartRateRecord> {

    @Override
    public Stream<HCRestingHeartRateRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCRestingHeartRateRecordJsonParser::decode, "restingHeartRate");
    }

    static HCRestingHeartRateRecord decode(JsonNode n) {
        HCRestingHeartRateRecord r = fillInstant(new HCRestingHeartRateRecord(), n);
        r.setBeatsPerMinute(integer(n, "beatsPerMinute"));
        return r;
    }
}
