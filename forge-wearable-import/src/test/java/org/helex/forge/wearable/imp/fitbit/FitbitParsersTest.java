package org.helex.forge.wearable.imp.fitbit;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import org.helex.forge.wearable.fitbit.FitbitActivitySummary;
import org.helex.forge.wearable.fitbit.FitbitDevice;
import org.helex.forge.wearable.fitbit.FitbitHeartRateIntraday;
import org.helex.forge.wearable.fitbit.FitbitIntradayPoint;
import org.helex.forge.wearable.fitbit.FitbitSleepLog;
import org.helex.forge.wearable.fitbit.FitbitWeightLog;
import org.junit.jupiter.api.Test;

class FitbitParsersTest {

    // ─── devices.json (top-level array) ──────────────────────────────────

    @Test
    void devices_streams_an_array_of_two_devices() throws IOException {
        FitbitDevicesJsonParser parser = new FitbitDevicesJsonParser();
        try (InputStream in = fixture("devices.json");
                Stream<FitbitDevice> s = parser.parse(in)) {
            List<FitbitDevice> ds = s.toList();
            assertThat(ds).hasSize(2);

            FitbitDevice scale = ds.get(0);
            assertThat(scale.getId()).isEqualTo("39");
            assertThat(scale.getType()).isEqualTo("SCALE");
            assertThat(scale.getDeviceVersion()).isEqualTo("Aria");
            assertThat(scale.getBattery()).isEqualTo("Empty");
            assertThat(scale.getBatteryLevel()).isZero();
            assertThat(scale.getMac()).isEqualTo("FA77AC2E2333");
            assertThat(scale.getLastSyncTime()).isNotNull();
            assertThat(scale.getFeatures()).isNull();

            FitbitDevice tracker = ds.get(1);
            assertThat(tracker.getId()).isEqualTo("1577183674");
            assertThat(tracker.getType()).isEqualTo("TRACKER");
            assertThat(tracker.getBatteryLevel()).isEqualTo(85);
            assertThat(tracker.getFeatures()).containsExactly("GPS", "HEART_RATE", "OXYGEN_SATURATION");
        }
    }

    // ─── weight log (array under `weight`) ────────────────────────────────

    @Test
    void weight_log_streams_array_with_bound_source() throws IOException {
        FitbitWeightLogJsonParser parser = new FitbitWeightLogJsonParser();
        try (InputStream in = fixture("weight-log.json");
                Stream<FitbitWeightLog> s = parser.parse(in)) {
            List<FitbitWeightLog> entries = s.toList();
            assertThat(entries).hasSize(2);

            FitbitWeightLog first = entries.get(0);
            assertThat(first.getLogId()).isEqualTo("17051234560000");
            assertThat(first.getDate()).isEqualTo(LocalDate.of(2024, 1, 15));
            assertThat(first.getWeight()).isEqualByComparingTo(new BigDecimal("78.5"));
            assertThat(first.getFat()).isEqualByComparingTo(new BigDecimal("22.5"));
            assertThat(first.getSource()).isEqualTo("API");

            FitbitWeightLog second = entries.get(1);
            assertThat(second.getSource()).isEqualTo("Aria");
            // Optional `fat` not present — must remain null, not 0.
            assertThat(second.getFat()).isNull();
        }
    }

    // ─── sleep log (array with composite levels) ──────────────────────────

    @Test
    void sleep_log_inlines_level_segments_per_session() throws IOException {
        FitbitSleepLogJsonParser parser = new FitbitSleepLogJsonParser();
        try (InputStream in = fixture("sleep-list.json");
                Stream<FitbitSleepLog> s = parser.parse(in)) {
            List<FitbitSleepLog> sessions = s.toList();
            assertThat(sessions).hasSize(2);

            FitbitSleepLog main = sessions.get(0);
            assertThat(main.getLogId()).isEqualTo("12345678");
            assertThat(main.getType()).isEqualTo("stages");
            assertThat(main.getMainSleep()).isTrue();
            assertThat(main.getMinutesAsleep()).isEqualTo(442);
            assertThat(main.getEfficiency()).isEqualByComparingTo("92");
            assertThat(main.getLevelSegments()).hasSize(4);
            assertThat(main.getLevelSegments()).extracting("level").containsExactly("wake", "light", "deep", "rem");
            assertThat(main.getLevelSegments().get(2).getSeconds()).isEqualTo(1500);

            FitbitSleepLog nap = sessions.get(1);
            assertThat(nap.getMainSleep()).isFalse();
            assertThat(nap.getType()).isEqualTo("classic");
            // Classic logs use a different stage vocabulary — surfaced verbatim.
            assertThat(nap.getLevelSegments()).extracting("level").containsExactly("asleep", "restless");
        }
    }

