package org.helex.forge.extension.hl7;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies the publication date of the referenced artifacts.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-publicationDate}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-publicationDate")
public class CqfPublicationDateExtension extends ExtensionModel {

    /** FHIR {@code valueDate}. */
    private LocalDate value;
}
