package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Individual responsible for ensuring that the questionnaire response have been completed appropriately and signs off on the content.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaireresponse-reviewer}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaireresponse-reviewer")
public class QuestionnaireresponseReviewerExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
