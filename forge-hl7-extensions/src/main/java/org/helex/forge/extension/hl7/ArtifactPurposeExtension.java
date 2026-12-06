package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Explanation of why this artifact is needed and why it has been designed as it has.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-purpose}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-purpose")
public class ArtifactPurposeExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
