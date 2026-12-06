package org.helex.forge.wearable.imp.polar;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.polar.PolarExercise;
import org.helex.forge.wearable.polar.PolarSampleSet;
import org.junit.jupiter.api.Test;

class PolarTrainingJsonParserTest {

    @Test
    void training_day_yields_two_exercises_and_their_sample_sets() throws IOException {
        PolarTrainingJsonParser parser = new PolarTrainingJsonParser();
        try (InputStream in = fixture("training-day.json");
                Stream<Object> s = parser.parse(in)) {
            List<Object> records = s.toList();

            List<PolarExercise> exercises = records.stream()
                    .filter(PolarExercise.class::isInstance)
                    .map(PolarExercise.class::cast)
                    .toList();
            List<PolarSampleSet> sampleSets = records.stream()
                    .filter(PolarSampleSet.class::isInstance)
                    .map(PolarSampleSet.class::cast)
                    .toList();

            // Two exercises; first has HR + altitude runs, second has HR only → 3 sample sets.
            assertThat(exercises).hasSize(2);
            assertThat(sampleSets).hasSize(3);
        }
    }

    @Test
    void exercise_summary_fields_decode() throws IOException {
        PolarTrainingJsonParser parser = new PolarTrainingJsonParser();
        try (InputStream in = fixture("training-day.json");
                Stream<Object> s = parser.parse(in)) {
            PolarExercise run = s.filter(PolarExercise.class::isInstance)
                    .map(PolarExercise.class::cast)
                    .filter(e -> "aQlC83".equals(e.getId()))
                    .findFirst()
                    .orElseThrow();

            assertThat(run.getDevice()).isEqualTo("Polar Vantage V3");
            assertThat(run.getDeviceId()).isEqualTo("1111AAAA");
            assertThat(run.getSport()).isEqualTo("RUNNING");
            assertThat(run.getCalories()).isEqualTo(118);
            assertThat(run.getDistance()).isEqualByComparingTo(new BigDecimal("1893.0"));
            assertThat(run.getHeartRateAverage()).isEqualTo(142);
            assertThat(run.getHeartRateMaximum()).isEqualTo(178);
            assertThat(run.getTrainingLoad()).isEqualByComparingTo(new BigDecimal("47.5"));
            assertThat(run.getRunningIndex()).isEqualTo(51);
            assertThat(run.getHasRoute()).isTrue();
            assertThat(run.getDuration()).isEqualTo("PT10S");
            // start-time 17:00 local with +180min offset → +03:00.
            assertThat(run.getStartTime())
                    .isEqualTo(OffsetDateTime.of(2026, 6, 13, 17, 0, 0, 0, ZoneOffset.ofHours(3)));
            assertThat(run.getStartTimeUtcOffset()).isEqualTo(180);
        }
    }

    @Test
    void heart_rate_sample_set_is_run_packed_and_typed() throws IOException {
        PolarTrainingJsonParser parser = new PolarTrainingJsonParser();
        try (InputStream in = fixture("training-day.json");
                Stream<Object> s = parser.parse(in)) {
            PolarSampleSet hr = s.filter(PolarSampleSet.class::isInstance)
                    .map(PolarSampleSet.class::cast)
                    .filter(x -> "aQlC83".equals(x.getExerciseId()) && "HEART_RATE".equals(x.getSampleType()))
                    .findFirst()
                    .orElseThrow();

            assertThat(hr.getSampleTypeCode()).isEqualTo("0");
            assertThat(hr.getUnit()).isEqualTo("bpm");
            assertThat(hr.getRecordingRate()).isEqualTo(1);
            assertThat(hr.getStartTime()).isEqualTo(OffsetDateTime.of(2026, 6, 13, 17, 0, 0, 0, ZoneOffset.ofHours(3)));
            assertThat(hr.getValues())
                    .containsExactly(
                            bd(120), bd(123), bd(128), bd(134), bd(141), bd(150), bd(159), bd(168), bd(174), bd(178));
        }
    }

    @Test
    void unknown_or_blank_data_is_handled() {
        assertThat(PolarTrainingJsonParser.parseData(null)).isEmpty();
        assertThat(PolarTrainingJsonParser.parseData("")).isEmpty();
        assertThat(PolarTrainingJsonParser.parseData("120,,null,130")).containsExactly(bd(120), null, null, bd(130));
    }

    private static BigDecimal bd(int v) {
        return new BigDecimal(v);
    }

    private static InputStream fixture(String name) {
        InputStream in = PolarTrainingJsonParserTest.class.getResourceAsStream("/fixtures/polar/" + name);
        if (in == null) throw new IllegalStateException("fixture not found: " + name);
        return in;
    }
}
