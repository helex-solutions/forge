package org.helex.forge.wearable.imp.apple;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import org.helex.forge.wearable.apple.HKActivitySummary;
import org.helex.forge.wearable.apple.HKCategorySample;
import org.helex.forge.wearable.apple.HKCharacteristic;
import org.helex.forge.wearable.apple.HKCorrelation;
import org.helex.forge.wearable.apple.HKQuantitySample;
import org.helex.forge.wearable.apple.HKSleepAnalysis;
import org.helex.forge.wearable.apple.HKWorkout;
import org.helex.forge.wearable.apple.HKWorkoutRoute;
import org.junit.jupiter.api.Test;

class AppleHealthExportXmlParserTest {

    private final AppleHealthExportXmlParser parser = new AppleHealthExportXmlParser();

    // ─── overall shape ───────────────────────────────────────────────────

    @Test
    void parses_all_top_level_apple_export_shapes() throws IOException {
        try (InputStream in = fixture();
                Stream<Object> stream = parser.parse(in)) {
            List<Object> samples = stream.toList();

            // Expected emit count:
            //   1 HKCharacteristic (from <Me>)
            //   4 HKQuantitySample (heartRate, bodyMass, stepCount, sleepingWristTemp)
            //   1 HKSleepAnalysis  (typed sleep stage)
            //   1 HKCategorySample (mindfulness — generic)
            //   1 HKCorrelation    (blood pressure with 2 inner objects)
            //   1 HKActivitySummary
            //   1 HKWorkout
            //   1 HKWorkoutRoute   (side-emitted from inside the Workout)
            assertThat(samples).hasSize(11);
        }
    }

    @Test
    void parser_streams_lazily_for_callback_consumers() throws IOException {
        try (InputStream in = fixture()) {
            AtomicInteger seen = new AtomicInteger();
            parser.parse(in, sample -> seen.incrementAndGet());
            assertThat(seen.get()).isEqualTo(11);
        }
    }

    // ─── HKCharacteristic from <Me> ──────────────────────────────────────

    @Test
    void emits_HKCharacteristic_from_Me_element() throws IOException {
        try (InputStream in = fixture();
                Stream<Object> stream = parser.parse(in)) {
            HKCharacteristic c = stream.filter(o -> o instanceof HKCharacteristic)
                    .map(o -> (HKCharacteristic) o)
                    .findFirst()
                    .orElseThrow();
            assertThat(c.getDateOfBirth()).isEqualTo(LocalDate.of(1990, 1, 15));
            assertThat(c.getBiologicalSex()).isEqualTo("male");
            assertThat(c.getBloodType()).isEqualTo("oPositive");
            assertThat(c.getFitzpatrickSkinType()).isEqualTo("III");
        }
    }

    // ─── HKQuantitySample (existing behaviour) ───────────────────────────

    @Test
    void heart_rate_sample_carries_motion_context_and_user_entered_flag() throws IOException {
        try (InputStream in = fixture();
                Stream<Object> stream = parser.parse(in)) {
            HKQuantitySample hr = stream.filter(o -> o instanceof HKQuantitySample)
                    .map(o -> (HKQuantitySample) o)
                    .filter(s -> "heartRate".equals(s.getQuantityType()))
                    .findFirst()
                    .orElseThrow();
            assertThat(hr.getQuantity().getValue()).isEqualByComparingTo(new BigDecimal("72"));
            assertThat(hr.getQuantity().getUnit()).isEqualTo("count/min");
            assertThat(hr.getMetadata().getHeartRateMotionContext()).isEqualTo(1);
            assertThat(hr.getMetadata().getWasUserEntered()).isFalse();
        }
    }

    @Test
    void body_mass_carries_user_entered_true() throws IOException {
        try (InputStream in = fixture();
                Stream<Object> stream = parser.parse(in)) {
            HKQuantitySample bw = stream.filter(o -> o instanceof HKQuantitySample)
                    .map(o -> (HKQuantitySample) o)
                    .filter(s -> "bodyMass".equals(s.getQuantityType()))
                    .findFirst()
                    .orElseThrow();
            assertThat(bw.getMetadata().getWasUserEntered()).isTrue();
            assertThat(bw.getQuantity().getValue()).isEqualByComparingTo(new BigDecimal("78.5"));
            assertThat(bw.getQuantity().getUnit()).isEqualTo("kg");
        }
    }

