package org.helex.forge.wearable.imp.polar;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import org.helex.forge.wearable.polar.PolarContinuousHeartRate;
import org.helex.forge.wearable.polar.PolarHeartRatePoint;
import tools.jackson.databind.JsonNode;

/**
 * Parser for a Polar Flow export {@code 247ohr_YYYY_MM-*.json} file — a month of
 * 24/7 optical heart rate, keyed on a top-level {@code deviceDays[]} array. Emits one
 * {@link PolarContinuousHeartRate} per day (each with its irregular
 * {@code (secondsFromDayStart, heartRate)} points), for the WEAR.02 HR dimension.
 */
public final class PolarContinuousHeartRateJsonParser implements WearableParser<PolarContinuousHeartRate> {

    @Override
    public Stream<PolarContinuousHeartRate> parse(InputStream input) throws IOException {
        JsonNode root = JsonStreamingHelpers.readWhole(input);
        JsonNode days = root.get("deviceDays");
        if (days == null || !days.isArray()) return Stream.empty();
        List<PolarContinuousHeartRate> out = new ArrayList<>();
        for (JsonNode dd : days) {
            PolarContinuousHeartRate d = decodeDay(dd);
            if (d != null) out.add(d);
        }
        return out.stream();
    }

    static PolarContinuousHeartRate decodeDay(JsonNode dd) {
        JsonNode samples = dd.get("samples");
        if (samples == null || !samples.isArray() || samples.isEmpty()) return null;
        PolarContinuousHeartRate d = new PolarContinuousHeartRate();
        if (dd.hasNonNull("date")) d.setDate(LocalDate.parse(dd.get("date").asString("")));
        List<PolarHeartRatePoint> pts = new ArrayList<>(samples.size());
        for (JsonNode s : samples) {
            if (!s.hasNonNull("heartRate") || !s.hasNonNull("secondsFromDayStart")) continue;
            pts.add(new PolarHeartRatePoint()
                    .setSecondsFromDayStart(s.get("secondsFromDayStart").asInt(0))
                    .setHeartRate(s.get("heartRate").asInt(0)));
        }
        d.setSamples(pts);
        return d;
    }
}
