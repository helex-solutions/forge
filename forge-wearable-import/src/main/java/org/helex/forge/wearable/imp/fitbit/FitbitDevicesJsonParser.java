package org.helex.forge.wearable.imp.fitbit;

import static org.helex.forge.wearable.imp.JsonStreamingHelpers.streamTopLevelArray;

import java.io.IOException;
import java.io.InputStream;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.helex.forge.wearable.fitbit.FitbitDevice;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.imp.WearableParser;
import tools.jackson.databind.JsonNode;

/**
 * Parser for Fitbit's {@code GET /1/user/-/devices.json} response — a
 * top-level JSON array of device objects. One device per element; we stream
 * them so a user with many connected devices doesn't materialise the whole
 * array.
 *
 * <p>Field mapping:
 *
 * <pre>
 *   id              → FitbitDevice.id
 *   type            → FitbitDevice.type            (TRACKER | SCALE | UNKNOWN)
 *   deviceVersion   → FitbitDevice.deviceVersion
 *   mac             → FitbitDevice.mac
 *   battery         → FitbitDevice.battery         (High | Medium | Low | Empty)
 *   batteryLevel    → FitbitDevice.batteryLevel    (0–100)
 *   lastSyncTime    → FitbitDevice.lastSyncTime    (ISO local datetime, treated as UTC)
 *   features[]      → FitbitDevice.features        (GPS | HEART_RATE | …)
 * </pre>
 */
public final class FitbitDevicesJsonParser implements WearableParser<FitbitDevice> {

    @Override
    public Stream<FitbitDevice> parse(InputStream input) throws IOException {
        return streamTopLevelArray(input, FitbitDevicesJsonParser::decode);
    }

    static FitbitDevice decode(JsonNode n) {
        FitbitDevice d = new FitbitDevice();
        d.setId(text(n, "id"));
        d.setType(text(n, "type"));
        d.setDeviceVersion(text(n, "deviceVersion"));
        d.setMac(text(n, "mac"));
        d.setBattery(text(n, "battery"));
        if (n.hasNonNull("batteryLevel")) {
            d.setBatteryLevel(n.get("batteryLevel").asInt(0));
        }
        OffsetDateTime sync = JsonStreamingHelpers.parseLocalDateTime(text(n, "lastSyncTime"));
        d.setLastSyncTime(sync);
        JsonNode features = n.get("features");
        if (features != null && features.isArray()) {
            List<String> list = new ArrayList<>(features.size());
            features.forEach(f -> list.add(f.asString("")));
            d.setFeatures(list);
        }
        return d;
    }

    private static String text(JsonNode n, String field) {
        JsonNode v = n.get(field);
        return v == null || v.isNull() ? null : v.asString("");
    }
}
