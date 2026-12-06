package org.helex.forge.wearable.imp.apple;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.helex.forge.wearable.apple.HKElectrocardiogram;
import org.helex.forge.wearable.apple.HKMetadata;
import org.helex.forge.wearable.apple.HKQuantity;
import org.helex.forge.wearable.imp.WearableParser;

/**
 * One single-lead ECG recording in the CSV form Apple Health's export writes under {@code electrocardiograms/}: a
 * header block of {@code label,value} lines, then one voltage per line.
 *
 * <pre>
 * Recorded Date,2026-10-03 08:00:00 +0300
 * Classification,SinusRhythm
 * Symptoms,None
 * Software Version,2
 * Device,Watch7,1
 * Sample Rate,512 hertz
 * Average Heart Rate,72 count/min
 * HKExternalUUID,6F1C…
 * Lead,Lead I
 * Unit,µV
 *
 * -23.1
 * -24.0
 * …
 * </pre>
 *
 * <p>{@code Recorded Date} (Apple's export date pattern), {@code Sample Rate} and {@code Unit} are required; the rest
 * is optional. {@code Average Heart Rate} and {@code HKExternalUUID} are not in Apple's own files — the HelexEMR app
 * adds them (PHR.06) and they are kept when present. A {@code Name} or {@code Date of Birth} line, which Apple's
 * export carries, is read past and never stored: the subject comes from the upload. Header labels are matched in
 * English; a localised Apple export is refused with the line it could not read.
 *
 * <p>The voltages become {@link HKElectrocardiogram.VoltageMeasurements} in µV ({@code mV} and {@code V} are
 * converted), each with its time since the recording started ({@code index / sample rate}, in seconds).
 */
public class AppleEcgCsvParser implements WearableParser<HKElectrocardiogram> {

    /** The {@code Content-Type} profile an upload of this format carries ({@code text/csv; profile=apple-ecg}). */
    public static final String PROFILE = "apple-ecg";

    public static final String MICROVOLT = "µV";

    private static final Pattern LEADING_NUMBER = Pattern.compile("^\\s*(-?\\d+(?:\\.\\d+)?)\\s*(.*)$");
    private static final Pattern VOLTAGE_LINE = Pattern.compile("^\\s*-?\\d+(?:\\.\\d+)?\\s*$");
    private static final MathContext TIME = new MathContext(12, RoundingMode.HALF_UP);

