package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInterval;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCActiveCaloriesBurnedRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code activeCaloriesBurned} section —
 * energy burned through movement above resting metabolic rate, over an
 * interval. HC's {@code Energy} type is implicit kcal.
 *
 * <pre>
 *   {
 *     "activeCaloriesBurned": [
 *       { "startTime": "2024-01-15T08:00:00.000",
 *         "endTime":   "2024-01-15T08:30:00.000",
 *         "startZoneOffset": "+02:00",
 *         "endZoneOffset":   "+02:00",
 *         "energy": 87.5,
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCActiveCaloriesBurnedRecordJsonParser implements WearableParser<HCActiveCaloriesBurnedRecord> {

    @Override
    public Stream<HCActiveCaloriesBurnedRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCActiveCaloriesBurnedRecordJsonParser::decode, "activeCaloriesBurned");
    }

    static HCActiveCaloriesBurnedRecord decode(JsonNode n) {
        HCActiveCaloriesBurnedRecord r = fillInterval(new HCActiveCaloriesBurnedRecord(), n);
        r.setEnergy(decimal(n, "energy"));
        return r;
    }
}
