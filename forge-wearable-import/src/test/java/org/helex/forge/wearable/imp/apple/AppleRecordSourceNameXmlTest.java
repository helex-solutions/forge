package org.helex.forge.wearable.imp.apple;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.apple.HKCategorySample;
import org.helex.forge.wearable.apple.HKCorrelation;
import org.helex.forge.wearable.apple.HKMetadata;
import org.helex.forge.wearable.apple.HKObject;
import org.helex.forge.wearable.apple.HKQuantitySample;
import org.helex.forge.wearable.apple.HKSleepAnalysis;
import org.junit.jupiter.api.Test;

/**
 * A record's {@code sourceName} — the app or device that wrote it — is kept as the {@code HKSourceName} metadata
 * entry, so a consumer can tell a watch's night from a ring's (PHR.08).
 */
class AppleRecordSourceNameXmlTest {

    private final AppleHealthExportXmlParser parser = new AppleHealthExportXmlParser();

    private List<Object> parse(String body) throws IOException {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<HealthData locale=\"en_US\">\n"
                + " <ExportDate value=\"2026-10-03 09:00:00 +0300\"/>\n" + body + "</HealthData>\n";
        try (Stream<Object> s = parser.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)))) {
            return s.toList();
        }
    }

    private static List<HKMetadata.Entry> entries(Object o) {
        HKMetadata md = ((HKObject) o).getMetadata();
        return md == null ? List.of() : md.getEntry();
    }

    @Test
    void sleep_record_keeps_its_source_before_its_own_metadata() throws IOException {
        List<Object> out = parse("""
                 <Record type="HKCategoryTypeIdentifierSleepAnalysis" sourceName="Apple Watch" startDate="2026-10-02 23:10:00 +0300" endDate="2026-10-03 01:00:00 +0300" value="HKCategoryValueSleepAnalysisAsleepCore">
                  <MetadataEntry key="HKTimeZone" value="Europe/Tallinn"/>
                 </Record>
                """);
        assertThat(out.get(0)).isInstanceOf(HKSleepAnalysis.class);
        assertThat(((HKSleepAnalysis) out.get(0)).getStage()).isEqualTo("asleepCore");
        assertThat(entries(out.get(0)))
                .extracting(HKMetadata.Entry::getKey, HKMetadata.Entry::getValue)
                .containsExactly(tuple("HKSourceName", "Apple Watch"), tuple("HKTimeZone", "Europe/Tallinn"));
    }

    @Test
    void quantity_correlation_and_generic_category_keep_their_source() throws IOException {
        List<Object> out = parse("""
                 <Record type="HKQuantityTypeIdentifierHeartRate" sourceName="Oura" unit="count/min" startDate="2026-10-03 08:00:00 +0300" endDate="2026-10-03 08:00:00 +0300" value="61"/>
                 <Correlation type="HKCorrelationTypeIdentifierBloodPressure" sourceName="Omron" startDate="2026-10-03 08:00:00 +0300" endDate="2026-10-03 08:00:00 +0300">
                  <Record type="HKQuantityTypeIdentifierBloodPressureSystolic" sourceName="Omron" unit="mmHg" startDate="2026-10-03 08:00:00 +0300" endDate="2026-10-03 08:00:00 +0300" value="128"/>
                 </Correlation>
                 <Record type="HKCategoryTypeIdentifierMindfulSession" sourceName="iPhone" startDate="2026-10-03 08:00:00 +0300" endDate="2026-10-03 08:10:00 +0300" value="HKCategoryValueNotApplicable"/>
                """);
        assertThat(out.get(0)).isInstanceOf(HKQuantitySample.class);
        assertThat(entries(out.get(0))).extracting(HKMetadata.Entry::getValue).containsExactly("Oura");
        assertThat(out.get(1)).isInstanceOf(HKCorrelation.class);
        assertThat(entries(out.get(1))).extracting(HKMetadata.Entry::getValue).containsExactly("Omron");
        assertThat(entries(((HKCorrelation) out.get(1)).getObjects().get(0)))
                .extracting(HKMetadata.Entry::getValue)
                .containsExactly("Omron");
        // The generic category's raw value, stashed before its children are read, is kept beside the source.
        assertThat(out.get(2)).isInstanceOf(HKCategorySample.class);
        assertThat(entries(out.get(2)))
                .extracting(HKMetadata.Entry::getKey, HKMetadata.Entry::getValue)
                .containsExactly(
                        tuple("HKCategoryRawValue", "HKCategoryValueNotApplicable"), tuple("HKSourceName", "iPhone"));
    }

    @Test
    void a_record_without_a_source_has_no_source_entry() throws IOException {
        List<Object> out = parse("""
                 <Record type="HKCategoryTypeIdentifierSleepAnalysis" startDate="2026-10-02 23:10:00 +0300" endDate="2026-10-03 01:00:00 +0300" value="HKCategoryValueSleepAnalysisInBed"/>
                """);
        assertThat(((HKSleepAnalysis) out.get(0)).getMetadata()).isNull();
    }
}
