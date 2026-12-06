package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates how the individual completing the QuestionnaireResponse provided their responses.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaireresponse-completionMode}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaireresponse-completionMode")
public class QuestionnaireresponseCompletionModeExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
