package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The maximum number of times the group must appear, or the maximum number of answers for a question - when greater than 1 and not unlimited.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaire-maxOccurs}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaire-maxOccurs")
public class QuestionnaireMaxOccursExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
