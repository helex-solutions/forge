package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * For questionnaires generated from FHIR profiles, indicates the FHIR data type or resource type that corresponds to this node.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaire-fhirType}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaire-fhirType")
public class QuestionnaireFhirTypeExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
