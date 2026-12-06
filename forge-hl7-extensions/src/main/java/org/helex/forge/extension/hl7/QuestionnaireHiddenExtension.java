package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * If true, indicates that the extended item should not be displayed to the user.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaire-hidden}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaire-hidden")
public class QuestionnaireHiddenExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
