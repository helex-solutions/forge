package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The minimum number of times the group must appear, or the minimum number of answers for a question - when greater than 1.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaire-minOccurs}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaire-minOccurs")
public class QuestionnaireMinOccursExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
