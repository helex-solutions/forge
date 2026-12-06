package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A group or place of religious practice that may provide services to the patient.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-congregation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-congregation")
public class PatientCongregationExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
