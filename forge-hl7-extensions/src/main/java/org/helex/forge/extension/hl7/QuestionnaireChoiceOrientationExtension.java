package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies the desired orientation when rendering a list of choices (typically radio-box or check-box lists).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaire-choiceOrientation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaire-choiceOrientation")
public class QuestionnaireChoiceOrientationExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
