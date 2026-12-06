package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decimal;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;
import static org.helex.forge.wearable.imp.google.HCDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCVo2MaxRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code vo2Max} section. VO₂ max is reported
 * in {@code mL/(kg·min)}; HC's measurementMethod enum carries the test type
 * (heart-rate ratio, treadmill, walk, run, …).
 *
 * <pre>
 *   {
 *     "vo2Max": [
 *       { "time": "2024-01-15T08:30:00.000",
 *         "zoneOffset": "+02:00",
 *         "vo2MillilitersPerMinuteKilogram": 42.6,
 *         "measurementMethod": "heart-rate-ratio",
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 */
public final class HCVo2MaxRecordJsonParser implements WearableParser<HCVo2MaxRecord> {

    @Override
    public Stream<HCVo2MaxRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCVo2MaxRecordJsonParser::decode, "vo2Max");
    }

    static HCVo2MaxRecord decode(JsonNode n) {
        HCVo2MaxRecord r = fillInstant(new HCVo2MaxRecord(), n);
        r.setVo2MillilitersPerMinuteKilogram(decimal(n, "vo2MillilitersPerMinuteKilogram"));
        r.setMeasurementMethod(text(n, "measurementMethod"));
        return r;
    }
}
