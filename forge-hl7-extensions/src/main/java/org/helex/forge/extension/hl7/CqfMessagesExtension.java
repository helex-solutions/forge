package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An OperationOutcome that contains any information, warning, and/or error messages that were generated while processing an operation such as $evaluate or $prepopulate.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-messages}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-messages")
public class CqfMessagesExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
