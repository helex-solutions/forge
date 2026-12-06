package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies the episode(s) of care that this resource is relevant to. Establishes the EpisodeOfCare as a 'grouper' of resources that are relevant to that episode.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-episodeOfCare}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-episodeOfCare")
public class WorkflowEpisodeOfCareExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
