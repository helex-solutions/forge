package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Coding;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates the mechanism used to compare versions to determine which is more current.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-versionAlgorithm}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-versionAlgorithm")
public class ArtifactVersionAlgorithmExtension extends ExtensionModel {

    /** FHIR {@code valueCoding}. */
    private Coding value;
}
