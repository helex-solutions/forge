package org.helex.forge.wearable.imp.google;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCActiveCaloriesBurnedRecord;
import org.helex.forge.wearable.google.HCBasalMetabolicRateRecord;
import org.helex.forge.wearable.google.HCBloodGlucoseRecord;
import org.helex.forge.wearable.google.HCBloodPressureRecord;
import org.helex.forge.wearable.google.HCBodyFatRecord;
import org.helex.forge.wearable.google.HCBodyTemperatureRecord;
import org.helex.forge.wearable.google.HCDistanceRecord;
import org.helex.forge.wearable.google.HCExerciseSessionRecord;
import org.helex.forge.wearable.google.HCHeartRateRecord;
import org.helex.forge.wearable.google.HCHeartRateVariabilityRmssdRecord;
import org.helex.forge.wearable.google.HCHeightRecord;
import org.helex.forge.wearable.google.HCHydrationRecord;
import org.helex.forge.wearable.google.HCNutritionRecord;
import org.helex.forge.wearable.google.HCOxygenSaturationRecord;
import org.helex.forge.wearable.google.HCRespiratoryRateRecord;
import org.helex.forge.wearable.google.HCRestingHeartRateRecord;
import org.helex.forge.wearable.google.HCSleepSessionRecord;
import org.helex.forge.wearable.google.HCStepsRecord;
import org.helex.forge.wearable.google.HCTotalCaloriesBurnedRecord;
import org.helex.forge.wearable.google.HCVo2MaxRecord;
import org.helex.forge.wearable.google.HCWeightRecord;
import org.junit.jupiter.api.Test;

class HealthConnectParsersTest {

    @Test
    void weight_parser_handles_typed_quantity_and_implicit_unit() throws IOException {
        HCWeightRecordJsonParser p = new HCWeightRecordJsonParser();
        try (InputStream in = fixture("weight.json");
                Stream<HCWeightRecord> s = p.parse(in)) {
            List<HCWeightRecord> rs = s.toList();
            assertThat(rs).hasSize(2);

            HCWeightRecord typed = rs.get(0);
            assertThat(typed.getZoneOffset()).isEqualTo("+02:00");
            assertThat(typed.getWeight().getValue()).isEqualByComparingTo(new BigDecimal("78.5"));
            assertThat(typed.getWeight().getUnit()).isEqualTo("kg");
            assertThat(typed.getMetadata().getDataOriginPackageName()).isEqualTo("com.google.android.apps.fitness");
            assertThat(typed.getMetadata().getRecordingMethod()).isEqualTo("manual-entry");
            assertThat(typed.getMetadata().getDevice().getManufacturer()).isEqualTo("Withings");
            assertThat(typed.getMetadata().getDevice().getType()).isEqualTo("scale");

            // Implicit unit: bare numeric value → defaultUnit "kg" filled in.
            HCWeightRecord implicit = rs.get(1);
            assertThat(implicit.getWeight().getValue()).isEqualByComparingTo(new BigDecimal("78.2"));
            assertThat(implicit.getWeight().getUnit()).isEqualTo("kg");
            assertThat(implicit.getMetadata().getRecordingMethod()).isEqualTo("automatically-recorded");
        }
    }

    @Test
    void steps_parser_handles_interval_records() throws IOException {
        HCStepsRecordJsonParser p = new HCStepsRecordJsonParser();
        try (InputStream in = fixture("steps.json");
                Stream<HCStepsRecord> s = p.parse(in)) {
            List<HCStepsRecord> rs = s.toList();
            assertThat(rs).hasSize(2);
            assertThat(rs).extracting(HCStepsRecord::getCount).containsExactly(2143, 1856);
            HCStepsRecord first = rs.get(0);
            assertThat(first.getStartTime()).isNotNull();
            assertThat(first.getEndTime()).isNotNull();
            assertThat(first.getStartTime()).isBefore(first.getEndTime());
            assertThat(first.getStartZoneOffset()).isEqualTo("+02:00");
        }
    }

