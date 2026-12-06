package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Allows capturing, on a specific question or group of questions, exactly who was responsible for providing the answer(s).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaireresponse-author}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaireresponse-author")
public class QuestionnaireresponseAuthorExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
