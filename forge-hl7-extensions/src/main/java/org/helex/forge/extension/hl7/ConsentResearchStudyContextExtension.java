package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * When a Research scope Consent, this is the specific research study that is allowed to use the information (or not).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/consent-ResearchStudyContext}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/consent-ResearchStudyContext")
public class ConsentResearchStudyContextExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