    @Test
    void blood_pressure_parser_carries_typed_quantities_and_bound_enums() throws IOException {
        HCBloodPressureRecordJsonParser p = new HCBloodPressureRecordJsonParser();
        try (InputStream in = fixture("blood-pressure.json");
                Stream<HCBloodPressureRecord> s = p.parse(in)) {
            HCBloodPressureRecord r = s.toList().get(0);
            assertThat(r.getSystolic().getValue()).isEqualByComparingTo("122");
            assertThat(r.getSystolic().getUnit()).isEqualTo("mmHg");
            assertThat(r.getDiastolic().getValue()).isEqualByComparingTo("78");
            assertThat(r.getBodyPosition()).isEqualTo("sitting-down");
            assertThat(r.getMeasurementLocation()).isEqualTo("left-upper-arm");
            assertThat(r.getMetadata().getDevice().getManufacturer()).isEqualTo("Omron");
        }
    }

    @Test
    void heart_rate_parser_inlines_samples_per_record() throws IOException {
        HCHeartRateRecordJsonParser p = new HCHeartRateRecordJsonParser();
        try (InputStream in = fixture("heart-rate.json");
                Stream<HCHeartRateRecord> s = p.parse(in)) {
            HCHeartRateRecord r = s.toList().get(0);
            assertThat(r.getStartTime()).isNotNull();
            assertThat(r.getEndTime()).isAfter(r.getStartTime());
            assertThat(r.getSamples()).hasSize(5);
            assertThat(r.getSamples()).extracting("beatsPerMinute").containsExactly(72, 73, 74, 73, 72);
            assertThat(r.getMetadata().getDevice().getModel()).isEqualTo("Galaxy Watch5");
        }
    }

    @Test
    void steps_parser_streams_a_synthetic_large_export_lazily() throws IOException {
        // Generate a 100k-record steps export. If the parser were buffering
        // we'd hold all records in memory at once; with streaming the test
        // counts via forEach and never collects.
        int n = 100_000;
        byte[] bytes = synthSteps(n);
        AtomicLong count = new AtomicLong();
        HCStepsRecordJsonParser p = new HCStepsRecordJsonParser();
        try (InputStream in = new ByteArrayInputStream(bytes);
                Stream<HCStepsRecord> s = p.parse(in)) {
            s.forEach(r -> count.incrementAndGet());
        }
        assertThat(count.get()).isEqualTo(n);
    }

    // ─── InstantRecord parsers ────────────────────────────────────────────

    @Test
    void body_fat_parser_carries_percentage_and_metadata() throws IOException {
        HCBodyFatRecordJsonParser p = new HCBodyFatRecordJsonParser();
        try (InputStream in = fixture("instant-records.json");
                Stream<HCBodyFatRecord> s = p.parse(in)) {
            HCBodyFatRecord r = s.toList().get(0);
            assertThat(r.getPercentage()).isEqualByComparingTo("22.5");
            assertThat(r.getZoneOffset()).isEqualTo("+02:00");
            assertThat(r.getMetadata().getDataOriginPackageName()).isEqualTo("com.withings.wiscale2");
            assertThat(r.getMetadata().getRecordingMethod()).isEqualTo("automatically-recorded");
        }
    }

    @Test
    void height_parser_carries_metres() throws IOException {
        HCHeightRecordJsonParser p = new HCHeightRecordJsonParser();
        try (InputStream in = fixture("instant-records.json");
                Stream<HCHeightRecord> s = p.parse(in)) {
            HCHeightRecord r = s.toList().get(0);
            assertThat(r.getHeight()).isEqualByComparingTo("1.78");
            assertThat(r.getMetadata().getRecordingMethod()).isEqualTo("manual-entry");
        }
    }

    @Test
    void blood_glucose_parser_carries_typed_quantity_and_meal_qualifiers() throws IOException {
        HCBloodGlucoseRecordJsonParser p = new HCBloodGlucoseRecordJsonParser();
        try (InputStream in = fixture("instant-records.json");
                Stream<HCBloodGlucoseRecord> s = p.parse(in)) {
            HCBloodGlucoseRecord r = s.toList().get(0);
            assertThat(r.getLevel().getValue()).isEqualByComparingTo("5.4");
            assertThat(r.getLevel().getUnit()).isEqualTo("mmol/L");
            assertThat(r.getSpecimenSource()).isEqualTo("capillary-blood");
            assertThat(r.getMealType()).isEqualTo("breakfast");
            assertThat(r.getRelationToMeal()).isEqualTo("fasting");
        }
    }

