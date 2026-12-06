package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Where a patient is a part of a multiple birth, this is the total number of births that occurred in this pregnancy. This includes all live births and all fetal losses. When the patients have not been born yet, this is the total number of fetuses that are known to be present. This value is the 4 in '3 of *4*', and the 3 would be the Patient.multipleBirth value.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/patient-multipleBirthTotal}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/patient-multipleBirthTotal")
public class PatientMultipleBirthTotalExtension extends ExtensionModel {

    /** FHIR {@code valuePositiveInt}. */
    private Integer value;
}
