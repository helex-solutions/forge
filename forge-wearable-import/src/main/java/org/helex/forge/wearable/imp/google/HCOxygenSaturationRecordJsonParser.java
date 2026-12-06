package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCOxygenSaturationRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code oxygenSaturation} section (SpO₂).
 * The bare numeric is a percentage (0–100); HC's {@code Percentage} type has
 * an implicit unit.
 *
 * <pre>
 *   {
 *     "oxygenSaturation": [
 *       { "time": "2024-01-15T22:00:00.000",
 *         "zoneOffset": "+02:00",
 *         "percentage": 97.0,
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCOxygenSaturationRecordJsonParser implements WearableParser<HCOxygenSaturationRecord> {

    @Override
    public Stream<HCOxygenSaturationRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCOxygenSaturationRecordJsonParser::decode, "oxygenSaturation");
    }

    static HCOxygenSaturationRecord decode(JsonNode n) {
        HCOxygenSaturationRecord r = fillInstant(new HCOxygenSaturationRecord(), n);
        r.setPercentage(decimal(n, "percentage"));
        return r;
    }
}
