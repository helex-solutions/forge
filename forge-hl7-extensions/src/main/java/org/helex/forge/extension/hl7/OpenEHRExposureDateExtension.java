package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Record of the date and/or time of the first exposure to the Substance for this Reaction Event.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/openEHR-exposureDate}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/openEHR-exposureDate")
public class OpenEHRExposureDateExtension extends ExtensionModel {

    /** FHIR {@code valueDateTime}. */
    private OffsetDateTime value;
}
