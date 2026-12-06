package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies the publication status of the referenced artifacts.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-publicationStatus}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-publicationStatus")
public class CqfPublicationStatusExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
