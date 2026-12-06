package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Documents the 'knowledge artifacts' relevant to the base resource such as citations, supporting evidence, documentation of processes, caveats around testing methodology.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-relatedArtifact}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-relatedArtifact")
public class WorkflowRelatedArtifactExtension extends ExtensionModel {

    /** FHIR {@code valueRelatedArtifact}. */
    private RelatedArtifact value;
}
