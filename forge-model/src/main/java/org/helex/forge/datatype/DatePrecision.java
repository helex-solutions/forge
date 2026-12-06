package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * How much of a date or time is known — the codes of {@code date-precision-vs}, coarsest first.
 *
 * <p>{@link #YEAR}, {@link #MONTH} and {@link #DAY} say where a date stops. {@link #HOUR}, {@link
 * #MINUTE}, {@link #SECOND} and {@link #MILLISECOND} say where a time of day stops, on a known day.
 * {@link #TIMESTAMP} is a time of day to the second or finer <em>with</em> its time zone: one
 * instant.
 */
public enum DatePrecision {
    YEAR("year"),
    MONTH("month"),
    DAY("day"),
    HOUR("hour"),
    MINUTE("minute"),
    SECOND("second"),
    MILLISECOND("millisecond"),
    TIMESTAMP("timestamp");

    private final String code;

    DatePrecision(String code) {
        this.code = code;
    }

    @JsonValue
    public String code() {
        return code;
    }

    /** Whether a value of this precision carries a time of day. */
    public boolean hasTime() {
        return compareTo(DAY) > 0;
    }

    /** The precision {@code code} names, or {@code null} when it names none. */
    public static DatePrecision ofCode(String code) {
        for (DatePrecision precision : values()) {
            if (precision.code.equals(code)) {
                return precision;
            }
        }
        return null;
    }

    @JsonCreator
    static DatePrecision fromJson(String code) {
        DatePrecision precision = ofCode(code);
        if (code != null && precision == null) {
            throw new IllegalArgumentException("Not a date precision: '" + code + "'");
        }
        return precision;
    }
}
