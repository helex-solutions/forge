package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The action represented by this resource has been determined to satisfy the expectations established by the referenced Definition resource.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-adheresTo}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-adheresTo")
public class WorkflowAdheresToExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
