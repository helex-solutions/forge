package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCBasalMetabolicRateRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code basalMetabolicRate} section. HC's
 * {@code Power} type for BMR is implicit kcal/day (or watts on some exporters
 * — surface bare numerics here, normalisation is the consumer's call).
 *
 * <pre>
 *   {
 *     "basalMetabolicRate": [
 *       { "time": "2024-01-15T07:00:00.000",
 *         "zoneOffset": "+02:00",
 *         "basalMetabolicRate": 1640,
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCBasalMetabolicRateRecordJsonParser implements WearableParser<HCBasalMetabolicRateRecord> {

    @Override
    public Stream<HCBasalMetabolicRateRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCBasalMetabolicRateRecordJsonParser::decode, "basalMetabolicRate");
    }

    static HCBasalMetabolicRateRecord decode(JsonNode n) {
        HCBasalMetabolicRateRecord r = fillInstant(new HCBasalMetabolicRateRecord(), n);
        r.setBasalMetabolicRate(decimal(n, "basalMetabolicRate"));
        return r;
    }
}
