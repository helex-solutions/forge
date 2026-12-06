package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Coding;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates what mode of communication the patient prefers to use for the indicated language.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-preferenceType}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-preferenceType")
public class PatientPreferenceTypeExtension extends ExtensionModel {

    /** FHIR {@code valueCoding}. */
    private Coding value;
}
