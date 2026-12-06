package org.helex.forge.wearable.imp.samsung;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.decimal;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.fillEnvelope;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.imp.WearableParser;
import org.helex.forge.wearable.samsung.SHBloodPressureRecord;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Samsung Health Data SDK export's {@code bloodPressure}
 * section. Samsung emits systolic / diastolic as bare numerics in mmHg
 * (units are implicit per the SDK's data type definition).
 *
 * <pre>
 *   {
 *     "bloodPressure": [
 *       { "uid": "…",
 *         "startTime":  "2024-01-15T20:10:00.000+02:00",
 *         "endTime":    "2024-01-15T20:10:00.000+02:00",
 *         "zoneOffset": "+02:00",
 *         "systolic":  122,
 *         "diastolic": 78,
 *         "meanArterialPressure": 92.6,
 *         "pulseRate": 70,
 *         "measurementContext": "left-upper-arm" }
 *     ]
 *   }
 * </pre>
 */
public final class SHBloodPressureRecordJsonParser implements WearableParser<SHBloodPressureRecord> {

    @Override
    public Stream<SHBloodPressureRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, SHBloodPressureRecordJsonParser::decode, "bloodPressure");
    }

    static SHBloodPressureRecord decode(JsonNode n) {
        SHBloodPressureRecord r = fillEnvelope(new SHBloodPressureRecord(), n);
        r.setSystolic(decimal(n, "systolic"));
        r.setDiastolic(decimal(n, "diastolic"));
        r.setMeanArterialPressure(decimal(n, "meanArterialPressure"));
        r.setPulseRate(decimal(n, "pulseRate"));
        r.setMeasurementContext(text(n, "measurementContext"));
        return r;
    }
}
