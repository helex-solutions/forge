package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The fetal status of the subject when still in utero. This extension would not apply to Patients that have a birthDate.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-fetalStatus}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-fetalStatus")
public class PatientFetalStatusExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
