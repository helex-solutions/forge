package org.helex.forge.wearable.imp.google;

import java.math.BigDecimal;
import org.helex.forge.wearable.google.HCDevice;
import org.helex.forge.wearable.google.HCInstantRecord;
import org.helex.forge.wearable.google.HCIntervalRecord;
import org.helex.forge.wearable.google.HCMetadata;
import org.helex.forge.wearable.google.HCQuantity;
import org.helex.forge.wearable.imp.JsonStreamingHelpers;
import tools.jackson.databind.JsonNode;

/**
 * Decoders shared across the Health Connect record parsers — every record
 * carries the same {@link HCMetadata} envelope and (where applicable) the
 * same {@link HCQuantity} value-type shape.
 */
final class HCDecoders {

    private HCDecoders() {}

    /**
     * Decode a Health Connect {@code metadata} object into our
     * {@link HCMetadata} POJO. Returns {@code null} if {@code n} is null or
     * not an object — the field is optional on most records.
     */
    static HCMetadata decodeMetadata(JsonNode n) {
        if (n == null || !n.isObject()) return null;
        HCMetadata m = new HCMetadata();
        m.setId(text(n, "id"));
        m.setDataOriginPackageName(text(n, "dataOriginPackageName"));
        m.setClientRecordId(text(n, "clientRecordId"));
        if (n.hasNonNull("clientRecordVersion")) {
            m.setClientRecordVersion(n.get("clientRecordVersion").asInt(0));
        }
        m.setLastModifiedTime(JsonStreamingHelpers.parseLocalDateTime(text(n, "lastModifiedTime")));
        m.setRecordingMethod(text(n, "recordingMethod"));
        JsonNode device = n.get("device");
        if (device != null && device.isObject()) {
            HCDevice d = new HCDevice();
            d.setManufacturer(text(device, "manufacturer"));
            d.setModel(text(device, "model"));
            d.setType(text(device, "type"));
            m.setDevice(d);
        }
        return m;
    }

    /**
     * Decode a Health Connect typed-quantity object — {@code {"value":78.5,
     * "unit":"kg"}} — into an {@link HCQuantity}. Some HC exports embed only
     * the numeric value (the unit is implicit per record); for those callers
     * pass the implicit-unit string as {@code defaultUnit}.
     */
    static HCQuantity decodeQuantity(JsonNode n, String defaultUnit) {
        if (n == null) return null;
        HCQuantity q = new HCQuantity();
        if (n.isNumber()) {
            // Plain numeric value with implicit unit.
            q.setValue(toDecimal(n));
            q.setUnit(defaultUnit);
            return q;
        }
        if (!n.isObject()) return null;
        if (n.hasNonNull("value")) q.setValue(toDecimal(n.get("value")));
        String unit = text(n, "unit");
        q.setUnit(unit != null ? unit : defaultUnit);
        return q;
    }

    /**
     * Fill the {@link HCInstantRecord} envelope ({@code time} + {@code zoneOffset}
     * + {@code metadata}) from {@code n}. Per-record fields are filled by the
     * caller. Generic-typed so concrete subclasses keep their fluent type.
     */
    static <T extends HCInstantRecord> T fillInstant(T target, JsonNode n) {
        if (n == null) return target;
        target.setTime(JsonStreamingHelpers.parseLocalDateTime(text(n, "time")));
        target.setZoneOffset(text(n, "zoneOffset"));
        target.setMetadata(decodeMetadata(n.get("metadata")));
        return target;
    }

    /**
     * Fill the {@link HCIntervalRecord} envelope ({@code startTime}, {@code endTime},
     * {@code startZoneOffset}, {@code endZoneOffset}, {@code metadata}) from {@code n}.
     */
    static <T extends HCIntervalRecord> T fillInterval(T target, JsonNode n) {
        if (n == null) return target;
        target.setStartTime(JsonStreamingHelpers.parseLocalDateTime(text(n, "startTime")));
        target.setEndTime(JsonStreamingHelpers.parseLocalDateTime(text(n, "endTime")));
        target.setStartZoneOffset(text(n, "startZoneOffset"));
        target.setEndZoneOffset(text(n, "endZoneOffset"));
        target.setMetadata(decodeMetadata(n.get("metadata")));
        return target;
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