    @Test
    void body_temperature_parser_carries_typed_quantity_and_location() throws IOException {
        HCBodyTemperatureRecordJsonParser p = new HCBodyTemperatureRecordJsonParser();
        try (InputStream in = fixture("instant-records.json");
                Stream<HCBodyTemperatureRecord> s = p.parse(in)) {
            HCBodyTemperatureRecord r = s.toList().get(0);
            assertThat(r.getTemperature().getValue()).isEqualByComparingTo("36.7");
            assertThat(r.getTemperature().getUnit()).isEqualTo("degC");
            assertThat(r.getMeasurementLocation()).isEqualTo("forehead");
        }
    }

    @Test
    void respiratory_rate_parser_carries_breaths_per_minute() throws IOException {
        HCRespiratoryRateRecordJsonParser p = new HCRespiratoryRateRecordJsonParser();
        try (InputStream in = fixture("instant-records.json");
                Stream<HCRespiratoryRateRecord> s = p.parse(in)) {
            HCRespiratoryRateRecord r = s.toList().get(0);
            assertThat(r.getRate()).isEqualByComparingTo("14.0");
        }
    }

    @Test
    void resting_heart_rate_parser_carries_integer_bpm() throws IOException {
        HCRestingHeartRateRecordJsonParser p = new HCRestingHeartRateRecordJsonParser();
        try (InputStream in = fixture("instant-records.json");
                Stream<HCRestingHeartRateRecord> s = p.parse(in)) {
            HCRestingHeartRateRecord r = s.toList().get(0);
            assertThat(r.getBeatsPerMinute()).isEqualTo(62);
        }
    }

    @Test
    void basal_metabolic_rate_parser_carries_decimal_value() throws IOException {
        HCBasalMetabolicRateRecordJsonParser p = new HCBasalMetabolicRateRecordJsonParser();
        try (InputStream in = fixture("instant-records.json");
                Stream<HCBasalMetabolicRateRecord> s = p.parse(in)) {
            HCBasalMetabolicRateRecord r = s.toList().get(0);
            assertThat(r.getBasalMetabolicRate()).isEqualByComparingTo("1640");
        }
    }

    @Test
    void oxygen_saturation_parser_carries_percentage() throws IOException {
        HCOxygenSaturationRecordJsonParser p = new HCOxygenSaturationRecordJsonParser();
        try (InputStream in = fixture("instant-records.json");
                Stream<HCOxygenSaturationRecord> s = p.parse(in)) {
            HCOxygenSaturationRecord r = s.toList().get(0);
            assertThat(r.getPercentage()).isEqualByComparingTo("97.0");
        }
    }

    @Test
    void vo2_max_parser_carries_value_and_method_enum() throws IOException {
        HCVo2MaxRecordJsonParser p = new HCVo2MaxRecordJsonParser();
        try (InputStream in = fixture("instant-records.json");
                Stream<HCVo2MaxRecord> s = p.parse(in)) {
            HCVo2MaxRecord r = s.toList().get(0);
            assertThat(r.getVo2MillilitersPerMinuteKilogram()).isEqualByComparingTo("42.6");
            assertThat(r.getMeasurementMethod()).isEqualTo("heart-rate-ratio");
        }
    }

    @Test
    void hrv_rmssd_parser_carries_milliseconds() throws IOException {
        HCHeartRateVariabilityRmssdRecordJsonParser p = new HCHeartRateVariabilityRmssdRecordJsonParser();
        try (InputStream in = fixture("instant-records.json");
                Stream<HCHeartRateVariabilityRmssdRecord> s = p.parse(in)) {
            HCHeartRateVariabilityRmssdRecord r = s.toList().get(0);
            assertThat(r.getHeartRateVariabilityMillis()).isEqualByComparingTo("38.2");
        }
    }

    // ─── IntervalRecord parsers ───────────────────────────────────────────

    @Test
    void distance_parser_carries_metres_over_interval() throws IOException {
        HCDistanceRecordJsonParser p = new HCDistanceRecordJsonParser();
        try (InputStream in = fixture("interval-records.json");
                Stream<HCDistanceRecord> s = p.parse(in)) {
            HCDistanceRecord r = s.toList().get(0);
            assertThat(r.getDistance()).isEqualByComparingTo("1456.7");
            assertThat(r.getStartTime()).isBefore(r.getEndTime());
        }
    }

