package org.helex.forge.wearable.imp.google;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.google.HCDecoders.decodeMetadata;
import static org.helex.forge.wearable.imp.google.HCDecoders.decodeQuantity;
import static org.helex.forge.wearable.imp.google.HCDecoders.text;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.google.HCBloodPressureRecord;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Health Connect Toolbox export's {@code bloodPressure}
 * section.
 *
 * <pre>
 *   {
 *     "bloodPressure": [
 *       { "time": "...", "zoneOffset": "+02:00",
 *         "systolic":  { "value": 120, "unit": "mmHg" },
 *         "diastolic": { "value": 80,  "unit": "mmHg" },
 *         "bodyPosition":        "sitting-down",
 *         "measurementLocation": "left-upper-arm",
 *         "metadata": { ... } }
 *     ]
 *   }
 * </pre>
 *
 * <p>The two coded qualifiers ({@code bodyPosition}, {@code measurementLocation})
 * pass through verbatim; their value sets are bound on the LogicalModel.
 */
public final class HCBloodPressureRecordJsonParser implements WearableParser<HCBloodPressureRecord> {

    @Override
    public Stream<HCBloodPressureRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, HCBloodPressureRecordJsonParser::decode, "bloodPressure");
    }

    static HCBloodPressureRecord decode(JsonNode n) {
        HCBloodPressureRecord r = new HCBloodPressureRecord();
        r.setTime(JsonStreamingHelpers.parseLocalDateTime(text(n, "time")));
        r.setZoneOffset(text(n, "zoneOffset"));
        r.setMetadata(decodeMetadata(n.get("metadata")));
        r.setSystolic(decodeQuantity(n.get("systolic"), "mmHg"));
        r.setDiastolic(decodeQuantity(n.get("diastolic"), "mmHg"));
        r.setBodyPosition(text(n, "bodyPosition"));
        r.setMeasurementLocation(text(n, "measurementLocation"));
        return r;
    }
}
