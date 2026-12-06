package org.helex.forge.extension.hl7;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The date this artifact was first published.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/metadataresource-publish-date}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/metadataresource-publish-date")
public class MetadataresourcePublishDateExtension extends ExtensionModel {

    /** FHIR {@code valueDate}. */
    private LocalDate value;
}
