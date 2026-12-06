package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Coding;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Carries additional confidentiality codes beyond the base fixed code specified in the CDA document.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/composition-clinicaldocument-otherConfidentiality}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/composition-clinicaldocument-otherConfidentiality")
public class CompositionClinicaldocumentOtherConfidentialityExtension extends ExtensionModel {

    /** FHIR {@code valueCoding}. */
    private Coding value;
}
