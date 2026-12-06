package org.helex.forge.wearable.imp.samsung;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.parseOffsetDateTime;
import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.decimal;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.fillEnvelope;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.integer;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.imp.WearableParser;
import org.helex.forge.wearable.samsung.SHSleepSession;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Samsung Health Data SDK export's {@code sleepSession}
 * section. A session bounds an interval and inlines a {@code stages} array of
 * timestamped sleep-stage segments (awake, light, deep, rem). Top-level
 * fields summarise the whole session: score, efficiency, asleep / awake
 * minutes, and time-in-bed.
 *
 * <pre>
 *   {
 *     "sleepSession": [
 *       { "uid": "…",
 *         "startTime": "2024-01-15T23:30:00.000+02:00",
 *         "endTime":   "2024-01-16T07:00:00.000+02:00",
 *         "zoneOffset": "+02:00",
 *         "sleepScore": 86, "efficiency": 92,
 *         "minutesAsleep": 442, "minutesAwake": 28, "timeInBed": 470,
 *         "stages": [
 *           { "startTime": "2024-01-15T23:30:00.000+02:00",
 *             "endTime":   "2024-01-15T23:45:00.000+02:00",
 *             "stage": "awake" },
 *           { "startTime": "2024-01-15T23:45:00.000+02:00",
 *             "endTime":   "2024-01-16T01:00:00.000+02:00",
 *             "stage": "light" },
 *           …
 *         ] }
 *     ]
 *   }
 * </pre>
 *
 * <p>Sessions stream lazily; per-session {@code stages} are materialised in
 * full because the count is naturally bounded (one stage transition every
 * few minutes over a single night ≪ 100 entries).
 */
public final class SHSleepSessionJsonParser implements WearableParser<SHSleepSession> {

    @Override
    public Stream<SHSleepSession> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, SHSleepSessionJsonParser::decode, "sleepSession");
    }

    static SHSleepSession decode(JsonNode n) {
        SHSleepSession r = fillEnvelope(new SHSleepSession(), n);
        r.setSleepScore(decimal(n, "sleepScore"));
        r.setEfficiency(decimal(n, "efficiency"));
        r.setMinutesAsleep(integer(n, "minutesAsleep"));
        r.setMinutesAwake(integer(n, "minutesAwake"));
        r.setTimeInBed(integer(n, "timeInBed"));

        JsonNode stages = n.get("stages");
        if (stages != null && stages.isArray()) {
            List<SHSleepSession.Stages> out = new ArrayList<>(stages.size());
            for (JsonNode s : stages) {
                SHSleepSession.Stages st = new SHSleepSession.Stages();
                st.setStartTime(parseOffsetDateTime(text(s, "startTime")));
                st.setEndTime(parseOffsetDateTime(text(s, "endTime")));
                st.setStage(text(s, "stage"));
                out.add(st);
            }
            r.setStages(out);
        }
        return r;
    }
}
