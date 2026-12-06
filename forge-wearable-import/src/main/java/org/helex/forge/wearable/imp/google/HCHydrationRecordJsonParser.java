package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInterval;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCHydrationRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code hydration} section — fluid intake
 * over an interval. HC's {@code Volume} type is implicit litres.
 *
 * <pre>
 *   {
 *     "hydration": [
 *       { "startTime": "2024-01-15T08:00:00.000",
 *         "endTime":   "2024-01-15T08:00:00.000",
 *         "startZoneOffset": "+02:00",
 *         "endZoneOffset":   "+02:00",
 *         "volume": 0.25,
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCHydrationRecordJsonParser implements WearableParser<HCHydrationRecord> {

    @Override
    public Stream<HCHydrationRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCHydrationRecordJsonParser::decode, "hydration");
    }

    static HCHydrationRecord decode(JsonNode n) {
        HCHydrationRecord r = fillInterval(new HCHydrationRecord(), n);
        r.setVolume(decimal(n, "volume"));
        return r;
    }
}
