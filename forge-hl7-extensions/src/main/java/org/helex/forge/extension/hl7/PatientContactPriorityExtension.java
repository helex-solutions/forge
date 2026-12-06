package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The order in which contacts for a patient should be used. For example, if a patient has multiple people listed as an emergency contact, which of those should be called first in an emergency.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-contactPriority}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-contactPriority")
public class PatientContactPriorityExtension extends ExtensionModel {

    /** FHIR {@code valuePositiveInt}. */
    private Integer value;
}