    @Test
    void active_calories_parser_carries_kcal_over_interval() throws IOException {
        HCActiveCaloriesBurnedRecordJsonParser p = new HCActiveCaloriesBurnedRecordJsonParser();
        try (InputStream in = fixture("interval-records.json");
                Stream<HCActiveCaloriesBurnedRecord> s = p.parse(in)) {
            HCActiveCaloriesBurnedRecord r = s.toList().get(0);
            assertThat(r.getEnergy()).isEqualByComparingTo("87.5");
        }
    }

    @Test
    void total_calories_parser_carries_kcal_over_interval() throws IOException {
        HCTotalCaloriesBurnedRecordJsonParser p = new HCTotalCaloriesBurnedRecordJsonParser();
        try (InputStream in = fixture("interval-records.json");
                Stream<HCTotalCaloriesBurnedRecord> s = p.parse(in)) {
            HCTotalCaloriesBurnedRecord r = s.toList().get(0);
            assertThat(r.getEnergy()).isEqualByComparingTo("142.0");
        }
    }

    @Test
    void hydration_parser_carries_volume_in_litres() throws IOException {
        HCHydrationRecordJsonParser p = new HCHydrationRecordJsonParser();
        try (InputStream in = fixture("interval-records.json");
                Stream<HCHydrationRecord> s = p.parse(in)) {
            HCHydrationRecord r = s.toList().get(0);
            assertThat(r.getVolume()).isEqualByComparingTo("0.25");
        }
    }

    @Test
    void nutrition_parser_carries_full_macronutrient_breakdown() throws IOException {
        HCNutritionRecordJsonParser p = new HCNutritionRecordJsonParser();
        try (InputStream in = fixture("interval-records.json");
                Stream<HCNutritionRecord> s = p.parse(in)) {
            HCNutritionRecord r = s.toList().get(0);
            assertThat(r.getName()).isEqualTo("Oatmeal with banana");
            assertThat(r.getMealType()).isEqualTo("breakfast");
            assertThat(r.getEnergy()).isEqualByComparingTo("312");
            assertThat(r.getProtein()).isEqualByComparingTo("11.2");
            assertThat(r.getCarbohydrate()).isEqualByComparingTo("56.0");
            assertThat(r.getSugar()).isEqualByComparingTo("18.4");
            assertThat(r.getDietaryFiber()).isEqualByComparingTo("7.5");
            assertThat(r.getTotalFat()).isEqualByComparingTo("5.6");
            assertThat(r.getSaturatedFat()).isEqualByComparingTo("1.1");
            assertThat(r.getSodium()).isEqualByComparingTo("120");
            assertThat(r.getCholesterol()).isEqualByComparingTo("0");
        }
    }

    @Test
    void sleep_session_parser_inlines_stages_in_order() throws IOException {
        HCSleepSessionRecordJsonParser p = new HCSleepSessionRecordJsonParser();
        try (InputStream in = fixture("interval-records.json");
                Stream<HCSleepSessionRecord> s = p.parse(in)) {
            HCSleepSessionRecord r = s.toList().get(0);
            assertThat(r.getTitle()).isEqualTo("Night sleep");
            assertThat(r.getNotes()).isEqualTo("Slept well.");
            assertThat(r.getStages()).extracting("stage").containsExactly("awake", "light", "deep", "rem", "light");
            assertThat(r.getStages().get(2).getStartTime())
                    .isBefore(r.getStages().get(2).getEndTime());
        }
    }

    @Test
    void exercise_session_parser_inlines_segments_and_laps() throws IOException {
        HCExerciseSessionRecordJsonParser p = new HCExerciseSessionRecordJsonParser();
        try (InputStream in = fixture("interval-records.json");
                Stream<HCExerciseSessionRecord> s = p.parse(in)) {
            HCExerciseSessionRecord r = s.toList().get(0);
            assertThat(r.getExerciseType()).isEqualTo("running");
            assertThat(r.getTitle()).isEqualTo("Morning run");
            assertThat(r.getSegments()).extracting("segmentType").containsExactly("running", "walking", "running");
            assertThat(r.getLaps()).hasSize(2);
            assertThat(r.getLaps().get(0).getLength()).isEqualByComparingTo("1000");
            assertThat(r.getLaps().get(1).getLength()).isEqualByComparingTo("1000");
        }
    }

