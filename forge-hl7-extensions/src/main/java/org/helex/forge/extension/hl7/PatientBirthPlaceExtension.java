package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Address;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The registered place of birth of the patient. A sytem may use the address.text if they don't store the birthPlace address in discrete elements.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-birthPlace}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-birthPlace")
public class PatientBirthPlaceExtension extends ExtensionModel {

    /** FHIR {@code valueAddress}. */
    private Address value;
}
