package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Describes the intended purpose of the rendered text. For example - instructions, guidance on access control, maintenance information, etc.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaire-displayCategory}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaire-displayCategory")
public class QuestionnaireDisplayCategoryExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
