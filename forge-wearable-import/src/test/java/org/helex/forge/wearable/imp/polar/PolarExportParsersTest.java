package org.helex.forge.wearable.imp.polar;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.polar.PolarContinuousHeartRate;
import org.helex.forge.wearable.polar.PolarDailyActivity;
import org.helex.forge.wearable.polar.PolarDailySamples;
import org.helex.forge.wearable.polar.PolarExercise;
import org.junit.jupiter.api.Test;

class PolarExportParsersTest {

    @Test
    void activity_export_folds_levels_and_emits_samples() throws IOException {
        try (InputStream in = fixture("export-activity.json");
                Stream<Object> s = new PolarActivityExportJsonParser().parse(in)) {
            List<Object> recs = s.toList();
            PolarDailyActivity a = recs.stream()
                    .filter(PolarDailyActivity.class::isInstance)
                    .map(PolarDailyActivity.class::cast)
                    .findFirst()
                    .orElseThrow();
            assertThat(a.getDate()).isEqualTo(LocalDate.of(2026, 6, 1));
            assertThat(a.getStepCount()).isEqualTo(7109);
            assertThat(a.getDistanceMeters()).isEqualByComparingTo(new BigDecimal("4933.8"));
            assertThat(a.getCalories()).isEqualTo(3350);
            assertThat(a.getSleepDurationSeconds()).isEqualTo(25260);
            assertThat(a.getInactivityAlertCount()).isEqualTo(3);
            // LIGHT 14400 + MODERATE 7200 + VIGOROUS 840 = 22440; SEDENTARY 38250.
            assertThat(a.getActiveSeconds()).isEqualTo(22440);
            assertThat(a.getSedentarySeconds()).isEqualTo(38250);

            PolarDailySamples ds = recs.stream()
                    .filter(PolarDailySamples.class::isInstance)
                    .map(PolarDailySamples.class::cast)
                    .findFirst()
                    .orElseThrow();
            assertThat(ds.getDate()).isEqualTo(LocalDate.of(2026, 6, 1));
            assertThat(ds.getMets()).hasSize(3);
            assertThat(ds.getMets().get(1).getSecondsFromMidnight()).isEqualTo(30);
            assertThat(ds.getMets().get(2).getValue()).isEqualByComparingTo("3.4");
            assertThat(ds.getSteps()).hasSize(3);
            assertThat(ds.getSteps().get(2).getValue()).isEqualByComparingTo("40");
        }
    }

    @Test
    void continuous_hr_export_emits_one_day_with_points() throws IOException {
        try (InputStream in = fixture("export-247ohr.json");
                Stream<PolarContinuousHeartRate> s = new PolarContinuousHeartRateJsonParser().parse(in)) {
            PolarContinuousHeartRate d = s.toList().getFirst();
            assertThat(d.getDate()).isEqualTo(LocalDate.of(2026, 6, 1));
            assertThat(d.getSamples()).hasSize(3);
            assertThat(d.getSamples().get(0).getSecondsFromDayStart()).isEqualTo(258);
            assertThat(d.getSamples().get(0).getHeartRate()).isEqualTo(50);
            assertThat(d.getSamples().get(2).getHeartRate()).isEqualTo(61);
        }
    }

    @Test
    void training_session_export_maps_to_exercise() throws IOException {
        try (InputStream in = fixture("export-training-session.json");
                Stream<PolarExercise> s = new PolarTrainingSessionExportJsonParser().parse(in)) {
            PolarExercise e = s.toList().getFirst();
            assertThat(e.getId()).isEqualTo("0e17b74c-test");
            assertThat(e.getDevice()).isEqualTo("Polar Vantage V3");
            assertThat(e.getDeviceId()).isEqualTo("D3370E2E");
            assertThat(e.getCalories()).isEqualTo(862);
            assertThat(e.getHeartRateAverage()).isEqualTo(52);
            assertThat(e.getHeartRateMaximum()).isEqualTo(100);
            assertThat(e.getSport()).isEqualTo("16");
            assertThat(e.getTrainingLoad()).isEqualByComparingTo(new BigDecimal("2.48647"));
            assertThat(e.getFatPercentage()).isEqualTo(81);
            assertThat(e.getDuration()).isEqualTo("PT8H53M33.359S");
            // 23:19:04 local with +120min offset → +02:00.
            assertThat(e.getStartTime()).isEqualTo(OffsetDateTime.of(2026, 5, 29, 23, 19, 4, 0, ZoneOffset.ofHours(2)));
        }
    }

    private static InputStream fixture(String name) {
        InputStream in = PolarExportParsersTest.class.getResourceAsStream("/fixtures/polar/" + name);
        if (in == null) throw new IllegalStateException("fixture not found: " + name);
        return in;
    }
}
