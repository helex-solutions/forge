package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A free text natural language description of the artifact from a consumer's perspective.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-description}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-description")
public class ArtifactDescriptionExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
