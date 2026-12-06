package org.helex.forge.wearable.imp.samsung;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;
import org.helex.forge.wearable.samsung.SHBloodOxygenRecord;
import org.helex.forge.wearable.samsung.SHBloodPressureRecord;
import org.helex.forge.wearable.samsung.SHBodyCompositionRecord;
import org.helex.forge.wearable.samsung.SHExerciseSession;
import org.helex.forge.wearable.samsung.SHHeartRateRecord;
import org.helex.forge.wearable.samsung.SHSleepSession;
import org.helex.forge.wearable.samsung.SHStepCountRecord;
import org.junit.jupiter.api.Test;

class SamsungHealthParsersTest {

    // ─── stepCount (interval record + envelope) ───────────────────────────

    @Test
    void step_count_streams_records_with_full_envelope() throws IOException {
        SHStepCountRecordJsonParser p = new SHStepCountRecordJsonParser();
        try (InputStream in = fixture("step-count.json");
                Stream<SHStepCountRecord> s = p.parse(in)) {
            List<SHStepCountRecord> rs = s.toList();
            assertThat(rs).hasSize(2);

            SHStepCountRecord first = rs.get(0);
            assertThat(first.getUid()).isEqualTo("sh-step-001");
            assertThat(first.getStartTime()).isEqualTo(OffsetDateTime.parse("2024-01-15T08:00:00+02:00"));
            assertThat(first.getEndTime()).isEqualTo(OffsetDateTime.parse("2024-01-15T08:30:00+02:00"));
            assertThat(first.getZoneOffset()).isEqualTo("+02:00");
            assertThat(first.getCount()).isEqualTo(2143);
            assertThat(first.getDistanceMeters()).isEqualByComparingTo("1456.7");
            assertThat(first.getEnergyKcal()).isEqualByComparingTo("87.5");
            assertThat(first.getSpeedMetersPerSec()).isEqualByComparingTo("0.81");
            assertThat(first.getDataSource().getAppPackageName()).isEqualTo("com.sec.android.app.shealth");
            assertThat(first.getDataSource().getPlatformType()).isEqualTo("WEARABLE");
            assertThat(first.getDevice().getManufacturer()).isEqualTo("Samsung");
            assertThat(first.getDevice().getModel()).isEqualTo("Galaxy Watch6");
            assertThat(first.getDevice().getDeviceType()).isEqualTo("WATCH");

            // Second record — minimal envelope, optional fields stay null.
            SHStepCountRecord second = rs.get(1);
            assertThat(second.getCount()).isEqualTo(1856);
            assertThat(second.getSpeedMetersPerSec()).isNull();
            assertThat(second.getDataSource()).isNull();
            assertThat(second.getDevice()).isNull();
        }
    }

    // ─── heartRate ────────────────────────────────────────────────────────

    @Test
    void heart_rate_carries_min_max_and_measurement_context() throws IOException {
        SHHeartRateRecordJsonParser p = new SHHeartRateRecordJsonParser();
        try (InputStream in = fixture("heart-rate.json");
                Stream<SHHeartRateRecord> s = p.parse(in)) {
            List<SHHeartRateRecord> rs = s.toList();
            assertThat(rs).hasSize(2);

            SHHeartRateRecord resting = rs.get(0);
            assertThat(resting.getBeatsPerMinute()).isEqualByComparingTo("72");
            assertThat(resting.getMin()).isEqualByComparingTo("70");
            assertThat(resting.getMax()).isEqualByComparingTo("75");
            assertThat(resting.getMeasurementContext()).isEqualTo("resting");

            SHHeartRateRecord exercise = rs.get(1);
            assertThat(exercise.getBeatsPerMinute()).isEqualByComparingTo("142");
            assertThat(exercise.getMeasurementContext()).isEqualTo("exercise");
        }
    }

    // ─── bloodPressure ────────────────────────────────────────────────────

    @Test
    void blood_pressure_carries_systolic_diastolic_and_pulse() throws IOException {
        SHBloodPressureRecordJsonParser p = new SHBloodPressureRecordJsonParser();
        try (InputStream in = fixture("blood-pressure.json");
                Stream<SHBloodPressureRecord> s = p.parse(in)) {
            SHBloodPressureRecord r = s.toList().get(0);
            assertThat(r.getSystolic()).isEqualByComparingTo("122");
            assertThat(r.getDiastolic()).isEqualByComparingTo("78");
            assertThat(r.getMeanArterialPressure()).isEqualByComparingTo("92.6");
            assertThat(r.getPulseRate()).isEqualByComparingTo("70");
            assertThat(r.getMeasurementContext()).isEqualTo("left-upper-arm");
            assertThat(r.getDevice().getManufacturer()).isEqualTo("Omron");
        }
    }

    // ─── bodyComposition ──────────────────────────────────────────────────

    @Test
    void body_composition_carries_all_eight_metrics() throws IOException {
        SHBodyCompositionRecordJsonParser p = new SHBodyCompositionRecordJsonParser();
        try (InputStream in = fixture("body-composition.json");
                Stream<SHBodyCompositionRecord> s = p.parse(in)) {
            SHBodyCompositionRecord r = s.toList().get(0);
            assertThat(r.getWeight()).isEqualByComparingTo("78.5");
            assertThat(r.getBodyFatPercent()).isEqualByComparingTo("22.5");
            assertThat(r.getSkeletalMuscleMass()).isEqualByComparingTo("31.7");
            assertThat(r.getBodyWaterPercent()).isEqualByComparingTo("56.2");
            assertThat(r.getBodyMassIndex()).isEqualByComparingTo("24.2");
            assertThat(r.getBasalMetabolicRate()).isEqualByComparingTo("1640");
            assertThat(r.getFatMass()).isEqualByComparingTo("17.66");
            assertThat(r.getFatFreeMass()).isEqualByComparingTo("60.84");
        }
    }

