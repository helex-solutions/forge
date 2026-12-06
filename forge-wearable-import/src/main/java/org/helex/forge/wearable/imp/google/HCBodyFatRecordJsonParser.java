package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCBodyFatRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code bodyFat} section. Body-fat is a
 * percentage spot-measurement; the value is bare numeric (HC's
 * {@code Percentage} type — implicit unit).
 *
 * <pre>
 *   {
 *     "bodyFat": [
 *       { "time": "2024-01-15T07:30:00.000",
 *         "zoneOffset": "+02:00",
 *         "percentage": 22.5,
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCBodyFatRecordJsonParser implements WearableParser<HCBodyFatRecord> {

    @Override
    public Stream<HCBodyFatRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCBodyFatRecordJsonParser::decode, "bodyFat");
    }

    static HCBodyFatRecord decode(JsonNode n) {
        HCBodyFatRecord r = fillInstant(new HCBodyFatRecord(), n);
        r.setPercentage(decimal(n, "percentage"));
        return r;
    }
}
