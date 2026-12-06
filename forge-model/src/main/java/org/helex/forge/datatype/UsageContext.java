package org.helex.forge.datatype;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR UsageContext — describes the context of use for a module (e.g. gender, age range,
 * clinical focus). The {@code value[x]} is modelled as separate typed fields, one per
 * type.
 *
 * <p>See https://hl7.org/fhir/metadatatypes.html#UsageContext.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/UsageContext")
public class UsageContext extends Element {

    private Coding code;
    private CodeableConcept valueCodeableConcept;
    private Quantity valueQuantity;
    private Range valueRange;
    private Reference valueReference;
    /** R6. */
    private String valueCanonical;
}
