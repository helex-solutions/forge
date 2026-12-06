package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.parseLocalDateTime;
import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.fillInterval;
import static org.helex.forge.wearable.imp.google.HCDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCSleepSessionRecord;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect {@code sleepSession} section — one record
 * per sleep session, bounding a time interval and inlining a {@code stages}
 * array of timestamped stage segments (awake, sleeping, out-of-bed, light,
 * deep, rem).
 *
 * <pre>
 *   {
 *     "sleepSession": [
 *       { "startTime": "2024-01-15T23:30:00.000",
 *         "endTime":   "2024-01-16T07:00:00.000",
 *         "startZoneOffset": "+02:00",
 *         "endZoneOffset":   "+02:00",
 *         "title": "Night sleep",
 *         "notes": "Slept well.",
 *         "stages": [
 *           { "startTime": "2024-01-15T23:30:00.000",
 *             "endTime":   "2024-01-15T23:45:00.000",
 *             "stage": "awake" },
 *           { "startTime": "2024-01-15T23:45:00.000",
 *             "endTime":   "2024-01-16T01:00:00.000",
 *             "stage": "light" },
 *           …
 *         ],
 *         "metadata": { … } }
 *     ]
 *   }
 * </pre>
 *
 * <p>Sessions stream lazily; per-session {@code stages} are materialised in
 * full because the count is naturally bounded (one stage every few minutes
 * over a single night ≪ 100 entries).
 */
public final class HCSleepSessionRecordJsonParser implements WearableParser<HCSleepSessionRecord> {

    @Override
    public Stream<HCSleepSessionRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCSleepSessionRecordJsonParser::decode, "sleepSession");
    }

    static HCSleepSessionRecord decode(JsonNode n) {
        HCSleepSessionRecord r = fillInterval(new HCSleepSessionRecord(), n);
        r.setTitle(text(n, "title"));
        r.setNotes(text(n, "notes"));

        JsonNode stages = n.get("stages");
        if (stages != null && stages.isArray()) {
            List<HCSleepSessionRecord.Stages> out = new ArrayList<>(stages.size());
            for (JsonNode s : stages) {
                HCSleepSessionRecord.Stages st = new HCSleepSessionRecord.Stages();
                st.setStartTime(parseLocalDateTime(text(s, "startTime")));
                st.setEndTime(parseLocalDateTime(text(s, "endTime")));
                st.setStage(text(s, "stage"));
                out.add(st);
            }
            r.setStages(out);
        }
        return r;
    }
}
