package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Reference to a specific Questionnaire Resource as an ordered item. Allows for ordering a specific questionnaire to be completed.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/servicerequest-questionnaireRequest}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/servicerequest-questionnaireRequest")
public class ServicerequestQuestionnaireRequestExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
