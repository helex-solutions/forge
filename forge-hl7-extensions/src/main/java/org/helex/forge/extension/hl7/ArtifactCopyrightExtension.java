package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A copyright statement relating to the artifact and/or its contents. Copyright statements are generally legal restrictions on the use and publishing of the artifact.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-copyright}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-copyright")
public class ArtifactCopyrightExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
