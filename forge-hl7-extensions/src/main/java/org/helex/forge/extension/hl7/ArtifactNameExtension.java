package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A natural language name identifying the artifact. This name should be usable as an identifier for the module by machine processing applications such as code generation.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-name}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-name")
public class ArtifactNameExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
