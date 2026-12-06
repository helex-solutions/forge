package org.helex.forge.datatype;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Duration — a {@link Quantity} constrained to units of time.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#Duration.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Duration")
public class Duration extends Quantity {

    public Duration() {}

    public Duration(BigDecimal value, String unit) {
        super(value, unit);
    }

    public Duration(BigDecimal value, String system, String code) {
        super(value, system, code);
    }
}
