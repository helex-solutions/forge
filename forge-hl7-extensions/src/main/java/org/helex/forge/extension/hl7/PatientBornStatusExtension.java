package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The living/delivery status of the fetus (patient). This extension is deprecated and replaced by patient-fetalStatus extension.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-bornStatus}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-bornStatus")
public class PatientBornStatusExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
