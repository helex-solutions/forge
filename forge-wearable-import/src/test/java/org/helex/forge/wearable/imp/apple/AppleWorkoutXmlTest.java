package org.helex.forge.wearable.imp.apple;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.apple.HKMetadata;
import org.helex.forge.wearable.apple.HKWorkout;
import org.helex.forge.wearable.apple.HKWorkoutStatistics;
import org.junit.jupiter.api.Test;

/** PHR.09 — {@code <Workout>} with {@code <WorkoutStatistics>}, as newer Apple exports and the HelexEMR app write it. */
class AppleWorkoutXmlTest {

    private final AppleHealthExportXmlParser parser = new AppleHealthExportXmlParser();

    private HKWorkout parse(String body) throws IOException {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<HealthData locale=\"en_US\">\n"
                + " <ExportDate value=\"2026-10-03 09:00:00 +0300\"/>\n" + body + "</HealthData>\n";
        try (Stream<Object> s = parser.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)))) {
            List<Object> out = s.toList();
            assertThat(out).hasSize(1).first().isInstanceOf(HKWorkout.class);
            return (HKWorkout) out.get(0);
        }
    }

    @Test
    void statistics_give_the_totals_and_the_heart_rate() throws IOException {
        HKWorkout w = parse("""
                 <Workout workoutActivityType="HKWorkoutActivityTypeRunning" duration="40" durationUnit="min" sourceName="Apple Watch" startDate="2026-10-03 07:00:00 +0300" endDate="2026-10-03 07:40:00 +0300">
                  <MetadataEntry key="HKExternalUUID" value="W-1"/>
                  <WorkoutStatistics type="HKQuantityTypeIdentifierDistanceWalkingRunning" startDate="2026-10-03 07:00:00 +0300" endDate="2026-10-03 07:40:00 +0300" sum="6.2" unit="km"/>
                  <WorkoutStatistics type="HKQuantityTypeIdentifierActiveEnergyBurned" startDate="2026-10-03 07:00:00 +0300" endDate="2026-10-03 07:40:00 +0300" sum="410" unit="kcal"/>
                  <WorkoutStatistics type="HKQuantityTypeIdentifierHeartRate" startDate="2026-10-03 07:00:00 +0300" endDate="2026-10-03 07:40:00 +0300" average="142" minimum="96" maximum="171" unit="count/min"/>
                 </Workout>
                """);
        assertThat(w.getWorkoutActivityType()).isEqualTo("running");
        assertThat(w.getDuration()).isEqualByComparingTo("2400");
        assertThat(w.getTotalDistance().getValue()).isEqualByComparingTo("6.2");
        assertThat(w.getTotalDistance().getUnit()).isEqualTo("km");
        assertThat(w.getTotalEnergyBurned().getValue()).isEqualByComparingTo("410");
        assertThat(w.getWorkoutStatistics())
                .extracting(HKWorkoutStatistics::getQuantityType)
                .containsExactly("distanceWalkingRunning", "activeEnergyBurned", "heartRate");
        HKWorkoutStatistics hr = w.getWorkoutStatistics().get(2);
        assertThat(hr.getAverage()).isEqualByComparingTo("142");
        assertThat(hr.getMinimum()).isEqualByComparingTo("96");
        assertThat(hr.getMaximum()).isEqualByComparingTo("171");
        assertThat(hr.getUnit()).isEqualTo("count/min");
        assertThat(w.getMetadata().getEntry())
                .extracting(HKMetadata.Entry::getKey, HKMetadata.Entry::getValue)
                .containsExactly(tuple("HKSourceName", "Apple Watch"), tuple("HKExternalUUID", "W-1"));
    }

    @Test
    void legacy_total_attributes_win_over_statistics() throws IOException {
        HKWorkout w = parse("""
                 <Workout workoutActivityType="HKWorkoutActivityTypeCycling" duration="30" durationUnit="min" totalDistance="12.5" totalDistanceUnit="km" totalEnergyBurned="300" totalEnergyBurnedUnit="kcal" startDate="2026-10-03 07:00:00 +0300" endDate="2026-10-03 07:30:00 +0300">
                  <WorkoutStatistics type="HKQuantityTypeIdentifierDistanceCycling" sum="12.4" unit="km"/>
                 </Workout>
                """);
        assertThat(w.getTotalDistance().getValue()).isEqualByComparingTo("12.5");
        assertThat(w.getTotalEnergyBurned().getValue()).isEqualByComparingTo("300");
        assertThat(w.getWorkoutStatistics()).hasSize(1);
    }

    @Test
    void a_statistics_line_without_type_or_with_a_bad_number_is_tolerated() throws IOException {
        HKWorkout w = parse("""
                 <Workout workoutActivityType="HKWorkoutActivityTypeWalking" startDate="2026-10-03 07:00:00 +0300" endDate="2026-10-03 07:30:00 +0300">
                  <WorkoutStatistics sum="1" unit="km"/>
                  <WorkoutStatistics type="HKQuantityTypeIdentifierHeartRate" average="n/a" maximum="120" unit="count/min"/>
                 </Workout>
                """);
        assertThat(w.getWorkoutStatistics()).hasSize(1);
        assertThat(w.getWorkoutStatistics().get(0).getAverage()).isNull();
        assertThat(w.getWorkoutStatistics().get(0).getMaximum()).isEqualByComparingTo("120");
        assertThat(w.getTotalDistance()).isNull();
        assertThat(w.getMetadata()).isNull();
    }
}
