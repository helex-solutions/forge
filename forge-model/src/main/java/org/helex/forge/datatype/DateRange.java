package org.helex.forge.datatype;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * An <strong>inclusive calendar-date range</strong> — {@code [start, end]}, both bounds inclusive,
 * either optional. Unlike {@link Period} (a date-<em>time</em> interval), {@code DateRange} carries
 * no time-of-day and no timezone: it is the right type for a validity / effective window measured
 * in whole days (a contract's term, an employment role, an insurance coverage window, a care-team
 * membership, an absence).
 *
 * <p>Semantics:
 * <ul>
 *   <li>{@code end} is the <strong>inclusive last day</strong> — the natural "valid through" date.
 *   <li>{@code start == end} is a single day; day count is {@code end - start + 1}.
 *   <li>Either bound may be {@code null} — an open-ended range ({@code end == null}) is common.
 * </ul>
 *
 * <p>JSON wire form is date-only: {@code {"start":"2024-01-01","end":"2026-12-31"}} (omit an
 * absent bound). Persistence is a Postgres {@code daterange} via
 * {@code org.helex.commons.anvil.DateRangeCodec} — the inclusive↔exclusive conversion against the
 * half-open range Postgres canonicalises to lives there, so every other layer speaks inclusive
 * date-only dates. See ADR DATA-01.
 */
@Getter
@Setter
@Accessors(chain = true)
public class DateRange extends Element implements Validatable {

    /** First day, inclusive. {@code null} = unbounded below. */
    private LocalDate start;

    /** Last day, inclusive. {@code null} = unbounded above (open-ended). */
    private LocalDate end;

    public DateRange() {}

    public DateRange(LocalDate start, LocalDate end) {
        this.start = start;
        this.end = end;
    }

    public static DateRange of(LocalDate start, LocalDate end) {
        return new DateRange(start, end);
    }

    /** Single-day range {@code [day, day]}. */
    public static DateRange singleDay(LocalDate day) {
        return new DateRange(day, day);
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        if (start != null && end != null && start.isAfter(end)) {
            errors.add(new ValidationError("end", "dr-1", "DateRange.start must be on or before DateRange.end"));
        }
        return errors;
    }
}
