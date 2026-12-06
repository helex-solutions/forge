package org.helex.forge.datatype;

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
 * FHIR Range — a set of ordered quantity values defined by a low and high limit.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Range.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Range")
public class Range extends Element implements Validatable {

    private Quantity low;
    private Quantity high;

    public Range() {}

    public Range(Quantity low, Quantity high) {
        this.low = low;
        this.high = high;
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        // rng-2: if present, low.value SHALL be ≤ high.value.
        if (low != null && low.getValue() != null && high != null && high.getValue() != null) {
            if (low.getValue().compareTo(high.getValue()) > 0) {
                errors.add(new ValidationError(
                        "high", "rng-2", "Range.low.value must be less than or equal to Range.high.value"));
            }
        }
        return errors;
    }
}
