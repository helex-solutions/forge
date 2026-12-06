package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Workflow Status is used to represent details of the value set development process while in a single Activity Status.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-workflowStatusDescription}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-workflowStatusDescription")
public class ValuesetWorkflowStatusDescriptionExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
