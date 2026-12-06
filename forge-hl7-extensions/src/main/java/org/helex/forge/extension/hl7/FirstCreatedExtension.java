package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates when this resource ID was first associated with content on this server.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/firstCreated}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/firstCreated")
public class FirstCreatedExtension extends ExtensionModel {

    /** FHIR {@code valueInstant}. */
    private OffsetDateTime value;
}
