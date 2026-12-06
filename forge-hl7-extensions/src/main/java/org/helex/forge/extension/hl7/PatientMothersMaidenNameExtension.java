package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Mother's maiden (unmarried) name, commonly collected to help verify patient identity.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-mothersMaidenName}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-mothersMaidenName")
public class PatientMothersMaidenNameExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
