package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Flag indicating whether the patient authorized the donation of body parts after death.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-cadavericDonor}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-cadavericDonor")
public class PatientCadavericDonorExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
