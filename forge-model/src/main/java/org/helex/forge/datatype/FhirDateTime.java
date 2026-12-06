package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A FHIR {@code dateTime} with the precision and the offset it was given: a year, a month, a day,
 * or a time of day — {@code 2023}, {@code 2023-12}, {@code 2023-12-28}, {@code
 * 2026-09-30T10:44:40+03:00}.
 *
 * <p>Most Forge {@code dateTime} fields are an {@link OffsetDateTime}, which is always a full
 * instant. This type is for the few where the precision is part of the fact — a date of death, the
 * onset of an illness — so that a day stays a day and an offset stays the offset that was sent.
 *
 * <p>Immutable. In JSON it is the plain string, under any mapper (see {@link FhirDate}).
 *
 * <p>What is read is what real servers send, which is a little more than the specification
 * allows: a time without seconds, a time without an offset (taken as UTC when an instant is asked
 * for) and an offset written {@code +0300}. The text is kept as it came either way.
 */
public final class FhirDateTime implements Comparable<FhirDateTime> {

    private static final Pattern FORM = Pattern.compile("(\\d{4})(?:-(\\d{2})(?:-(\\d{2})"
            + "(?:T(\\d{2}):(\\d{2})(?::(\\d{2})(?:\\.(\\d{1,9}))?)?(Z|z|[+-]\\d{2}(?::?\\d{2})?)?)?)?)?");

    private final String text;
    private final LocalDate date;
    private final LocalTime time;
    private final ZoneOffset offset;
    private final DatePrecision precision;

    private FhirDateTime(String text, LocalDate date, LocalTime time, ZoneOffset offset, DatePrecision precision) {
        this.text = text;
        this.date = date;
        this.time = time;
        this.offset = offset;
        this.precision = precision;
    }

    /**
     * Read a {@code dateTime}. {@code null} and blank give {@code null}.
     *
     * @throws IllegalArgumentException for text that is not one, or names a moment that does not
     *     exist (month 13, hour 25)
     */
    @JsonCreator
    public static FhirDateTime parse(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        String value = text.trim();
        Matcher m = FORM.matcher(value);
        if (m.matches() && !value.startsWith("0000")) {
            try {
                int year = Integer.parseInt(m.group(1));
                if (m.group(2) == null) {
                    return new FhirDateTime(value, LocalDate.of(year, 1, 1), null, null, DatePrecision.YEAR);
                }
                int month = Integer.parseInt(m.group(2));
                if (m.group(3) == null) {
                    return new FhirDateTime(value, LocalDate.of(year, month, 1), null, null, DatePrecision.MONTH);
                }
                LocalDate date = LocalDate.of(year, month, Integer.parseInt(m.group(3)));
                if (m.group(4) == null) {
                    return new FhirDateTime(value, date, null, null, DatePrecision.DAY);
                }
                int second = m.group(6) == null ? 0 : Integer.parseInt(m.group(6));
                int nano = m.group(7) == null ? 0 : Integer.parseInt((m.group(7) + "00000000").substring(0, 9));
                LocalTime time = LocalTime.of(Integer.parseInt(m.group(4)), Integer.parseInt(m.group(5)), second, nano);
                ZoneOffset offset = m.group(8) == null ? null : offset(m.group(8));
                DatePrecision precision = offset != null
                        ? DatePrecision.TIMESTAMP
                        : m.group(7) != null
                                ? DatePrecision.MILLISECOND
                                : m.group(6) == null ? DatePrecision.MINUTE : DatePrecision.SECOND;
                return new FhirDateTime(value, date, time, offset, precision);
            } catch (DateTimeException e) {
                // Right shape, impossible value: refused below.
            }
        }
        throw new IllegalArgumentException("Not a FHIR dateTime: '" + value + "'");
    }

    private static ZoneOffset offset(String text) {
        return "Z".equalsIgnoreCase(text) ? ZoneOffset.UTC : ZoneOffset.of(text);
    }

    /** A full instant, written with its offset: {@code 2026-09-30T10:44:40+03:00}. */
    public static FhirDateTime of(OffsetDateTime instant) {
        return instant == null ? null : parse(DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(instant));
    }

    /** A date with no time: the same year, month or day. */
    public static FhirDateTime of(FhirDate date) {
        return date == null ? null : parse(date.toString());
    }

    /**
     * {@link DatePrecision#YEAR}, {@link DatePrecision#MONTH} or {@link DatePrecision#DAY} for a
     * date; with a time of day, {@link DatePrecision#TIMESTAMP} when it carries an offset, else
     * {@link DatePrecision#MILLISECOND}, {@link DatePrecision#SECOND} or {@link
     * DatePrecision#MINUTE} — as far as the text went.
     */
    public DatePrecision getPrecision() {
        return precision;
    }

    /** The offset as sent ({@code Z} is UTC); {@code null} when the value has none. */
    public ZoneOffset getOffset() {
        return offset;
    }

    /** The time of day as sent; {@code null} when the value is a date. */
    public LocalTime getTime() {
        return time;
    }

    /** The day, or the first day of the year or month the value names. */
    public LocalDate toLocalDate() {
        return date;
    }

    /** The date part, with the precision of the value when it is coarser than a day. */
    public FhirDate toFhirDate() {
        return switch (precision) {
            case YEAR, MONTH -> FhirDate.parse(text);
            default -> FhirDate.of(date);
        };
    }

    /**
     * The instant the value names, or the first instant of the year, month or day. A value without
     * an offset is taken as UTC — the rule {@code ForgeMapper} applies to every {@code dateTime}.
     */
    public OffsetDateTime toOffsetDateTime() {
        LocalDateTime local = time == null ? date.atStartOfDay() : date.atTime(time);
        return local.atOffset(offset == null ? ZoneOffset.UTC : offset);
    }

    /** The value as written. */
    @JsonValue
    @Override
    public String toString() {
        return text;
    }

    /** By instant; of two values naming the same instant the coarser one comes first. */
    @Override
    public int compareTo(FhirDateTime other) {
        int byInstant = toOffsetDateTime()
                .toInstant()
                .compareTo(other.toOffsetDateTime().toInstant());
        if (byInstant != 0) {
            return byInstant;
        }
        int byPrecision = precision.compareTo(other.precision);
        return byPrecision != 0 ? byPrecision : text.compareTo(other.text);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof FhirDateTime dateTime && text.equals(dateTime.text);
    }

    @Override
    public int hashCode() {
        return text.hashCode();
    }
}
