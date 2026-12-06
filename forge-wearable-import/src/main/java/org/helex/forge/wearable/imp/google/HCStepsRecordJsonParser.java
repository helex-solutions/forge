package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decodeMetadata;
import static org.helex.forge.wearable.imp.google.HCDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCStepsRecord;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect Toolbox export's {@code steps} section.
 *
 * <pre>
 *   {
 *     "steps": [
 *       { "startTime": "...", "endTime": "...",
 *         "startZoneOffset": "+02:00", "endZoneOffset": "+02:00",
 *         "count": 2143,
 *         "metadata": { ... } }
 *     ]
 *   }
 * </pre>
 *
 * <p>HC requires {@code count >= 1} (zero-step intervals are not represented).
 */
public final class HCStepsRecordJsonParser implements WearableParser<HCStepsRecord> {

    @Override
    public Stream<HCStepsRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCStepsRecordJsonParser::decode, "steps");
    }

    static HCStepsRecord decode(JsonNode n) {
        HCStepsRecord r = new HCStepsRecord();
        r.setStartTime(JsonStreamingHelpers.parseLocalDateTime(text(n, "startTime")));
        r.setEndTime(JsonStreamingHelpers.parseLocalDateTime(text(n, "endTime")));
        r.setStartZoneOffset(text(n, "startZoneOffset"));
        r.setEndZoneOffset(text(n, "endZoneOffset"));
        if (n.hasNonNull("count")) r.setCount(n.get("count").asInt(0));
        r.setMetadata(decodeMetadata(n.get("metadata")));
        return r;
    }
}
