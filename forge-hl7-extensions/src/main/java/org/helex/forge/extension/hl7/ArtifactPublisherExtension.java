package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The name of the organization or individual responsible for the release and ongoing maintenance of the artifact.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-publisher}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-publisher")
public class ArtifactPublisherExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