    @Test
    void unrecognised_metadata_keys_land_in_the_open_entry_bag() throws IOException {
        try (InputStream in = fixture();
                Stream<Object> stream = parser.parse(in)) {
            HKQuantitySample temp = stream.filter(o -> o instanceof HKQuantitySample)
                    .map(o -> (HKQuantitySample) o)
                    .filter(s -> "appleSleepingWristTemperature".equals(s.getQuantityType()))
                    .findFirst()
                    .orElseThrow();
            assertThat(temp.getMetadata().getDeviceSerialNumber()).isEqualTo("FNXXXXXXXXX1");
            assertThat(temp.getMetadata().getEntry())
                    .extracting("key", "value")
                    .containsExactly(
                            tuple("HKSourceName", "Apple Watch"),
                            tuple("HKMetadataKeyAppleSleepingWristTemperatureBaseline", "36.8"));
        }
    }

    // ─── HKSleepAnalysis ─────────────────────────────────────────────────

    @Test
    void emits_HKSleepAnalysis_with_resolved_stage_code() throws IOException {
        try (InputStream in = fixture();
                Stream<Object> stream = parser.parse(in)) {
            HKSleepAnalysis sleep = stream.filter(o -> o instanceof HKSleepAnalysis)
                    .map(o -> (HKSleepAnalysis) o)
                    .findFirst()
                    .orElseThrow();
            assertThat(sleep.getStage()).isEqualTo("asleepDeep");
            assertThat(sleep.getCategoryType()).isEqualTo("sleepAnalysis");
        }
    }

    // ─── generic HKCategorySample (mindfulness etc.) ─────────────────────

    @Test
    void emits_generic_HKCategorySample_for_non_sleep_records() throws IOException {
        try (InputStream in = fixture();
                Stream<Object> stream = parser.parse(in)) {
            // The mindfulness sample has integer value "0" — the typed `value`
            // field on HKCategorySample receives that. Sleep samples use
            // HKSleepAnalysis (the typed subclass) and don't show up here.
            List<HKCategorySample> generics = stream.filter(
                            o -> o instanceof HKCategorySample && !(o instanceof HKSleepAnalysis))
                    .map(o -> (HKCategorySample) o)
                    .toList();
            assertThat(generics).hasSize(1);
            HKCategorySample mindful = generics.get(0);
            assertThat(mindful.getCategoryType()).isEqualTo("mindfulSession");
            assertThat(mindful.getValue()).isEqualTo(0);
        }
    }

    // ─── HKCorrelation ───────────────────────────────────────────────────

    @Test
    void emits_HKCorrelation_with_inner_records_as_objects() throws IOException {
        try (InputStream in = fixture();
                Stream<Object> stream = parser.parse(in)) {
            HKCorrelation bp = stream.filter(o -> o instanceof HKCorrelation)
                    .map(o -> (HKCorrelation) o)
                    .findFirst()
                    .orElseThrow();
            assertThat(bp.getCorrelationType()).isEqualTo("bloodPressure");
            assertThat(bp.getObjects()).hasSize(2);
            assertThat(bp.getObjects())
                    .extracting("quantityType")
                    .containsExactly("bloodPressureSystolic", "bloodPressureDiastolic");
            // Metadata in the correlation envelope (HKMetadataKeyWasUserEntered=1)
            // landed in the correlation's open entry bag — non-quantity samples
            // don't get the typed-shortcut treatment.
            assertThat(bp.getMetadata().getEntry())
                    .extracting("key", "value")
                    .containsExactly(tuple("HKSourceName", "iPhone"), tuple("HKMetadataKeyWasUserEntered", "1"));
        }
    }

    // ─── HKActivitySummary ───────────────────────────────────────────────

    @Test
    void emits_HKActivitySummary_with_three_rings() throws IOException {
        try (InputStream in = fixture();
                Stream<Object> stream = parser.parse(in)) {
            HKActivitySummary as = stream.filter(o -> o instanceof HKActivitySummary)
                    .map(o -> (HKActivitySummary) o)
                    .findFirst()
                    .orElseThrow();
            assertThat(as.getDate()).isEqualTo(LocalDate.of(2024, 1, 15));
            assertThat(as.getActiveEnergyBurned().getCurrent()).isEqualByComparingTo("350");
            assertThat(as.getActiveEnergyBurned().getGoal()).isEqualByComparingTo("500");
            assertThat(as.getActiveEnergyBurned().getUnit()).isEqualTo("kcal");
            assertThat(as.getAppleExerciseTime().getCurrent()).isEqualByComparingTo("25");
            assertThat(as.getAppleStandHours().getCurrent()).isEqualByComparingTo("10");
        }
    }

    // ─── HKWorkout + WorkoutEvent embedding + WorkoutRoute side-emit ─────

