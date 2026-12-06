package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This resource came into being as a result of expectations set in the referenced Definition resource. I.e. This resource represents a 'step' dictated within the protocol/order set/etc.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-triggeredBy}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-triggeredBy")
public class WorkflowTriggeredByExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
