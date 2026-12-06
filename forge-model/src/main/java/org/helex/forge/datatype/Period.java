package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR Period — a time period defined by a start and end date/time.
 *
 * <p>Both ends are optional; Forge uses {@link OffsetDateTime} so both zoned and UTC timestamps
 * round-trip through JSONB. See https://hl7.org/fhir/datatypes.html#Period.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Period")
public class Period extends Element implements Validatable {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime start;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime end;

    public Period() {}

    public Period(OffsetDateTime start, OffsetDateTime end) {
        this.start = start;
        this.end = end;
    }

    public Period(LocalDateTime start, LocalDateTime end) {
        ZoneId z = ZoneId.systemDefault();
        this.start = start == null ? null : start.atZone(z).toOffsetDateTime();
        this.end = end == null ? null : end.atZone(z).toOffsetDateTime();
    }

    public static Period from(OffsetDateTime start, OffsetDateTime end) {
        return new Period(start, end);
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        // per-1: if start and end are present, start SHALL be before or equal to end.
        if (start != null && end != null && start.isAfter(end)) {
            errors.add(new ValidationError("end", "per-1", "Period.start must be before or equal to Period.end"));
        }
        return errors;
    }
}
