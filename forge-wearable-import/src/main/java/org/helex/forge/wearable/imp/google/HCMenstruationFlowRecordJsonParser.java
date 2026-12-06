package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;
import static org.helex.forge.wearable.imp.google.HCDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCMenstruationFlowRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code menstruationFlow} section — menstrual flow on one day (PHR.14). The HelexEMR app sends Health
 * Connect's integer constants by name.
 *
 * <pre>
 *   { "menstruationFlow": [
 *       { "time": "2026-10-03T08:00:00.000", "zoneOffset": "+03:00", "flow": "medium", "metadata": { … } }
 *   ] }
 * </pre>
 */
public final class HCMenstruationFlowRecordJsonParser implements WearableParser<HCMenstruationFlowRecord> {

    @Override
    public Stream<HCMenstruationFlowRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCMenstruationFlowRecordJsonParser::decode, "menstruationFlow");
    }

    static HCMenstruationFlowRecord decode(JsonNode n) {
        HCMenstruationFlowRecord r = fillInstant(new HCMenstruationFlowRecord(), n);
        r.setFlow(text(n, "flow"));
        return r;
    }
}
