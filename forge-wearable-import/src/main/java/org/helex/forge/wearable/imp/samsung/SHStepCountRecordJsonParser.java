package org.helex.forge.wearable.imp.samsung;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamArrayAtPath;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.decimal;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.fillEnvelope;
import static org.helex.forge.wearable.imp.samsung.SHDecoders.integer;

import java.io.IOException;
import java.io.InputStream;
import java.util.stream.Stream;
import org.helex.forge.wearable.imp.WearableParser;
import org.helex.forge.wearable.samsung.SHStepCountRecord;
import tools.jackson.databind.JsonNode;

/**
 * Parser for the Samsung Health Data SDK export's {@code stepCount} section.
 *
 * <pre>
 *   {
 *     "stepCount": [
 *       { "uid": "…",
 *         "startTime": "2024-01-15T08:00:00.000+02:00",
 *         "endTime":   "2024-01-15T08:30:00.000+02:00",
 *         "zoneOffset": "+02:00",
 *         "count": 2143,
 *         "distanceMeters": 1456.7,
 *         "energyKcal": 87.5,
 *         "speedMetersPerSec": 0.81,
 *         "dataSource": { … },
 *         "device":     { … } }
 *     ]
 *   }
 * </pre>
 *
 * <p>Step records are interval samples; {@code startTime}/{@code endTime}
 * bound the bucket and {@code count} is the integer step total over that
 * window.
 */
public final class SHStepCountRecordJsonParser implements WearableParser<SHStepCountRecord> {

    @Override
    public Stream<SHStepCountRecord> parse(InputStream input) throws IOException {
        return streamArrayAtPath(input, SHStepCountRecordJsonParser::decode, "stepCount");
    }

    static SHStepCountRecord decode(JsonNode n) {
        SHStepCountRecord r = fillEnvelope(new SHStepCountRecord(), n);
        r.setCount(integer(n, "count"));
        r.setDistanceMeters(decimal(n, "distanceMeters"));
        r.setEnergyKcal(decimal(n, "energyKcal"));
        r.setSpeedMetersPerSec(decimal(n, "speedMetersPerSec"));
        return r;
    }
}