    @Test
    void HKWorkout_embeds_workout_events_and_metadata() throws IOException {
        try (InputStream in = fixture();
                Stream<Object> stream = parser.parse(in)) {
            HKWorkout w = stream.filter(o -> o instanceof HKWorkout)
                    .map(o -> (HKWorkout) o)
                    .findFirst()
                    .orElseThrow();
            assertThat(w.getWorkoutActivityType()).isEqualTo("running");
            assertThat(w.getDuration()).isEqualByComparingTo(new BigDecimal("1950.0"));
            assertThat(w.getTotalDistance().getValue()).isEqualByComparingTo("5.2");
            assertThat(w.getTotalEnergyBurned().getUnit()).isEqualTo("kcal");

            // Two embedded WorkoutEvents — order preserved.
            assertThat(w.getWorkoutEvents()).hasSize(2);
            assertThat(w.getWorkoutEvents()).extracting("type").containsExactly("lap", "pause");
            assertThat(w.getWorkoutEvents().get(0).getDateInterval().getStart()).isNotNull();

            // Embedded MetadataEntry stays in the workout's open entry bag.
            assertThat(w.getMetadata().getEntry())
                    .extracting("key", "value")
                    .containsExactly(tuple("HKSourceName", "Apple Watch"), tuple("HKIndoorWorkout", "0"));
        }
    }

    @Test
    void HKWorkoutRoute_is_side_emitted_with_link_to_parent_workout() throws IOException {
        try (InputStream in = fixture();
                Stream<Object> stream = parser.parse(in)) {
            List<Object> samples = stream.toList();

            // Find the parent workout and the route, then verify the link.
            HKWorkout w = samples.stream()
                    .filter(o -> o instanceof HKWorkout)
                    .map(o -> (HKWorkout) o)
                    .findFirst()
                    .orElseThrow();
            HKWorkoutRoute r = samples.stream()
                    .filter(o -> o instanceof HKWorkoutRoute)
                    .map(o -> (HKWorkoutRoute) o)
                    .findFirst()
                    .orElseThrow();

            assertThat(r.getParentWorkoutUuid()).isEqualTo(w.getUuid());
            assertThat(r.getGpxFileReference()).isEqualTo("/workout-routes/route_2024-01-15_6.00am.gpx");
            // The route's start/end are inherited from <WorkoutRoute>'s attributes.
            assertThat(r.getStartDate()).isEqualTo(w.getStartDate());
            assertThat(r.getEndDate()).isEqualTo(w.getEndDate());
        }
    }

    @Test
    void workout_appears_in_stream_before_its_routes() throws IOException {
        // The side-emit queue MUST surface the workout first and the routes
        // afterwards on subsequent calls — not the other way around.
        try (InputStream in = fixture();
                Stream<Object> stream = parser.parse(in)) {
            List<Object> samples = stream.toList();
            int wIdx = -1;
            int rIdx = -1;
            for (int i = 0; i < samples.size(); i++) {
                if (samples.get(i) instanceof HKWorkout) wIdx = i;
                else if (samples.get(i) instanceof HKWorkoutRoute) rIdx = i;
            }
            assertThat(wIdx).isGreaterThanOrEqualTo(0);
            assertThat(rIdx).isGreaterThanOrEqualTo(0);
            assertThat(wIdx).isLessThan(rIdx);
        }
    }

    // ─── streaming guarantees still hold ─────────────────────────────────

    @Test
    void streams_a_synthetic_large_input_without_loading_it_all() throws IOException {
        int n = 50_000;
        byte[] big = buildSyntheticExport(n);
        AtomicInteger seen = new AtomicInteger();
        try (InputStream in = new ByteArrayInputStream(big);
                Stream<Object> stream = parser.parse(in)) {
            stream.forEach(o -> seen.incrementAndGet());
        }
        assertThat(seen.get()).isEqualTo(n);
    }

    // ─── helpers ─────────────────────────────────────────────────────────

    private InputStream fixture() {
        InputStream in = getClass().getResourceAsStream("/fixtures/apple/tiny-export.xml");
        if (in == null) throw new IllegalStateException("fixture not found");
        return in;
    }

    private static byte[] buildSyntheticExport(int n) {
        StringBuilder sb = new StringBuilder(n * 200 + 4096);
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        sb.append("<HealthData locale=\"en_US\">\n");
        sb.append("  <ExportDate value=\"2024-01-15 09:00:00 +0000\"/>\n");
        for (int i = 0; i < n; i++) {
            sb.append("  <Record type=\"HKQuantityTypeIdentifierHeartRate\" ")
                    .append("sourceName=\"Apple Watch\" unit=\"count/min\" ")
                    .append("startDate=\"2024-01-15 08:")
                    .append(String.format("%02d:00 +0000", i % 60))
                    .append("\" endDate=\"2024-01-15 08:")
                    .append(String.format("%02d:00 +0000", i % 60))
                    .append("\" value=\"")
                    .append(60 + (i % 30))
                    .append("\"/>\n");
        }
        sb.append("</HealthData>\n");
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }
}
