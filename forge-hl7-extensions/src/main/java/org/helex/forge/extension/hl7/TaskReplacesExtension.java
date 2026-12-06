package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Completed or terminated task(s) whose function is taken by this new task.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/task-replaces}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/task-replaces")
public class TaskReplacesExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
