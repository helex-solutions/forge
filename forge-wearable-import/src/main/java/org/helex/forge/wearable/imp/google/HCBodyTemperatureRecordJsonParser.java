package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decodeQuantity;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;
import static org.helex.forge.wearable.imp.google.HCDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCBodyTemperatureRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code bodyTemperature} section. HC's
 * {@code Temperature} type carries explicit units ({@code degC} / {@code degF});
 * the implicit default is {@code degC}.
 *
 * <pre>
 *   {
 *     "bodyTemperature": [
 *       { "time": "2024-01-15T08:00:00.000",
 *         "zoneOffset": "+02:00",
 *         "temperature": { "value": 36.7, "unit": "degC" },
 *         "measurementLocation": "forehead",
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCBodyTemperatureRecordJsonParser implements WearableParser<HCBodyTemperatureRecord> {

    @Override
    public Stream<HCBodyTemperatureRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCBodyTemperatureRecordJsonParser::decode, "bodyTemperature");
    }

    static HCBodyTemperatureRecord decode(JsonNode n) {
        HCBodyTemperatureRecord r = fillInstant(new HCBodyTemperatureRecord(), n);
        r.setTemperature(decodeQuantity(n.get("temperature"), "degC"));
        r.setMeasurementLocation(text(n, "measurementLocation"));
        return r;
    }
}
