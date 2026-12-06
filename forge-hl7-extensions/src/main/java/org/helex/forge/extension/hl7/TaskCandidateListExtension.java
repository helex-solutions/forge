package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies the individuals who are candidates for being the owner of the task. Use Task.requestedPerformer in R5+
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/task-candidateList}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/task-candidateList")
public class TaskCandidateListExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
