package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.Year;
import java.time.YearMonth;

/**
 * A FHIR {@code date} with the precision it was given: a year ({@code 1973}), a year and month
 * ({@code 1973-02}) or a full date ({@code 1973-02-10}).
 *
 * <p>Most Forge {@code date} fields are a {@link LocalDate}, which can only be a full date. This
 * type is for the few where people genuinely know less — a birth date above all — so that a year
 * stays a year instead of failing the read or turning into the first of January.
 *
 * <p>Immutable. In JSON it is the plain string, under any mapper: the two annotations below are
 * read by Jackson 2 and Jackson 3 alike, so nothing has to be registered for it. A primitive
 * extension on the value ({@code _birthDate}) stays where every other one is — on the object that
 * owns the field ({@link Any#getPrimitiveElement}).
 */
public final class FhirDate implements Comparable<FhirDate> {

    private final String text;
    private final LocalDate firstDay;
    private final DatePrecision precision;

    private FhirDate(String text, LocalDate firstDay, DatePrecision precision) {
        this.text = text;
        this.firstDay = firstDay;
        this.precision = precision;
    }

    /**
     * Read {@code YYYY}, {@code YYYY-MM} or {@code YYYY-MM-DD}. {@code null} and blank give {@code
     * null}.
     *
     * @throws IllegalArgumentException for anything else — a time, a short month, a day that does
     *     not exist
     */
    @JsonCreator
    public static FhirDate parse(String text) {
        if (text == null || text.isBlank()) {
            return null;
        }
        String value = text.trim();
        try {
            // FHIR has no year 0000.
            switch (value.startsWith("0000") ? 0 : value.length()) {
                case 4:
                    if (digits(value, 0, 4)) {
                        return new FhirDate(value, Year.parse(value).atDay(1), DatePrecision.YEAR);
                    }
                    break;
                case 7:
                    if (digits(value, 0, 4) && value.charAt(4) == '-' && digits(value, 5, 7)) {
                        return new FhirDate(value, YearMonth.parse(value).atDay(1), DatePrecision.MONTH);
                    }
                    break;
                case 10:
                    if (digits(value, 0, 4)
                            && value.charAt(4) == '-'
                            && digits(value, 5, 7)
                            && value.charAt(7) == '-'
                            && digits(value, 8, 10)) {
                        return new FhirDate(value, LocalDate.parse(value), DatePrecision.DAY);
                    }
                    break;
                default:
                    break;
            }
        } catch (DateTimeException e) {
            // Right shape, impossible value (month 13, 30 February): refused below.
        }
        throw new IllegalArgumentException("Not a FHIR date (YYYY, YYYY-MM or YYYY-MM-DD): '" + value + "'");
    }

    /** A full date. */
    public static FhirDate of(LocalDate day) {
        return day == null ? null : new FhirDate(day.toString(), day, DatePrecision.DAY);
    }

    /** A year and month. */
    public static FhirDate of(YearMonth month) {
        return month == null ? null : parse(month.toString());
    }

    /** A year alone. */
    public static FhirDate ofYear(int year) {
        return parse(String.format("%04d", year));
    }

    /** {@link DatePrecision#YEAR}, {@link DatePrecision#MONTH} or {@link DatePrecision#DAY}. */
    public DatePrecision getPrecision() {
        return precision;
    }

    /** Whether this is a full date. */
    public boolean isComplete() {
        return precision == DatePrecision.DAY;
    }

    /** The date itself when complete, otherwise the first day of the year or month. */
    public LocalDate toLocalDate() {
        return firstDay;
    }

    /** The date itself when complete, otherwise the last day of the year or month. */
    public LocalDate lastDay() {
        return switch (precision) {
            case YEAR -> firstDay.withDayOfYear(firstDay.lengthOfYear());
            case MONTH -> firstDay.withDayOfMonth(firstDay.lengthOfMonth());
            default -> firstDay;
        };
    }

    /** The value as written: {@code 1973}, {@code 1973-02} or {@code 1973-02-10}. */
    @JsonValue
    @Override
    public String toString() {
        return text;
    }

    /** By first day; of two values starting the same day the coarser one comes first. */
    @Override
    public int compareTo(FhirDate other) {
        int byDay = firstDay.compareTo(other.firstDay);
        return byDay != 0 ? byDay : precision.compareTo(other.precision);
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof FhirDate date && text.equals(date.text);
    }

    @Override
    public int hashCode() {
        return text.hashCode();
    }

    static boolean digits(String text, int from, int to) {
        for (int i = from; i < to; i++) {
            if (text.charAt(i) < '0' || text.charAt(i) > '9') {
                return false;
            }
        }
        return true;
    }
}
