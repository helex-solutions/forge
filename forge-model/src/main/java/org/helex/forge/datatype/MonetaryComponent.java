package org.helex.forge.datatype;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR MonetaryComponent — a single financial component (base, surcharge, deduction,
 * discount, tax, informational) that contributes to a total amount. Introduced in FHIR R5.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#MonetaryComponent.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MonetaryComponent")
public class MonetaryComponent extends Element {

    private String type;
    private CodeableConcept code;
    private BigDecimal factor;
    private Money amount;
}