    // ─── activity summary (single nested object) ──────────────────────────

    @Test
    void activity_summary_projects_summary_section_into_one_record() throws IOException {
        FitbitActivitySummaryJsonParser parser = new FitbitActivitySummaryJsonParser();
        try (InputStream in = fixture("activity-summary.json");
                Stream<FitbitActivitySummary> s = parser.parseForDate(in, LocalDate.of(2024, 1, 15))) {
            List<FitbitActivitySummary> out = s.toList();
            assertThat(out).hasSize(1);
            FitbitActivitySummary as = out.get(0);
            assertThat(as.getDate()).isEqualTo(LocalDate.of(2024, 1, 15));
            assertThat(as.getSteps()).isEqualTo(8421);
            // distances → "total" entry only
            assertThat(as.getDistanceKm()).isEqualByComparingTo(new BigDecimal("5.2"));
            assertThat(as.getFloors()).isEqualTo(16);
            assertThat(as.getElevation()).isEqualByComparingTo(new BigDecimal("48.77"));
            assertThat(as.getCaloriesOut()).isEqualByComparingTo(new BigDecimal("2143"));
            assertThat(as.getCaloriesBMR()).isEqualByComparingTo(new BigDecimal("1913"));
            assertThat(as.getRestingHeartRate()).isEqualTo(70);
            assertThat(as.getSedentaryMinutes()).isEqualTo(1145);
            assertThat(as.getLightlyActiveMinutes()).isEqualTo(142);
            assertThat(as.getVeryActiveMinutes()).isEqualTo(12);
        }
    }

    // ─── heart-rate intraday (composite + array) ──────────────────────────

    @Test
    void heart_rate_intraday_collects_zones_and_points_for_small_inputs() throws IOException {
        FitbitHeartRateIntradayJsonParser parser = new FitbitHeartRateIntradayJsonParser();
        try (InputStream in = fixture("heart-intraday-1min.json");
                Stream<FitbitHeartRateIntraday> s = parser.parse(in)) {
            List<FitbitHeartRateIntraday> out = s.toList();
            assertThat(out).hasSize(1);
            FitbitHeartRateIntraday rec = out.get(0);
            assertThat(rec.getDate()).isEqualTo(LocalDate.of(2024, 1, 15));
            assertThat(rec.getRestingHeartRate()).isEqualTo(70);
            assertThat(rec.getDetailLevel()).isEqualTo("1min");
            assertThat(rec.getZones()).hasSize(2);
            assertThat(rec.getZones().get(0).getName()).isEqualTo("Out of Range");
            assertThat(rec.getZones().get(0).getCaloriesOut()).isEqualByComparingTo("1234.5");
            assertThat(rec.getPoints()).hasSize(5);
            assertThat(rec.getPoints().get(0).getValue()).isEqualByComparingTo("70");
        }
    }

    @Test
    void heart_rate_intraday_streaming_for_large_inputs_does_not_materialise_dataset() throws IOException {
        FitbitHeartRateIntradayJsonParser parser = new FitbitHeartRateIntradayJsonParser();
        // Simulate a 1-second-resolution full day: 86_400 dataset entries.
        int n = 86_400;
        byte[] big = synthIntraday(n);
        AtomicInteger seen = new AtomicInteger();
        try (InputStream in = new ByteArrayInputStream(big);
                Stream<FitbitIntradayPoint> pts = parser.parsePoints(in)) {
            pts.forEach(p -> seen.incrementAndGet());
        }
        assertThat(seen.get()).isEqualTo(n);
    }

    // ─── helpers ─────────────────────────────────────────────────────────

    private static InputStream fixture(String name) {
        InputStream in = FitbitParsersTest.class.getResourceAsStream("/fixtures/fitbit/" + name);
        if (in == null) throw new IllegalStateException("fixture not found: " + name);
        return in;
    }

    /** Build an in-memory intraday-heart-rate response with {@code n} dataset entries. */
    private static byte[] synthIntraday(int n) {
        StringBuilder sb = new StringBuilder(n * 35 + 4096);
        sb.append(
                "{\"activities-heart\":[{\"dateTime\":\"2024-01-15\",\"value\":{\"heartRateZones\":[],\"restingHeartRate\":70}}],");
        sb.append("\"activities-heart-intraday\":{\"datasetInterval\":1,\"datasetType\":\"second\",\"dataset\":[");
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(',');
            int hh = i / 3600;
            int mm = (i % 3600) / 60;
            int ss = i % 60;
            sb.append("{\"time\":\"").append(String.format("%02d:%02d:%02d", hh, mm, ss));
            sb.append("\",\"value\":").append(60 + (i % 30)).append('}');
        }
        sb.append("]}}");
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }
}
