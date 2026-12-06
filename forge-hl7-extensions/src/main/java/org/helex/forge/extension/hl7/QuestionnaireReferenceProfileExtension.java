package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Where the type for a question is "Reference", indicates a profile that the resource instances pointed to in answers to this question must be valid against.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaire-referenceProfile}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaire-referenceProfile")
public class QuestionnaireReferenceProfileExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
