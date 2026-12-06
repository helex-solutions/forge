package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Contact details to assist a user in finding and communicating with the publisher.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-contact}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-contact")
public class ArtifactContactExtension extends ExtensionModel {

    /** FHIR {@code valueContactDetail}. */
    private ContactDetail value;
}
