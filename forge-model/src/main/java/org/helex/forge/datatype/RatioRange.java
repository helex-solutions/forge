package org.helex.forge.datatype;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR RatioRange — a range of ratios expressed as numerator bounds sharing a common denominator.
 *
 * <p>Introduced in FHIR R5. See https://hl7.org/fhir/datatypes.html#RatioRange.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RatioRange")
public class RatioRange extends Element {

    private Quantity lowNumerator;
    private Quantity highNumerator;
    private Quantity denominator;
}
