package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The status of this artifact. Enables tracking the life-cycle of the content.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-status}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-status")
public class ArtifactStatusExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
