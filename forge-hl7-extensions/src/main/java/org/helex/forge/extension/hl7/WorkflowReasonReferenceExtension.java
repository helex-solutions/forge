package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates another resource whose existence justifies this event.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-reasonReference}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-reasonReference")
public class WorkflowReasonReferenceExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
