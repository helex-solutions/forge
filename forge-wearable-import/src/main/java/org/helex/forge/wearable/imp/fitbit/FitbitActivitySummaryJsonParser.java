package org.helex.forge.wearable.imp.fitbit;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.stream.Stream;
import org.helex.forge.wearable.fitbit.FitbitActivitySummary;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for Fitbit's {@code GET /1/user/-/activities/date/{date}.json}
 * response. The endpoint's payload is a single object with a {@code summary}
 * sub-object plus {@code activities} / {@code goals} sections; we project the
 * {@code summary} into one {@link FitbitActivitySummary} record and surface
 * it as a single-element {@link Stream} for API uniformity.
 *
 * <p>The endpoint URL carries the date — Fitbit doesn't echo it back in the
 * response. Callers can either pass the date in via
 * {@link #parseForDate(InputStream, LocalDate)} or call {@link #parse(InputStream)}, which leaves
 * the summary's {@code date} {@code null}.
 *
 * <p>Field mapping (`summary` → POJO):
 *
 * <pre>
 *   steps                → steps
 *   distances[?total].distance → distanceKm
 *   floors               → floors
 *   elevation            → elevation
 *   caloriesOut          → caloriesOut
 *   activityCalories     → activityCalories
 *   caloriesBMR          → caloriesBMR
 *   marginalCalories     → marginalCalories
 *   restingHeartRate     → restingHeartRate
 *   sedentaryMinutes     → sedentaryMinutes
 *   lightlyActiveMinutes → lightlyActiveMinutes
 *   fairlyActiveMinutes  → fairlyActiveMinutes
 *   veryActiveMinutes    → veryActiveMinutes
 * </pre>
 */
public final class FitbitActivitySummaryJsonParser implements WearableParser<FitbitActivitySummary> {

    /** Default — no date attached to the summary (caller should fill from URL). */
    @Override
    public Stream<FitbitActivitySummary> parse(InputStream input) throws IOException {
        return parseForDate(input, null);
    }

    /**
     * Variant that stamps the summary with the date the URL was scoped to.
     * Named distinctly from {@link #parse} to avoid clashing with the
     * inherited {@code parse(InputStream, Consumer)} default method (Java
     * method-resolution ambiguity).
     */
    public Stream<FitbitActivitySummary> parseForDate(InputStream input, LocalDate date) throws IOException {
        JsonNode root = JsonStreamingHelpers.readWhole(input);
        JsonNode summary = root.get("summary");
        if (summary == null || !summary.isObject()) return Stream.empty();
        FitbitActivitySummary out = decode(summary, date);
        return Stream.of(out);
    }

    static FitbitActivitySummary decode(JsonNode summary, LocalDate date) {
        FitbitActivitySummary fs = new FitbitActivitySummary();
        fs.setDate(date);
        if (summary.hasNonNull("steps")) fs.setSteps(summary.get("steps").asInt(0));
        fs.setDistanceKm(extractTotalDistance(summary.get("distances")));
        if (summary.hasNonNull("floors")) fs.setFloors(summary.get("floors").asInt(0));
        if (summary.hasNonNull("elevation")) fs.setElevation(toDecimal(summary.get("elevation")));
        if (summary.hasNonNull("caloriesOut")) fs.setCaloriesOut(toDecimal(summary.get("caloriesOut")));
        if (summary.hasNonNull("activityCalories")) fs.setActivityCalories(toDecimal(summary.get("activityCalories")));
        if (summary.hasNonNull("caloriesBMR")) fs.setCaloriesBMR(toDecimal(summary.get("caloriesBMR")));
        if (summary.hasNonNull("marginalCalories")) fs.setMarginalCalories(toDecimal(summary.get("marginalCalories")));
        if (summary.hasNonNull("restingHeartRate"))
            fs.setRestingHeartRate(summary.get("restingHeartRate").asInt(0));
        if (summary.hasNonNull("sedentaryMinutes"))
            fs.setSedentaryMinutes(summary.get("sedentaryMinutes").asInt(0));
        if (summary.hasNonNull("lightlyActiveMinutes"))
            fs.setLightlyActiveMinutes(summary.get("lightlyActiveMinutes").asInt(0));
        if (summary.hasNonNull("fairlyActiveMinutes"))
            fs.setFairlyActiveMinutes(summary.get("fairlyActiveMinutes").asInt(0));
        if (summary.hasNonNull("veryActiveMinutes"))
            fs.setVeryActiveMinutes(summary.get("veryActiveMinutes").asInt(0));
        return fs;
    }

    /**
     * Fitbit emits {@code distances} as an array tagged by activity ({@code
     * total}, {@code tracker}, {@code logged}, {@code veryActive}, …); we
     * pull the {@code total}-tagged entry. If absent, return null.
     */
    private static BigDecimal extractTotalDistance(JsonNode distances) {
        if (distances == null || !distances.isArray()) return null;
        for (JsonNode d : distances) {
            if (d.hasNonNull("activity") && "total".equals(d.get("activity").asString(""))) {
                return d.hasNonNull("distance") ? toDecimal(d.get("distance")) : null;
            }
        }
        return null;
    }

    private static BigDecimal toDecimal(JsonNode v) {
        if (v.isBigDecimal()) return v.decimalValue();
        return new BigDecimal(v.asString(""));
    }
}
