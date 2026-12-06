package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInterval;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCTotalCaloriesBurnedRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code totalCaloriesBurned} section —
 * total energy expenditure (active + basal) over an interval. HC's
 * {@code Energy} type is implicit kcal.
 *
 * <pre>
 *   {
 *     "totalCaloriesBurned": [
 *       { "startTime": "2024-01-15T08:00:00.000",
 *         "endTime":   "2024-01-15T08:30:00.000",
 *         "startZoneOffset": "+02:00",
 *         "endZoneOffset":   "+02:00",
 *         "energy": 142.0,
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCTotalCaloriesBurnedRecordJsonParser implements WearableParser<HCTotalCaloriesBurnedRecord> {

    @Override
    public Stream<HCTotalCaloriesBurnedRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCTotalCaloriesBurnedRecordJsonParser::decode, "totalCaloriesBurned");
    }

    static HCTotalCaloriesBurnedRecord decode(JsonNode n) {
        HCTotalCaloriesBurnedRecord r = fillInterval(new HCTotalCaloriesBurnedRecord(), n);
        r.setEnergy(decimal(n, "energy"));
        return r;
    }
}
