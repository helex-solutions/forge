package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Create a reference, following canonical reference semantics, to an artifact that uses the artifact-url and artifact-version extensions to provide a canonical identifier.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-uriReference}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-uriReference")
public class ArtifactUriReferenceExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
