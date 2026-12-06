package org.helex.forge.wearable.imp.apple;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.helex.forge.wearable.apple.HKElectrocardiogram;
import org.helex.forge.wearable.apple.HKMetadata;
import org.junit.jupiter.api.Test;

class AppleEcgCsvParserTest {

    private final AppleEcgCsvParser parser = new AppleEcgCsvParser();

    /** 30 s at 512 Hz, as the HelexEMR app writes it (PHR.06): Apple's header plus average heart rate and UUID. */
    private static String appCsv(int samples) {
        String voltages = IntStream.range(0, samples)
                .mapToObj(i -> i % 2 == 0 ? "-23.5" : "102")
                .collect(Collectors.joining("\n"));
        return """
                Recorded Date,2026-10-03 08:00:00 +0300
                Classification,SinusRhythm
                Symptoms,None
                Software Version,2
                Device,"Watch7,1"
                Sample Rate,512 hertz
                Average Heart Rate,72 count/min
                HKExternalUUID,6F1C-ECG
                Lead,Lead I
                Unit,µV

                """ + voltages + "\n";
    }

    private HKElectrocardiogram parse(String csv) throws IOException {
        try (var stream = parser.parse(new ByteArrayInputStream(csv.getBytes(StandardCharsets.UTF_8)))) {
            List<HKElectrocardiogram> all = stream.toList();
            assertThat(all).hasSize(1);
            return all.get(0);
        }
    }

    @Test
    void reads_the_recording_header() throws IOException {
        HKElectrocardiogram ecg = parse(appCsv(15_360));
        assertThat(ecg.getStartDate()).isEqualTo(OffsetDateTime.parse("2026-10-03T08:00:00+03:00"));
        // 15 360 samples at 512 Hz = exactly 30 s.
        assertThat(ecg.getEndDate()).isEqualTo(OffsetDateTime.parse("2026-10-03T08:00:30+03:00"));
        assertThat(ecg.getClassification()).isEqualTo("SinusRhythm");
        assertThat(ecg.getSymptomsStatus()).isEqualTo("None");
        assertThat(ecg.getAlgorithmVersion()).isEqualTo("2");
        assertThat(ecg.getSamplingFrequency().getValue()).isEqualByComparingTo("512");
        assertThat(ecg.getSamplingFrequency().getUnit()).isEqualTo("Hz");
        assertThat(ecg.getAverageHeartRate().getValue()).isEqualByComparingTo("72");
        assertThat(ecg.getAverageHeartRate().getUnit()).isEqualTo("count/min");
        assertThat(ecg.getNumberOfVoltageMeasurements()).isEqualTo(15_360);
        assertThat(ecg.getUuid()).isNotBlank();
        assertThat(ecg.getMetadata().getEntry())
                .extracting(HKMetadata.Entry::getKey, HKMetadata.Entry::getValue)
                .containsExactly(
                        org.assertj.core.groups.Tuple.tuple("HKExternalUUID", "6F1C-ECG"),
                        org.assertj.core.groups.Tuple.tuple("HKDevice", "Watch7,1"),
                        org.assertj.core.groups.Tuple.tuple("HKElectrocardiogramLead", "Lead I"));
    }

    @Test
    void keeps_every_voltage_in_microvolts_with_its_time() throws IOException {
        HKElectrocardiogram ecg = parse(appCsv(15_360));
        List<HKElectrocardiogram.VoltageMeasurements> v = ecg.getVoltageMeasurements();
        assertThat(v).hasSize(15_360);
        assertThat(v.get(0).getTimeSinceSampleStart()).isEqualByComparingTo(BigDecimal.ZERO);
        assertThat(v.get(0).getVoltage().getValue()).isEqualByComparingTo("-23.5");
        assertThat(v.get(0).getVoltage().getUnit()).isEqualTo("µV");
        // 1 / 512 s = 0.001953125 s, exact.
        assertThat(v.get(1).getTimeSinceSampleStart()).isEqualByComparingTo("0.001953125");
        assertThat(v.get(15_359).getTimeSinceSampleStart()).isEqualByComparingTo("29.998046875");
    }

    @Test
    void reads_past_the_name_and_birth_date_of_an_apple_export_and_converts_millivolts() throws IOException {
        String apple = """
                Name,Anna Example
                Date of Birth,"1 Jan 1980"
                Recorded Date,2026-10-03 08:00:00 +0300
                Classification,Sinus Rhythm
                Symptoms,
                Software Version,2
                Device,Watch7,1
                Sample Rate,512 hertz
                ,
                Lead,Lead I
                Unit,mV
                ,
                -0.0235
                0.102
                """;
        HKElectrocardiogram ecg = parse(apple);
        assertThat(ecg.getVoltageMeasurements())
                .extracting(m -> m.getVoltage().getValue().stripTrailingZeros().toPlainString())
                .containsExactly("-23.5", "102");
        assertThat(ecg.getAverageHeartRate()).isNull();
        // An unquoted "Watch7,1" keeps everything after the first comma.
        assertThat(ecg.getMetadata().getEntry())
                .anyMatch(e -> "HKDevice".equals(e.getKey()) && "Watch7,1".equals(e.getValue()));
        // Personal data in Apple's header is never carried into the record.
        assertThat(ecg.getMetadata().getEntry())
                .noneMatch(e -> e.getValue().contains("Anna") || e.getValue().contains("1980"));
    }

    @Test
    void refuses_a_file_without_sample_rate() {
        String csv = appCsv(4).replace("Sample Rate,512 hertz\n", "");
        assertThatThrownBy(() -> parse(csv)).isInstanceOf(IOException.class).hasMessageContaining("sample rate");
    }

    @Test
    void refuses_an_unknown_unit_and_a_bad_date() {
        assertThatThrownBy(() -> parse(appCsv(4).replace("Unit,µV", "Unit,furlongs")))
                .isInstanceOf(IOException.class)
                .hasMessageContaining("unknown voltage unit");
        assertThatThrownBy(() -> parse(appCsv(4).replace("2026-10-03 08:00:00 +0300", "3.10.2026")))
                .isInstanceOf(IOException.class)
                .hasMessageContaining("Recorded Date");
    }

    @Test
    void refuses_text_inside_the_voltages_with_its_line_number() {
        String csv = appCsv(4) + "oops\n";
        assertThatThrownBy(() -> parse(csv)).isInstanceOf(IOException.class).hasMessageContaining("line 16");
    }

    @Test
    void refuses_a_header_without_voltages() {
        String csv = appCsv(0);
        assertThatThrownBy(() -> parse(csv)).isInstanceOf(IOException.class).hasMessageContaining("no voltage lines");
    }
}
