package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies a filter to apply when looking up candidate answers for the question. DEPRECATED: This extension has been replaced by the Structured Data Capture candidateExpression extension.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaire-referenceFilter}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaire-referenceFilter")
public class QuestionnaireReferenceFilterExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
