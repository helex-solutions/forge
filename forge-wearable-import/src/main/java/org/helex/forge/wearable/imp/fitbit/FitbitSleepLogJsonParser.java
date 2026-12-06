package org.helex.forge.wearable.imp.fitbit;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.fitbit.FitbitSleepLevelSegment;
import org.helex.forge.wearable.fitbit.FitbitSleepLog;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for Fitbit's {@code GET /1.2/user/-/sleep/list.json} (or
 * {@code /sleep/date/{date}.json}) response — an envelope object with a
 * {@code sleep} array of session entries. Each session embeds a
 * {@code levels.data[]} timeline of sleep-stage segments which we materialise
 * inline into the {@code levelSegments} list.
 *
 * <p>Streaming behaviour: sleep sessions are streamed one at a time. Within
 * a single session, the {@code levels.data} array is materialised in full —
 * but a single sleep session is bounded (≤ a few hundred segments in
 * practice), so the per-record memory footprint is small even on dense
 * stage-tracking devices.
 *
 * <p>Field mapping:
 *
 * <pre>
 *   logId            → FitbitSleepLog.logId
 *   type             → FitbitSleepLog.type            (stages | classic)
 *   startTime        → FitbitSleepLog.startTime       (local datetime → UTC)
 *   endTime          → FitbitSleepLog.endTime
 *   duration         → FitbitSleepLog.duration        (ms)
 *   minutesAsleep    → FitbitSleepLog.minutesAsleep
 *   minutesAwake     → FitbitSleepLog.minutesAwake
 *   minutesAfterWakeup → FitbitSleepLog.minutesAfterWakeup
 *   timeInBed        → FitbitSleepLog.timeInBed
 *   efficiency       → FitbitSleepLog.efficiency
 *   isMainSleep      → FitbitSleepLog.mainSleep
 *   levels.data[]    → FitbitSleepLog.levelSegments[] (FitbitSleepLevelSegment)
 * </pre>
 */
public final class FitbitSleepLogJsonParser implements WearableParser<FitbitSleepLog> {

    @Override
    public Stream<FitbitSleepLog> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, FitbitSleepLogJsonParser::decode, "sleep");
    }

    static FitbitSleepLog decode(JsonNode n) {
        FitbitSleepLog s = new FitbitSleepLog();
        s.setLogId(text(n, "logId"));
        s.setType(text(n, "type"));
        s.setStartTime(JsonStreamingHelpers.parseLocalDateTime(text(n, "startTime")));
        s.setEndTime(JsonStreamingHelpers.parseLocalDateTime(text(n, "endTime")));
        if (n.hasNonNull("duration")) s.setDuration(n.get("duration").asInt(0));
        if (n.hasNonNull("minutesAsleep"))
            s.setMinutesAsleep(n.get("minutesAsleep").asInt(0));
        if (n.hasNonNull("minutesAwake"))
            s.setMinutesAwake(n.get("minutesAwake").asInt(0));
        if (n.hasNonNull("minutesAfterWakeup"))
            s.setMinutesAfterWakeup(n.get("minutesAfterWakeup").asInt(0));
        if (n.hasNonNull("timeInBed")) s.setTimeInBed(n.get("timeInBed").asInt(0));
        if (n.hasNonNull("efficiency")) s.setEfficiency(toDecimal(n.get("efficiency")));
        if (n.hasNonNull("isMainSleep")) s.setMainSleep(n.get("isMainSleep").asBoolean(false));

        JsonNode levels = n.get("levels");
        if (levels != null) {
            JsonNode data = levels.get("data");
            if (data != null && data.isArray()) {
                List<FitbitSleepLevelSegment> segments = new ArrayList<>(data.size());
                for (JsonNode seg : data) {
                    FitbitSleepLevelSegment fs = new FitbitSleepLevelSegment();
                    fs.setDateTime(JsonStreamingHelpers.parseLocalDateTime(text(seg, "dateTime")));
                    fs.setLevel(text(seg, "level"));
                    if (seg.hasNonNull("seconds"))
                        fs.setSeconds(seg.get("seconds").asInt(0));
                    segments.add(fs);
                }
                s.setLevelSegments(segments);
            }
        }
        return s;
    }

    private static String text(JsonNode n, String f) {
        JsonNode v = n.get(f);
        return v == null || v.isNull() ? null : v.asString("");
    }

    private static BigDecimal toDecimal(JsonNode v) {
        if (v.isBigDecimal()) return v.decimalValue();
        return new BigDecimal(v.asString(""));
    }
}
