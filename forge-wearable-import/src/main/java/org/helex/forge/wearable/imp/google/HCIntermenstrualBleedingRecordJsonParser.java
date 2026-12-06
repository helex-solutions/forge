package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInstant;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCIntermenstrualBleedingRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code intermenstrualBleeding} section — spotting between periods (PHR.14). The HelexEMR app sends Health
 * Connect's integer constants by name.
 *
 * <pre>
 *   { "intermenstrualBleeding": [
 *       { "time": "2026-10-15T09:00:00.000", "zoneOffset": "+03:00", "metadata": { … } }
 *   ] }
 * </pre>
 */
public final class HCIntermenstrualBleedingRecordJsonParser implements WearableParser<HCIntermenstrualBleedingRecord> {

    @Override
    public Stream<HCIntermenstrualBleedingRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCIntermenstrualBleedingRecordJsonParser::decode, "intermenstrualBleeding");
    }

    static HCIntermenstrualBleedingRecord decode(JsonNode n) {
        HCIntermenstrualBleedingRecord r = fillInstant(new HCIntermenstrualBleedingRecord(), n);
        return r;
    }
}
