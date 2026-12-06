package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Where the type for a question is "Reference", indicates a type of resource that is permitted.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaire-referenceResource}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaire-referenceResource")
public class QuestionnaireReferenceResourceExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
