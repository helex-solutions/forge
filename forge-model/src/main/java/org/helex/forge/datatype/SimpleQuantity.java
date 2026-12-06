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
 * FHIR SimpleQuantity — a {@link Quantity} that cannot carry a comparator.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#SimpleQuantity.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SimpleQuantity")
public class SimpleQuantity extends Quantity {

    public SimpleQuantity() {}

    public SimpleQuantity(BigDecimal value, String unit) {
        super(value, unit);
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>(super.validate(tc));
        if (getComparator() != null && !getComparator().isEmpty()) {
            errors.add(new ValidationError("comparator", "sqty-1", "SimpleQuantity cannot carry a comparator"));
        }
        return errors;
    }
}
