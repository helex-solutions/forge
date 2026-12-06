package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;
import static org.helex.forge.wearable.imp.google.HCDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCOvulationTestRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code ovulationTest} section — an ovulation (LH) test result (PHR.14). The HelexEMR app sends Health
 * Connect's integer constants by name.
 *
 * <pre>
 *   { "ovulationTest": [
 *       { "time": "2026-10-16T07:30:00.000", "zoneOffset": "+03:00", "result": "positive", "metadata": { … } }
 *   ] }
 * </pre>
 */
public final class HCOvulationTestRecordJsonParser implements WearableParser<HCOvulationTestRecord> {

    @Override
    public Stream<HCOvulationTestRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCOvulationTestRecordJsonParser::decode, "ovulationTest");
    }

    static HCOvulationTestRecord decode(JsonNode n) {
        HCOvulationTestRecord r = fillInstant(new HCOvulationTestRecord(), n);
        r.setResult(text(n, "result"));
        return r;
    }
}
