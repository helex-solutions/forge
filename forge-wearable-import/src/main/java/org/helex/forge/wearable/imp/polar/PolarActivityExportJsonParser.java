package org.helex.forge.wearable.imp.polar;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import org.helex.forge.wearable.polar.PolarDailyActivity;
import org.helex.forge.wearable.polar.PolarDailySamples;
import org.helex.forge.wearable.polar.PolarTimedValue;
import tools.jackson.databind.JsonNode;

/**
 * Parser for a Polar Flow export {@code activity-YYYY-MM-DD-*.json} file — one day
 * of daily activity. Emits a {@link PolarDailyActivity} summary plus, when present,
 * a {@link PolarDailySamples} carrying the per-sample MET/step series (fed to the
 * WEAR.02 SampledData grid). A heterogeneous {@code Object} stream; wear derives the
 * partition from each POJO's class name. The file is a few hundred KB so it is read
 * whole rather than streamed.
 */
public final class PolarActivityExportJsonParser implements WearableParser<Object> {

    /** Levels that do not count as "active". */
    private static final Set<String> NON_ACTIVE = Set.of("NO_DATA", "SLEEP", "SEDENTARY", "NON_WEAR", "NONWEAR");

    @Override
    public Stream<Object> parse(InputStream input) throws IOException {
        JsonNode root = JsonStreamingHelpers.readWhole(input);
        JsonNode summary = root.get("summary");
        if (summary == null || summary.isNull()) return Stream.empty();

        LocalDate date =
                root.hasNonNull("date") ? LocalDate.parse(root.get("date").asString("")) : null;
        PolarDailyActivity a = new PolarDailyActivity();
        a.setDate(date);
        if (summary.hasNonNull("stepCount"))
            a.setStepCount(summary.get("stepCount").asInt(0));
        if (summary.hasNonNull("stepsDistance")) a.setDistanceMeters(toDecimal(summary.get("stepsDistance")));
        if (summary.hasNonNull("calories"))
            a.setCalories(summary.get("calories").asInt(0));
        a.setSleepDurationSeconds(seconds(text(summary, "sleepDuration")));
        if (summary.hasNonNull("sleepQuality")) a.setSleepQuality(toDecimal(summary.get("sleepQuality")));
        if (summary.hasNonNull("inactivityAlertCount"))
            a.setInactivityAlertCount(summary.get("inactivityAlertCount").asInt(0));
        if (summary.hasNonNull("dailyMetMinutes")) a.setDailyMetMinutes(toDecimal(summary.get("dailyMetMinutes")));

        int active = 0;
        int sedentary = 0;
        JsonNode levels = summary.get("activityLevels");
        if (levels != null && levels.isArray()) {
            for (JsonNode lvl : levels) {
                String name = text(lvl, "level");
                Integer secs = seconds(text(lvl, "duration"));
                if (name == null || secs == null) continue;
                if ("SEDENTARY".equals(name)) sedentary += secs;
                else if (!NON_ACTIVE.contains(name)) active += secs;
            }
        }
        a.setActiveSeconds(active);
        a.setSedentarySeconds(sedentary);

        JsonNode samples = root.get("samples");
        PolarDailySamples ds = samples == null || samples.isNull() ? null : decodeSamples(samples, date);
        return ds == null ? Stream.of(a) : Stream.of(a, ds);
    }

    /** The {@code samples.mets[]} / {@code samples.steps[]} arrays → a regular timed series (localTime → sec-from-midnight). */
    private static PolarDailySamples decodeSamples(JsonNode samples, LocalDate date) {
        List<PolarTimedValue> mets = timedValues(samples.get("mets"));
        List<PolarTimedValue> steps = timedValues(samples.get("steps"));
        if (mets.isEmpty() && steps.isEmpty()) return null;
        PolarDailySamples ds = new PolarDailySamples();
        ds.setDate(date);
        if (!mets.isEmpty()) ds.setMets(mets);
        if (!steps.isEmpty()) ds.setSteps(steps);
        return ds;
    }

    private static List<PolarTimedValue> timedValues(JsonNode arr) {
        List<PolarTimedValue> out = new ArrayList<>();
        if (arr == null || !arr.isArray()) return out;
        for (JsonNode s : arr) {
            Integer sec = secondsOfDay(text(s, "localTime"));
            if (sec == null || !s.hasNonNull("value")) continue;
            out.add(new PolarTimedValue().setSecondsFromMidnight(sec).setValue(toDecimal(s.get("value"))));
        }
        return out;
    }

    /** {@code HH:mm:ss[.SSS]} local time-of-day → seconds from midnight. */
    static Integer secondsOfDay(String hms) {
        if (hms == null || hms.isBlank()) return null;
        try {
            String[] p = hms.split(":");
            return Integer.parseInt(p[0]) * 3600 + Integer.parseInt(p[1]) * 60 + (int) Double.parseDouble(p[2]);
        } catch (Exception e) {
            return null;
        }
    }

    /** Parse an ISO-8601 {@code PTnS} duration to whole seconds; null on null/blank. */
    static Integer seconds(String iso) {
        if (iso == null || iso.isBlank()) return null;
        try {
            return (int) Duration.parse(iso).getSeconds();
        } catch (Exception e) {
            return null;
        }
    }

    private static String text(JsonNode n, String f) {
        JsonNode v = n.get(f);
        return v == null || v.isNull() ? null : v.asString("");
    }

    private static BigDecimal toDecimal(JsonNode v) {
        return v.isBigDecimal() ? v.decimalValue() : new BigDecimal(v.asString(""));
    }
}
