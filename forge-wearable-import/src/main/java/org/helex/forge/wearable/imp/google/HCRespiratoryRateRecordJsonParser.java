package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCRespiratoryRateRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code respiratoryRate} section. The bare
 * numeric is breaths-per-minute (HC's implicit unit for respiratory rate).
 *
 * <pre>
 *   {
 *     "respiratoryRate": [
 *       { "time": "2024-01-15T22:00:00.000",
 *         "zoneOffset": "+02:00",
 *         "rate": 14.0,
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCRespiratoryRateRecordJsonParser implements WearableParser<HCRespiratoryRateRecord> {

    @Override
    public Stream<HCRespiratoryRateRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCRespiratoryRateRecordJsonParser::decode, "respiratoryRate");
    }

    static HCRespiratoryRateRecord decode(JsonNode n) {
        HCRespiratoryRateRecord r = fillInstant(new HCRespiratoryRateRecord(), n);
        r.setRate(decimal(n, "rate"));
        return r;
    }
}
