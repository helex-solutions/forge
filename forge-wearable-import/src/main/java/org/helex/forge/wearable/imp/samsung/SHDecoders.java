package org.helex.forge.wearable.imp.samsung;

import java.math.BigDecimal;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import org.helex.forge.wearable.samsung.SHDataSource;
import org.helex.forge.wearable.samsung.SHDevice;
import org.helex.forge.wearable.samsung.SHHealthDataPoint;
import tools.jackson.databind.JsonNode;

/**
 * Decoders shared across the Samsung Health record parsers — every record
 * extends {@link SHHealthDataPoint} and carries the same envelope of
 * timestamps, zone offset, source-app metadata, and device.
 *
 * <p>Samsung's exports (via the Samsung Health Data SDK) are JSON, with one
 * top-level array per data type and ISO-8601 offset datetimes. Common envelope
 * fields:
 *
 * <pre>
 *   {
 *     "uid": "…",
 *     "startTime":  "2024-01-15T08:00:00.000+02:00",
 *     "endTime":    "2024-01-15T08:30:00.000+02:00",
 *     "zoneOffset": "+02:00",
 *     "updateTime": "2024-01-15T08:31:12.000+02:00",
 *     "clientDataId":  "…",
 *     "clientVersion": 4,
 *     "dataSource": { "appPackageName": "…", "appVersion": "…", … },
 *     "device":     { "manufacturer":   "Samsung", "model": "…", … }
 *   }
 * </pre>
 *
 * <p>Per-record fields ({@code count}, {@code beatsPerMinute}, …) are decoded
 * by the type-specific parser; this class only fills the envelope.
 */
final class SHDecoders {

    private SHDecoders() {}

    /**
     * Fill the {@link SHHealthDataPoint} envelope on {@code target} from the
     * incoming Samsung record node {@code n}. Per-record fields are filled by
     * the caller.
     */
    static <T extends SHHealthDataPoint> T fillEnvelope(T target, JsonNode n) {
        if (n == null) return target;
        target.setUid(text(n, "uid"));
        target.setStartTime(JsonStreamingHelpers.parseOffsetDateTime(text(n, "startTime")));
        target.setEndTime(JsonStreamingHelpers.parseOffsetDateTime(text(n, "endTime")));
        target.setZoneOffset(text(n, "zoneOffset"));
        target.setUpdateTime(JsonStreamingHelpers.parseOffsetDateTime(text(n, "updateTime")));
        target.setClientDataId(text(n, "clientDataId"));
        if (n.hasNonNull("clientVersion")) {
            target.setClientVersion(n.get("clientVersion").asInt(0));
        }
        target.setDataSource(decodeDataSource(n.get("dataSource")));
        target.setDevice(decodeDevice(n.get("device")));
        return target;
    }

    /** Decode the {@code dataSource} sub-object. Null-safe. */
    static SHDataSource decodeDataSource(JsonNode n) {
        if (n == null || !n.isObject()) return null;
        SHDataSource d = new SHDataSource();
        d.setAppPackageName(text(n, "appPackageName"));
        d.setAppVersion(text(n, "appVersion"));
        d.setDeviceId(text(n, "deviceId"));
        d.setPlatformType(text(n, "platformType"));
        d.setDataOrigin(text(n, "dataOrigin"));
        return d;
    }

    /** Decode the {@code device} sub-object. Null-safe. */
    static SHDevice decodeDevice(JsonNode n) {
        if (n == null || !n.isObject()) return null;
        SHDevice d = new SHDevice();
        d.setManufacturer(text(n, "manufacturer"));
        d.setModel(text(n, "model"));
        d.setHardwareVersion(text(n, "hardwareVersion"));
        d.setFirmwareVersion(text(n, "firmwareVersion"));
        d.setSoftwareVersion(text(n, "softwareVersion"));
        d.setDeviceType(text(n, "deviceType"));
        return d;
    }

    static String text(JsonNode n, String f) {
        if (n == null) return null;
        JsonNode v = n.get(f);
        return v == null || v.isNull() ? null : v.asString("");
    }

    static BigDecimal toDecimal(JsonNode v) {
        if (v == null || v.isNull()) return null;
        if (v.isBigDecimal()) return v.decimalValue();
        return new BigDecimal(v.asString(""));
    }

    /** Read a {@link BigDecimal}-valued field, or {@code null} if absent/null. */
    static BigDecimal decimal(JsonNode n, String f) {
        if (n == null) return null;
        JsonNode v = n.get(f);
        return v == null || v.isNull() ? null : toDecimal(v);
    }

    /** Read an {@code int}-valued field, or {@code null} if absent/null. */
    static Integer integer(JsonNode n, String f) {
        if (n == null) return null;
        JsonNode v = n.get(f);
        return v == null || v.isNull() ? null : v.asInt(0);
    }
}
