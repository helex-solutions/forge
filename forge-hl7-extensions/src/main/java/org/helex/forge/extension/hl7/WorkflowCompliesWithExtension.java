package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The action requested by this resource is intended to satisfy the expectations established by the referenced Definition resource.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-compliesWith}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-compliesWith")
public class WorkflowCompliesWithExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
