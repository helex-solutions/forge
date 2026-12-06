package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Related artifacts such as additional documentation, justification, dependencies, bibliographic references, and predecessor and successor artifacts.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-relatedArtifact}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-relatedArtifact")
public class ArtifactRelatedArtifactExtension extends ExtensionModel {

    /** FHIR {@code valueRelatedArtifact}. */
    private RelatedArtifact value;
}
