package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCHeightRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code height} section. HC's height type is
 * {@code Length} stored in metres; the parser surfaces the bare numeric.
 *
 * <pre>
 *   {
 *     "height": [
 *       { "time": "2024-01-15T07:30:00.000",
 *         "zoneOffset": "+02:00",
 *         "height": 1.78,
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCHeightRecordJsonParser implements WearableParser<HCHeightRecord> {

    @Override
    public Stream<HCHeightRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCHeightRecordJsonParser::decode, "height");
    }

    static HCHeightRecord decode(JsonNode n) {
        HCHeightRecord r = fillInstant(new HCHeightRecord(), n);
        r.setHeight(decimal(n, "height"));
        return r;
    }
}
