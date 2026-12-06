package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The label to list in front of a code when presenting a list of possible values in a questionnaire-like fashion.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaire-optionPrefix}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaire-optionPrefix")
public class QuestionnaireOptionPrefixExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
