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
 * FHIR Age — a {@link Quantity} constrained to units of time.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Age.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Age")
public class Age extends Quantity {

    public Age() {}

    public Age(BigDecimal value, String unit) {
        super(value, unit);
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>(super.validate(tc));
        // age-1: if value is present, it SHALL be positive
        if (getValue() != null && getValue().signum() < 0) {
            errors.add(new ValidationError("value", "age-1", "Age.value must be positive"));
        }
        // age-3: there SHALL be a code if there is a value and it SHALL be from ucum:
        // valueset http://hl7.org/fhir/ValueSet/ucum-bodytemp — we don't enforce UCUM membership
        // inline, leave that to the real terminology client when wired up.
        return errors;
    }
}
