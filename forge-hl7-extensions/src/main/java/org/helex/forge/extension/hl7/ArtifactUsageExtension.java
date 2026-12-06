package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Describes the clinical usage of the artifact.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-usage}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-usage")
public class ArtifactUsageExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
