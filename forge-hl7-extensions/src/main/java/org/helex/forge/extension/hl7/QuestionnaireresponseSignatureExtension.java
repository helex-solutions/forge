package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Signature;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Represents a wet or electronic signature for either the form overall or for the question or item it's associated with.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaireresponse-signature}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaireresponse-signature")
public class QuestionnaireresponseSignatureExtension extends ExtensionModel {

    /** FHIR {@code valueSignature}. */
    private Signature value;
}
