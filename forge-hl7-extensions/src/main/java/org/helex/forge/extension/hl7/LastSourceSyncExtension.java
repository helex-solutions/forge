package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates when the data was last accessed from its original source.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/lastSourceSync}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/lastSourceSync")
public class LastSourceSyncExtension extends ExtensionModel {

    /** FHIR {@code valueDateTime}. */
    private OffsetDateTime value;
}
