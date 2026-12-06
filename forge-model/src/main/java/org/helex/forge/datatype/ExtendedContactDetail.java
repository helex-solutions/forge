package org.helex.forge.datatype;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR ExtendedContactDetail — rich contact information for an organization or practitioner,
 * with purpose, names, telecoms, address, organization reference, and validity period.
 * Introduced in FHIR R5.
 *
 * <p>See https://hl7.org/fhir/datatypes.html#ExtendedContactDetail.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ExtendedContactDetail")
public class ExtendedContactDetail extends Element {

    private CodeableConcept purpose;
    private List<HumanName> name;
    private List<ContactPoint> telecom;
    private Address address;
    private Reference organization;
    private Period period;
}