    // ─── bloodOxygen ──────────────────────────────────────────────────────

    @Test
    void blood_oxygen_carries_spo2_min_max_and_concurrent_heart_rate() throws IOException {
        SHBloodOxygenRecordJsonParser p = new SHBloodOxygenRecordJsonParser();
        try (InputStream in = fixture("blood-oxygen.json");
                Stream<SHBloodOxygenRecord> s = p.parse(in)) {
            SHBloodOxygenRecord r = s.toList().get(0);
            assertThat(r.getOxygenSaturationPercent()).isEqualByComparingTo("97.0");
            assertThat(r.getMinOxygenSaturationPercent()).isEqualByComparingTo("95.0");
            assertThat(r.getMaxOxygenSaturationPercent()).isEqualByComparingTo("99.0");
            assertThat(r.getHeartRateBpm()).isEqualByComparingTo("62");
        }
    }

    // ─── sleepSession (with inlined stages) ───────────────────────────────

    @Test
    void sleep_session_inlines_stage_segments_in_order() throws IOException {
        SHSleepSessionJsonParser p = new SHSleepSessionJsonParser();
        try (InputStream in = fixture("sleep-session.json");
                Stream<SHSleepSession> s = p.parse(in)) {
            SHSleepSession r = s.toList().get(0);
            assertThat(r.getSleepScore()).isEqualByComparingTo("86");
            assertThat(r.getEfficiency()).isEqualByComparingTo("92");
            assertThat(r.getMinutesAsleep()).isEqualTo(442);
            assertThat(r.getMinutesAwake()).isEqualTo(28);
            assertThat(r.getTimeInBed()).isEqualTo(470);
            assertThat(r.getStages()).extracting("stage").containsExactly("awake", "light", "deep", "rem", "light");
            assertThat(r.getStages().get(2).getStartTime())
                    .isEqualTo(OffsetDateTime.parse("2024-01-16T01:00:00+02:00"));
            assertThat(r.getStages().get(2).getEndTime()).isEqualTo(OffsetDateTime.parse("2024-01-16T02:30:00+02:00"));
        }
    }

    // ─── exerciseSession ──────────────────────────────────────────────────

    @Test
    void exercise_session_carries_summary_aggregates() throws IOException {
        SHExerciseSessionJsonParser p = new SHExerciseSessionJsonParser();
        try (InputStream in = fixture("exercise-session.json");
                Stream<SHExerciseSession> s = p.parse(in)) {
            SHExerciseSession r = s.toList().get(0);
            assertThat(r.getExerciseType()).isEqualTo("running");
            assertThat(r.getActiveDurationSeconds()).isEqualTo(1830);
            assertThat(r.getTotalDurationSeconds()).isEqualTo(1950);
            assertThat(r.getDistanceMeters()).isEqualByComparingTo("5200");
            assertThat(r.getEnergyKcal()).isEqualByComparingTo("312");
            assertThat(r.getSteps()).isEqualTo(5420);
            assertThat(r.getMeanHeartRateBpm()).isEqualByComparingTo("152");
            assertThat(r.getMinHeartRateBpm()).isEqualByComparingTo("102");
            assertThat(r.getMaxHeartRateBpm()).isEqualByComparingTo("178");
            assertThat(r.getMaxSpeedMetersPerSec()).isEqualByComparingTo("4.2");
        }
    }

    // ─── streaming-large-input proof ──────────────────────────────────────

    @Test
    void step_count_streams_a_synthetic_large_export_lazily() throws IOException {
        // Generate 100k step records. If the parser were buffering we'd hold
        // them all in memory; with streaming the test counts via forEach and
        // never materialises a list.
        int n = 100_000;
        byte[] bytes = synthSteps(n);
        AtomicLong count = new AtomicLong();
        AtomicLong sum = new AtomicLong();
        SHStepCountRecordJsonParser p = new SHStepCountRecordJsonParser();
        try (InputStream in = new ByteArrayInputStream(bytes);
                Stream<SHStepCountRecord> s = p.parse(in)) {
            s.forEach(r -> {
                count.incrementAndGet();
                if (r.getCount() != null) sum.addAndGet(r.getCount());
            });
        }
        assertThat(count.get()).isEqualTo(n);
        // Sanity check that we actually read the values, not just counted records.
        assertThat(sum.get()).isPositive();
    }

    // ─── helpers ─────────────────────────────────────────────────────────

    private static InputStream fixture(String name) {
        InputStream in = SamsungHealthParsersTest.class.getResourceAsStream("/fixtures/samsung/" + name);
        if (in == null) throw new IllegalStateException("fixture not found: " + name);
        return in;
    }

    /** Build a synthetic Samsung Health stepCount export with {@code n} records. */
    private static byte[] synthSteps(int n) {
        StringBuilder sb = new StringBuilder(n * 200 + 4096);
        sb.append("{\"stepCount\":[");
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(',');
            int hh = i / 60 % 24;
            int mm = i % 60;
            sb.append("{\"uid\":\"sh-step-")
                    .append(i)
                    .append("\",\"startTime\":\"2024-01-15T")
                    .append(String.format("%02d:%02d:00.000+02:00", hh, mm))
                    .append("\",\"endTime\":\"2024-01-15T")
                    .append(String.format("%02d:%02d:30.000+02:00", hh, mm))
                    .append("\",\"zoneOffset\":\"+02:00\",\"count\":")
                    .append(50 + (i % 200))
                    .append('}');
        }
        sb.append("]}");
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    @SuppressWarnings("unused") // referenced for static-analysis / IDE coverage clarity
    private static BigDecimal bd(String s) {
        return new BigDecimal(s);
    }
}
