package org.helex.forge.wearable.imp.apple;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.apple.HKHeartbeatSeriesSample;
import org.helex.forge.wearable.apple.HKMetadata;
import org.helex.forge.wearable.apple.HKQuantitySample;
import org.junit.jupiter.api.Test;

/** PHR.07 — the {@code <HeartbeatSeries>} element the HelexEMR app writes into its Apple export XML. */
class AppleHeartbeatSeriesXmlTest {

    private final AppleHealthExportXmlParser parser = new AppleHealthExportXmlParser();

    private List<Object> parse(String body) throws IOException {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<HealthData locale=\"en_US\">\n"
                + " <ExportDate value=\"2026-10-03 09:00:00 +0300\"/>\n" + body + "</HealthData>\n";
        try (Stream<Object> s = parser.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)))) {
            return s.toList();
        }
    }

    @Test
    void parses_beats_their_gaps_and_the_metadata() throws IOException {
        List<Object> out = parse("""
                 <HeartbeatSeries sourceName="Apple Watch" startDate="2026-10-03 08:00:00 +0300" endDate="2026-10-03 08:01:00 +0300">
                  <MetadataEntry key="HKExternalUUID" value="HB-1"/>
                  <Beat t="0" gap="0"/>
                  <Beat t="0.812" gap="0"/>
                  <Beat t="1.63" gap="0"/>
                  <Beat t="4.98" gap="1"/>
                 </HeartbeatSeries>
                """);
        assertThat(out).hasSize(1).first().isInstanceOf(HKHeartbeatSeriesSample.class);
        HKHeartbeatSeriesSample s = (HKHeartbeatSeriesSample) out.get(0);
        assertThat(s.getStartDate()).isEqualTo(OffsetDateTime.parse("2026-10-03T08:00:00+03:00"));
        assertThat(s.getEndDate()).isEqualTo(OffsetDateTime.parse("2026-10-03T08:01:00+03:00"));
        assertThat(s.getCount()).isEqualTo(4);
        assertThat(s.getHeartbeats())
                .extracting(
                        b -> b.getTimeSinceSeriesStart().toPlainString(),
                        HKHeartbeatSeriesSample.Heartbeats::getPrecededByGap)
                .containsExactly(tuple("0", false), tuple("0.812", false), tuple("1.63", false), tuple("4.98", true));
        assertThat(s.getMetadata().getEntry())
                .extracting(HKMetadata.Entry::getKey, HKMetadata.Entry::getValue)
                .containsExactly(tuple("HKSourceName", "Apple Watch"), tuple("HKExternalUUID", "HB-1"));
    }

    @Test
    void sits_alongside_records_without_disturbing_them() throws IOException {
        List<Object> out = parse("""
                 <Record type="HKQuantityTypeIdentifierHeartRate" unit="count/min" startDate="2026-10-03 08:00:00 +0300" endDate="2026-10-03 08:00:00 +0300" value="71"/>
                 <HeartbeatSeries startDate="2026-10-03 08:00:00 +0300" endDate="2026-10-03 08:01:00 +0300">
                  <Beat t="0" gap="0"/>
                 </HeartbeatSeries>
                 <Record type="HKQuantityTypeIdentifierHeartRate" unit="count/min" startDate="2026-10-03 08:05:00 +0300" endDate="2026-10-03 08:05:00 +0300" value="72"/>
                """);
        assertThat(out).hasSize(3);
        assertThat(out.get(0)).isInstanceOf(HKQuantitySample.class);
        assertThat(out.get(1)).isInstanceOf(HKHeartbeatSeriesSample.class);
        assertThat(((HKHeartbeatSeriesSample) out.get(1)).getMetadata()).isNull();
        assertThat(out.get(2)).isInstanceOf(HKQuantitySample.class);
    }

    @Test
    void leaves_out_a_beat_without_a_numeric_time() throws IOException {
        HKHeartbeatSeriesSample s = (HKHeartbeatSeriesSample) parse("""
                 <HeartbeatSeries startDate="2026-10-03 08:00:00 +0300" endDate="2026-10-03 08:01:00 +0300">
                  <Beat t="0" gap="0"/>
                  <Beat gap="0"/>
                  <Beat t="oops" gap="0"/>
                  <Beat t="0.8" gap="0"/>
                 </HeartbeatSeries>
                """).get(0);
        assertThat(s.getCount()).isEqualTo(2);
    }
}
