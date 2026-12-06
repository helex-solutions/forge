package org.helex.forge.datatype;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR Count — a {@link Quantity} whose value is an integer.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Count.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Count")
public class Count extends Quantity {

    public Count() {}

    public Count(BigDecimal value) {
        super(value, "1");
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>(super.validate(tc));
        // cnt-1: the value SHALL be an integer (no fractional part).
        if (getValue() != null && getValue().stripTrailingZeros().scale() > 0) {
            errors.add(new ValidationError("value", "cnt-1", "Count.value must be an integer"));
        }
        if (getValue() != null && getValue().signum() < 0) {
            errors.add(new ValidationError("value", "cnt-2", "Count.value must be non-negative"));
        }
        return errors;
    }
}
