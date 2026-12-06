package org.helex.forge.datatype;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Distance — a {@link Quantity} constrained to units of length.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Distance.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Distance")
public class Distance extends Quantity {

    public Distance() {}

    public Distance(BigDecimal value, String unit) {
        super(value, unit);
    }
}
