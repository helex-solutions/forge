package org.helex.forge.wearable.imp.samsung;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.decimal;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.fillEnvelope;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.imp.WearableParser;
import org.helex.forge.wearable.samsung.SHBloodOxygenRecord;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Samsung Health Data SDK export's {@code bloodOxygen}
 * section (SpO₂). A measurement carries the spot oxygen-saturation value plus
 * optional min/max bounds (from continuous-monitoring sessions on Galaxy
 * Watches) and the simultaneous heart-rate reading.
 *
 * <pre>
 *   {
 *     "bloodOxygen": [
 *       { "uid": "…",
 *         "startTime": "2024-01-15T22:00:00.000+02:00",
 *         "endTime":   "2024-01-15T22:30:00.000+02:00",
 *         "zoneOffset": "+02:00",
 *         "oxygenSaturationPercent":    97.0,
 *         "minOxygenSaturationPercent": 95.0,
 *         "maxOxygenSaturationPercent": 99.0,
 *         "heartRateBpm": 62 }
 *     ]
 *   }
 * </pre>
 */
public final class SHBloodOxygenRecordJsonParser implements WearableParser<SHBloodOxygenRecord> {

    @Override
    public Stream<SHBloodOxygenRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, SHBloodOxygenRecordJsonParser::decode, "bloodOxygen");
    }

    static SHBloodOxygenRecord decode(JsonNode n) {
        SHBloodOxygenRecord r = fillEnvelope(new SHBloodOxygenRecord(), n);
        r.setOxygenSaturationPercent(decimal(n, "oxygenSaturationPercent"));
        r.setMinOxygenSaturationPercent(decimal(n, "minOxygenSaturationPercent"));
        r.setMaxOxygenSaturationPercent(decimal(n, "maxOxygenSaturationPercent"));
        r.setHeartRateBpm(decimal(n, "heartRateBpm"));
        return r;
    }
}
