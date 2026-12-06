package org.helex.forge.datatype;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR MoneyQuantity — a {@link Quantity} constrained to monetary values (ISO 4217 currency
 * codes).
 *
 * <p>See https://hl7.org/fhir/datatypes.html#MoneyQuantity.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MoneyQuantity")
public class MoneyQuantity extends Quantity {

    private static final String ISO_4217 = "urn:iso:std:iso:4217";

    public MoneyQuantity() {}

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>(super.validate(tc));
        if (getSystem() != null && !getSystem().isEmpty() && !ISO_4217.equals(getSystem())) {
            errors.add(new ValidationError(
                    "system", "mqty-1", "MoneyQuantity.system must be " + ISO_4217 + " when present"));
        }
        if (getComparator() != null && !getComparator().isEmpty()) {
            errors.add(new ValidationError("comparator", "mqty-2", "MoneyQuantity cannot carry a comparator"));
        }
        return errors;
    }
}
