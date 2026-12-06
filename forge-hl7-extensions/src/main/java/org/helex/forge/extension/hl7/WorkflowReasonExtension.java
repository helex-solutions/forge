package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * References a resource or provides a code or text that explains why this event occurred or request was created.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-reason}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-reason")
public class WorkflowReasonExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableReference}. */
    private CodeableReference value;
}