    @Override
    public Stream<HKElectrocardiogram> parse(InputStream input) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
            return Stream.of(read(reader));
        }
    }

    private HKElectrocardiogram read(BufferedReader reader) throws IOException {
        Map<String, String> header = new LinkedHashMap<>();
        List<BigDecimal> voltages = new ArrayList<>();
        String line;
        int lineNo = 0;
        while ((line = reader.readLine()) != null) {
            lineNo++;
            if (lineNo == 1 && line.startsWith("﻿")) line = line.substring(1);
            String trimmed = line.strip();
            if (trimmed.isEmpty() || trimmed.equals(",")) continue;
            if (VOLTAGE_LINE.matcher(trimmed).matches()) {
                voltages.add(new BigDecimal(trimmed));
                continue;
            }
            if (!voltages.isEmpty()) {
                throw new IOException("Apple ECG CSV: line " + lineNo + " is not a voltage: '" + trimmed + "'");
            }
            int comma = trimmed.indexOf(',');
            if (comma <= 0) {
                throw new IOException("Apple ECG CSV: line " + lineNo + " is not a 'label,value' header line");
            }
            header.put(
                    trimmed.substring(0, comma).strip().toLowerCase(Locale.ROOT),
                    unquote(trimmed.substring(comma + 1)));
        }

        OffsetDateTime start = date(require(header, "recorded date"));
        BigDecimal sampleRate = leadingNumber(require(header, "sample rate"), "Sample Rate");
        if (sampleRate.signum() <= 0) {
            throw new IOException("Apple ECG CSV: Sample Rate must be positive");
        }
        BigDecimal toMicrovolt = microvoltFactor(require(header, "unit"));
        if (voltages.isEmpty()) {
            throw new IOException("Apple ECG CSV: no voltage lines after the header");
        }

        HKElectrocardiogram ecg = new HKElectrocardiogram();
        ecg.setUuid(UUID.randomUUID().toString());
        ecg.setStartDate(start);
        long durationNanos = BigDecimal.valueOf(voltages.size())
                .divide(sampleRate, TIME)
                .movePointRight(9)
                .setScale(0, RoundingMode.HALF_UP)
                .longValueExact();
        ecg.setEndDate(start.plusNanos(durationNanos));
        ecg.setSamplingFrequency(quantity(sampleRate, "Hz"));
        ecg.setNumberOfVoltageMeasurements(voltages.size());
        ecg.setClassification(header.get("classification"));
        ecg.setSymptomsStatus(header.get("symptoms"));
        ecg.setAlgorithmVersion(header.get("software version"));
        String averageHeartRate = header.get("average heart rate");
        if (averageHeartRate != null && !averageHeartRate.isBlank()) {
            ecg.setAverageHeartRate(quantity(leadingNumber(averageHeartRate, "Average Heart Rate"), "count/min"));
        }

        List<HKElectrocardiogram.VoltageMeasurements> measurements = new ArrayList<>(voltages.size());
        for (int i = 0; i < voltages.size(); i++) {
            measurements.add(new HKElectrocardiogram.VoltageMeasurements()
                    .setTimeSinceSampleStart(
                            BigDecimal.valueOf(i).divide(sampleRate, TIME).stripTrailingZeros())
                    .setVoltage(quantity(voltages.get(i).multiply(toMicrovolt).stripTrailingZeros(), MICROVOLT)));
        }
        ecg.setVoltageMeasurements(measurements);

        List<HKMetadata.Entry> entries = new ArrayList<>();
        addEntry(entries, "HKExternalUUID", header.get("hkexternaluuid"));
        addEntry(entries, "HKDevice", header.get("device"));
        addEntry(entries, "HKElectrocardiogramLead", header.get("lead"));
        if (!entries.isEmpty()) {
            HKMetadata metadata = new HKMetadata();
            metadata.setEntry(entries);
            ecg.setMetadata(metadata);
        }
        return ecg;
    }

    private static String require(Map<String, String> header, String label) throws IOException {
        String v = header.get(label);
        if (v == null || v.isBlank()) {
            throw new IOException("Apple ECG CSV: required header '" + label + "' is missing");
        }
        return v;
    }

    private static OffsetDateTime date(String raw) throws IOException {
        try {
            return OffsetDateTime.parse(raw, AppleHealthExportXmlParser.APPLE_DATE);
        } catch (DateTimeParseException e) {
            throw new IOException("Apple ECG CSV: Recorded Date '" + raw + "' is not 'yyyy-MM-dd HH:mm:ss Z'", e);
        }
    }

    private static BigDecimal leadingNumber(String raw, String label) throws IOException {
        Matcher m = LEADING_NUMBER.matcher(raw);
        if (!m.matches()) {
            throw new IOException("Apple ECG CSV: " + label + " '" + raw + "' does not start with a number");
        }
        return new BigDecimal(m.group(1));
    }

    /** The factor that turns the file's voltages into µV. */
    private static BigDecimal microvoltFactor(String unit) throws IOException {
        return switch (unit.strip()) {
            case "µV", "μV", "uV", "microvolt", "microvolts" -> BigDecimal.ONE;
            case "mV" -> BigDecimal.valueOf(1_000);
            case "V" -> BigDecimal.valueOf(1_000_000);
            default -> throw new IOException("Apple ECG CSV: unknown voltage unit '" + unit + "'");
        };
    }

    private static HKQuantity quantity(BigDecimal value, String unit) {
        HKQuantity q = new HKQuantity();
        q.setValue(value);
        q.setUnit(unit);
        return q;
    }

    private static void addEntry(List<HKMetadata.Entry> entries, String key, String value) {
        if (value == null || value.isBlank()) return;
        HKMetadata.Entry e = new HKMetadata.Entry();
        e.setKey(key);
        e.setValue(value);
        entries.add(e);
    }

    /** {@code "Watch7,1"} → {@code Watch7,1}; a value is everything after the first comma, quotes removed. */
    private static String unquote(String v) {
        String s = v.strip();
        if (s.length() >= 2 && s.startsWith("\"") && s.endsWith("\"")) {
            s = s.substring(1, s.length() - 1).replace("\"\"", "\"");
        }
        return s;
    }
}