    @Test
    void exercise_session_reads_the_totals_the_app_summed() throws IOException {
        String json =
                "{\"exerciseSession\":[{\"startTime\":\"2026-10-03T07:00:00.000\",\"endTime\":\"2026-10-03T07:40:00.000\","
                        + "\"startZoneOffset\":\"+03:00\",\"exerciseType\":\"biking\",\"totalDistance\":12500.5,"
                        + "\"totalActiveCalories\":300,\"heartRateAverage\":131,\"heartRateMinimum\":88,\"heartRateMaximum\":165}]}";
        try (InputStream in = new java.io.ByteArrayInputStream(json.getBytes(java.nio.charset.StandardCharsets.UTF_8));
                Stream<HCExerciseSessionRecord> s = new HCExerciseSessionRecordJsonParser().parse(in)) {
            HCExerciseSessionRecord r = s.toList().get(0);
            assertThat(r.getExerciseType()).isEqualTo("biking");
            assertThat(r.getTotalDistance()).isEqualByComparingTo("12500.5");
            assertThat(r.getTotalActiveCalories()).isEqualByComparingTo("300");
            assertThat(r.getHeartRateAverage()).isEqualByComparingTo("131");
            assertThat(r.getHeartRateMinimum()).isEqualByComparingTo("88");
            assertThat(r.getHeartRateMaximum()).isEqualByComparingTo("165");
        }
    }

    private static InputStream json(String body) {
        return new java.io.ByteArrayInputStream(body.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    @Test
    void cycle_tracking_records_parse_with_their_named_values() throws IOException {
        try (InputStream in =
                        json("{\"menstruationFlow\":[{\"time\":\"2026-10-03T08:00:00.000\",\"zoneOffset\":\"+03:00\","
                                + "\"flow\":\"medium\",\"metadata\":{\"id\":\"f-1\"}}]}");
                Stream<org.helex.forge.wearable.google.HCMenstruationFlowRecord> s =
                        new HCMenstruationFlowRecordJsonParser().parse(in)) {
            var r = s.toList().get(0);
            assertThat(r.getFlow()).isEqualTo("medium");
            assertThat(r.getZoneOffset()).isEqualTo("+03:00");
            assertThat(r.getTime()).isNotNull();
            assertThat(r.getMetadata().getId()).isEqualTo("f-1");
        }
        try (InputStream in = json("{\"menstruationPeriod\":[{\"startTime\":\"2026-10-03T00:00:00.000\","
                        + "\"endTime\":\"2026-10-07T23:59:00.000\",\"startZoneOffset\":\"+03:00\"}]}");
                Stream<org.helex.forge.wearable.google.HCMenstruationPeriodRecord> s =
                        new HCMenstruationPeriodRecordJsonParser().parse(in)) {
            var r = s.toList().get(0);
            assertThat(r.getStartTime()).isBefore(r.getEndTime());
            assertThat(r.getStartZoneOffset()).isEqualTo("+03:00");
        }
        try (InputStream in = json("{\"intermenstrualBleeding\":[{\"time\":\"2026-10-15T09:00:00.000\"}]}");
                Stream<org.helex.forge.wearable.google.HCIntermenstrualBleedingRecord> s =
                        new HCIntermenstrualBleedingRecordJsonParser().parse(in)) {
            assertThat(s.toList()).hasSize(1);
        }
        try (InputStream in =
                        json("{\"ovulationTest\":[{\"time\":\"2026-10-16T07:30:00.000\",\"result\":\"positive\"}]}");
                Stream<org.helex.forge.wearable.google.HCOvulationTestRecord> s =
                        new HCOvulationTestRecordJsonParser().parse(in)) {
            assertThat(s.toList().get(0).getResult()).isEqualTo("positive");
        }
    }

    private static InputStream fixture(String name) {
        InputStream in = HealthConnectParsersTest.class.getResourceAsStream("/fixtures/google/" + name);
        if (in == null) throw new IllegalStateException("fixture not found: " + name);
        return in;
    }

    /** Build a synthetic Health Connect steps export with n records. */
    private static byte[] synthSteps(int n) {
        StringBuilder sb = new StringBuilder(n * 200 + 4096);
        sb.append("{\"steps\":[");
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(',');
            int hh = i / 60 % 24;
            int mm = i % 60;
            sb.append("{\"startTime\":\"2024-01-15T").append(String.format("%02d:%02d:00.000", hh, mm));
            sb.append("\",\"endTime\":\"2024-01-15T").append(String.format("%02d:%02d:30.000", hh, mm));
            sb.append("\",\"count\":").append(50 + (i % 200)).append('}');
        }
        sb.append("]}");
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }
}
