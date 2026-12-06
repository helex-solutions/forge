package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Points to a preceding event within a workflow that was a prerequisite for or provides other justification for the current action.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-followOnOf}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-followOnOf")
public class WorkflowFollowOnOfExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
