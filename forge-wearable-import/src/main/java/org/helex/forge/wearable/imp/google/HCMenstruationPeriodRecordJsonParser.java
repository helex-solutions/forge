package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInterval;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCMenstruationPeriodRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code menstruationPeriod} section — a menstrual period, start to end (PHR.14). The HelexEMR app sends Health
 * Connect's integer constants by name.
 *
 * <pre>
 *   { "menstruationPeriod": [
 *       { "startTime": "2026-10-03T00:00:00.000", "endTime": "2026-10-07T23:59:00.000", "startZoneOffset": "+03:00", "metadata": { … } }
 *   ] }
 * </pre>
 */
public final class HCMenstruationPeriodRecordJsonParser implements WearableParser<HCMenstruationPeriodRecord> {

    @Override
    public Stream<HCMenstruationPeriodRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCMenstruationPeriodRecordJsonParser::decode, "menstruationPeriod");
    }

    static HCMenstruationPeriodRecord decode(JsonNode n) {
        HCMenstruationPeriodRecord r = fillInterval(new HCMenstruationPeriodRecord(), n);
        return r;
    }
}
