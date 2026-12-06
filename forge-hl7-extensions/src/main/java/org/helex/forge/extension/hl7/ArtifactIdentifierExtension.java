package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A formal identifier that is used to identify this artifact when it is represented in other formats, or referenced in a specification, model, design or an instance.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-identifier}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-identifier")
public class ArtifactIdentifierExtension extends ExtensionModel {

    /** FHIR {@code valueIdentifier}. */
    private Identifier value;
}
