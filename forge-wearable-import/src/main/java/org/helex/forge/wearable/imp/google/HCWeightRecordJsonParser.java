package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decodeMetadata;
import static org.helex.forge.wearable.imp.google.HCDecoders.decodeQuantity;
import static org.helex.forge.wearable.imp.google.HCDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCWeightRecord;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect Toolbox export's {@code weight} section —
 * a top-level field whose value is an array of weight records:
 *
 * <pre>
 *   {
 *     "weight": [
 *       { "time": "2024-01-15T07:30:00.000",
 *         "zoneOffset": "+02:00",
 *         "weight": { "value": 78.5, "unit": "kg" },
 *         "metadata": { ... } }
 *     ]
 *   }
 * </pre>
 *
 * <p>HC's typed-value class for mass uses kilograms internally; if the
 * exporter omits the {@code unit} child, the parser fills in {@code "kg"} as
 * the implicit default.
 */
public final class HCWeightRecordJsonParser implements WearableParser<HCWeightRecord> {

    @Override
    public Stream<HCWeightRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCWeightRecordJsonParser::decode, "weight");
    }

    static HCWeightRecord decode(JsonNode n) {
        HCWeightRecord r = new HCWeightRecord();
        r.setTime(JsonStreamingHelpers.parseLocalDateTime(text(n, "time")));
        r.setZoneOffset(text(n, "zoneOffset"));
        r.setMetadata(decodeMetadata(n.get("metadata")));
        r.setWeight(decodeQuantity(n.get("weight"), "kg"));
        return r;
    }
}
