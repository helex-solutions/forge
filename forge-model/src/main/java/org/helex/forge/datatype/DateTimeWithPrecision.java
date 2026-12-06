package org.helex.forge.datatype;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * A moment in someone's life together with <strong>how precisely it is known</strong> — a birth, a
 * death, the start of an illness. A HelexEMR datatype for entities and internal APIs; it has no
 * FHIR counterpart. On a FHIR resource the same fact is a {@link FhirDate} or a {@link
 * FhirDateTime} plus, where FHIR has no words for it, an extension.
 *
 * <p>Each part of the moment is a field of its own, and a part that is not known is simply absent:
 * a birth known to the year has a {@code year} and nothing else, with no first of January standing
 * in for the rest. {@link #precision} is a code of {@code date-precision-vs} naming the finest part
 * that is known; the parts are filled from the year down to it, without gaps.
 *
 * <table>
 *   <caption>What each precision holds</caption>
 *   <tr><th>precision</th><th>parts present</th><th>timezone</th></tr>
 *   <tr><td>{@code year}</td><td>year</td><td>—</td></tr>
 *   <tr><td>{@code month}</td><td>year, month</td><td>—</td></tr>
 *   <tr><td>{@code day}</td><td>year, month, day</td><td>—</td></tr>
 *   <tr><td>{@code hour}</td><td>… hour</td><td>—</td></tr>
 *   <tr><td>{@code minute}</td><td>… hour, minute</td><td>—</td></tr>
 *   <tr><td>{@code second}</td><td>… hour, minute, second</td><td>—</td></tr>
 *   <tr><td>{@code millisecond}</td><td>… hour, minute, second, millisecond</td><td>—</td></tr>
 *   <tr><td>{@code timestamp}</td><td>… hour, minute, second, and the millisecond if known</td>
 *       <td>the offset from UTC</td></tr>
 * </table>
 *
 * <p>The precision is a field rather than something read off a text because FHIR text cannot say
 * "to the hour" or "to the minute": a {@code dateTime} with a time must have seconds and an offset.
 *
 * <p>{@link #age} is set when the moment was not known but worked out from an age someone gave
 * ("about forty"): {@code year} then holds the year that follows from it and {@code precision} is
 * {@code year}.
 *
 * <p>Persisted as one JSONB column ({@code commons-anvil} maps every {@code Element} that way). A
 * plain SQL date for indexing and sorting follows from the parts: {@code make_date(year,
 * coalesce(month, 1), coalesce(day, 1))}.
 */
@Getter
@Setter
@Accessors(chain = true)
public class DateTimeWithPrecision extends Element implements Validatable {

    private Integer year;

    /** 1–12. */
    private Integer month;

    /** Day of the month, 1–31. */
    private Integer day;

    /** 0–23. */
    private Integer hour;

    /** 0–59. */
    private Integer minute;

    /** 0–59. */
    private Integer second;

    /** 0–999. */
    private Integer millisecond;

    /** Offset from UTC; only with precision {@code timestamp}. */
    private ZoneOffset timezone;

    /** A {@code date-precision-vs} code naming the finest part that is known — see {@link DatePrecision}. */
    private String precision;

    /** The age the moment was worked out from, when it was. */
    private Age age;

    public DateTimeWithPrecision() {}

    /** A date known to the year, the month or the day. */
    public static DateTimeWithPrecision of(FhirDate date) {
        if (date == null) {
            return null;
        }
        LocalDate first = date.toLocalDate();
        DatePrecision known = date.getPrecision();
        return new DateTimeWithPrecision()
                .setYear(first.getYear())
                .setMonth(known.compareTo(DatePrecision.MONTH) >= 0 ? first.getMonthValue() : null)
                .setDay(known.compareTo(DatePrecision.DAY) >= 0 ? first.getDayOfMonth() : null)
                .setPrecision(known.code());
    }

    /**
     * A {@code dateTime} as it was given. A time without seconds is {@code minute}, with seconds
     * {@code second}, with a fraction {@code millisecond}, and with an offset {@code timestamp}.
     * A fraction finer than a millisecond is cut to the millisecond.
     */
    public static DateTimeWithPrecision of(FhirDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        DateTimeWithPrecision value = of(dateTime.toFhirDate());
        LocalTime time = dateTime.getTime();
        if (time == null) {
            return value;
        }
        String text = dateTime.toString();
        int colons = (int)
                text.substring(0, endOfTime(text)).chars().filter(c -> c == ':').count();
        value.setHour(time.getHour()).setMinute(time.getMinute());
        if (colons > 1) {
            value.setSecond(time.getSecond());
            if (text.indexOf('.') > 0) {
                value.setMillisecond(time.getNano() / 1_000_000);
            }
        } else if (dateTime.getOffset() != null) {
            // An instant is known to the second, whether or not the text spelled the seconds out.
            value.setSecond(0);
        }
        return value.setTimezone(dateTime.getOffset())
                .setPrecision(dateTime.getPrecision().code());
    }

    /** Where the time of day ends in a {@code dateTime} text: at its offset, or at its end. */
    private static int endOfTime(String text) {
        for (int i = text.indexOf('T') + 1; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == 'Z' || c == 'z' || c == '+' || c == '-') {
                return i;
            }
        }
        return text.length();
    }

    /** The precision as a {@link DatePrecision}; {@code null} when unset or not a known code. */
    public DatePrecision precisionOf() {
        return DatePrecision.ofCode(precision);
    }

    /**
     * The day, or the first day of the month or year when the day is not known. {@code null}
     * without a year, or when the parts name no real date.
     */
    public LocalDate toLocalDate() {
        try {
            return year == null ? null : LocalDate.of(year, month == null ? 1 : month, day == null ? 1 : day);
        } catch (DateTimeException e) {
            return null;
        }
    }

    /**
     * The time of day, with the parts that are not known as zero. {@code null} without an hour, or
     * when the parts name no real time.
     */
    public LocalTime toLocalTime() {
        try {
            return hour == null
                    ? null
                    : LocalTime.of(
                            hour,
                            minute == null ? 0 : minute,
                            second == null ? 0 : second,
                            millisecond == null ? 0 : millisecond * 1_000_000);
        } catch (DateTimeException e) {
            return null;
        }
    }

    /**
     * The date as FHIR writes it — a year, a month or a day; the time of day, if any, is left out.
     * {@code null} without a year, or when the parts name no real date.
     */
    public FhirDate toFhirDate() {
        LocalDate date = toLocalDate();
        if (date == null) {
            return null;
        }
        if (month == null) {
            return FhirDate.ofYear(year);
        }
        return day == null ? FhirDate.parse(date.toString().substring(0, 7)) : FhirDate.of(date);
    }

    /**
     * The value as a FHIR {@code dateTime}. FHIR has no hour- or minute-only time, so those are
     * written with the missing parts as zero; only {@code timestamp} carries an offset. {@code
     * null} without a year, or when the parts name no real date or time.
     */
    public FhirDateTime toFhirDateTime() {
        FhirDate date = toFhirDate();
        if (date == null) {
            return null;
        }
        LocalTime time = toLocalTime();
        if (time == null || !date.isComplete()) {
            return hour == null ? FhirDateTime.of(date) : null;
        }
        String text = date + "T" + String.format("%02d:%02d:%02d", time.getHour(), time.getMinute(), time.getSecond());
        if (millisecond != null) {
            text += String.format(".%03d", millisecond);
        }
        if (timezone != null) {
            text += timezone.getId();
        }
        return FhirDateTime.parse(text);
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        Integer[] parts = {year, month, day, hour, minute, second, millisecond};
        String[] names = {"year", "month", "day", "hour", "minute", "second", "millisecond"};
        boolean any = timezone != null;
        for (Integer part : parts) {
            any |= part != null;
        }
        if (precision == null) {
            if (any) {
                errors.add(new ValidationError("precision", "dtp-1", "A date or time needs its precision"));
            }
            return errors;
        }
        DatePrecision known = precisionOf();
        if (known == null) {
            errors.add(new ValidationError(
                    "precision", "dtp-2", "precision must be a date-precision-vs code, not '" + precision + "'"));
            return errors;
        }
        // The parts are filled from the year down to the precision, and no further. A timestamp is
        // known to the second at least; its millisecond is optional.
        int finest = known == DatePrecision.TIMESTAMP ? DatePrecision.SECOND.ordinal() : known.ordinal();
        for (int i = 0; i < parts.length; i++) {
            if (i <= finest && parts[i] == null) {
                errors.add(new ValidationError(names[i], "dtp-3", "Precision " + precision + " needs the " + names[i]));
            } else if (i > finest && parts[i] != null && !(known == DatePrecision.TIMESTAMP && i == parts.length - 1)) {
                errors.add(new ValidationError(
                        names[i], "dtp-4", "The " + names[i] + " is finer than precision " + precision));
            }
        }
        if (year != null && toLocalDate() == null) {
            errors.add(new ValidationError("day", "dtp-5", "The year, month and day name no real date"));
        }
        if (hour != null && toLocalTime() == null) {
            errors.add(
                    new ValidationError("hour", "dtp-5", "The hour, minute, second and millisecond name no real time"));
        }
        if (known == DatePrecision.TIMESTAMP && timezone == null) {
            errors.add(new ValidationError("timezone", "dtp-6", "Precision timestamp needs the time zone"));
        } else if (known != DatePrecision.TIMESTAMP && timezone != null) {
            errors.add(new ValidationError("timezone", "dtp-6", "Only precision timestamp carries a time zone"));
        }
        if (age != null && known != DatePrecision.YEAR) {
            errors.add(new ValidationError(
                    "age", "dtp-7", "A date worked out from an age is known to the year, not the " + precision));
        }
        return errors;
    }
}
