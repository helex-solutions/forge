package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decodeMetadata;
import static org.helex.forge.wearable.imp.google.HCDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCHeartRateRecord;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect Toolbox export's {@code heartRate} section —
 * the canonical example of HC's {@code SeriesRecord<Sample>} pattern. Each
 * record covers an interval and carries an inline {@code samples} array of
 * timestamp + bpm pairs.
 *
 * <pre>
 *   {
 *     "heartRate": [
 *       { "startTime": "...", "endTime": "...",
 *         "startZoneOffset": "+02:00", "endZoneOffset": "+02:00",
 *         "samples": [
 *           { "time": "2024-01-15T08:00:00.000", "beatsPerMinute": 72 },
 *           { "time": "2024-01-15T08:00:01.000", "beatsPerMinute": 73 },
 *           ...
 *         ],
 *         "metadata": { ... } }
 *     ]
 *   }
 * </pre>
 *
 * <p>Records themselves are streamed lazily; within a record the
 * {@code samples} list is materialised in full. This is consistent with HC's
 * own SeriesRecord semantics — a single record bounds the interval, so the
 * sample count is naturally bounded by interval-length × sampling-rate.
 */
public final class HCHeartRateRecordJsonParser implements WearableParser<HCHeartRateRecord> {

    @Override
    public Stream<HCHeartRateRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCHeartRateRecordJsonParser::decode, "heartRate");
    }

    static HCHeartRateRecord decode(JsonNode n) {
        HCHeartRateRecord r = new HCHeartRateRecord();
        r.setStartTime(JsonStreamingHelpers.parseLocalDateTime(text(n, "startTime")));
        r.setEndTime(JsonStreamingHelpers.parseLocalDateTime(text(n, "endTime")));
        r.setStartZoneOffset(text(n, "startZoneOffset"));
        r.setEndZoneOffset(text(n, "endZoneOffset"));
        r.setMetadata(decodeMetadata(n.get("metadata")));

        JsonNode samples = n.get("samples");
        if (samples != null && samples.isArray()) {
            List<HCHeartRateRecord.Samples> out = new ArrayList<>(samples.size());
            for (JsonNode s : samples) {
                HCHeartRateRecord.Samples sa = new HCHeartRateRecord.Samples();
                sa.setTime(JsonStreamingHelpers.parseLocalDateTime(text(s, "time")));
                if (s.hasNonNull("beatsPerMinute"))
                    sa.setBeatsPerMinute(s.get("beatsPerMinute").asInt(0));
                out.add(sa);
            }
            r.setSamples(out);
        }
        return r;
    }
}
