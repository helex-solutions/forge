package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This patient or person is known not to be the same person. This would represent patients or persons who look similar, but are known not to be the same person, and are known non-duplicates. This is not intended to be an exhaustive link to all patients in the system that are not the same person. It should represent an affirmation based on manual review to reduce false flags in potential duplicate processing.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-knownNonDuplicate}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-knownNonDuplicate")
public class PatientKnownNonDuplicateExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
