package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A reference to a resource, canonical resource, or non-FHIR resource.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-reference}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-reference")
public class ArtifactReferenceExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
