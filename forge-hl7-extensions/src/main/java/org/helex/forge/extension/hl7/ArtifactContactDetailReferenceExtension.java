package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A reference to a resource that is a more detailed representation of the contact detail information.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-contactDetailReference}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-contactDetailReference")
public class ArtifactContactDetailReferenceExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
