package org.helex.forge.wearable.imp.samsung;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.decimal;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.fillEnvelope;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.imp.WearableParser;
import org.helex.forge.wearable.samsung.SHBodyCompositionRecord;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Samsung Health Data SDK export's {@code bodyComposition}
 * section — the multi-value record produced by Samsung BIA scales (Galaxy
 * smart-scale, Galaxy Watch BIA, third-party scales paired through Samsung
 * Health). A single measurement carries weight + body-fat % + lean mass +
 * water % + BMI + BMR; the record is one moment in time.
 *
 * <pre>
 *   {
 *     "bodyComposition": [
 *       { "uid": "…",
 *         "startTime": "2024-01-15T07:30:00.000+02:00",
 *         "endTime":   "2024-01-15T07:30:00.000+02:00",
 *         "zoneOffset": "+02:00",
 *         "weight": 78.5,
 *         "bodyFatPercent": 22.5,
 *         "skeletalMuscleMass": 31.7,
 *         "bodyWaterPercent": 56.2,
 *         "bodyMassIndex":     24.2,
 *         "basalMetabolicRate": 1640,
 *         "fatMass":     17.7,
 *         "fatFreeMass": 60.8 }
 *     ]
 *   }
 * </pre>
 */
public final class SHBodyCompositionRecordJsonParser implements WearableParser<SHBodyCompositionRecord> {

    @Override
    public Stream<SHBodyCompositionRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, SHBodyCompositionRecordJsonParser::decode, "bodyComposition");
    }

    static SHBodyCompositionRecord decode(JsonNode n) {
        SHBodyCompositionRecord r = fillEnvelope(new SHBodyCompositionRecord(), n);
        r.setWeight(decimal(n, "weight"));
        r.setBodyFatPercent(decimal(n, "bodyFatPercent"));
        r.setSkeletalMuscleMass(decimal(n, "skeletalMuscleMass"));
        r.setBodyWaterPercent(decimal(n, "bodyWaterPercent"));
        r.setBodyMassIndex(decimal(n, "bodyMassIndex"));
        r.setBasalMetabolicRate(decimal(n, "basalMetabolicRate"));
        r.setFatMass(decimal(n, "fatMass"));
        r.setFatFreeMass(decimal(n, "fatFreeMass"));
        return r;
    }
}
