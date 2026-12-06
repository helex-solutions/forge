package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Timezone offset, for dates where timezone is not allowed as part of the base date.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/tz-offset}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/tz-offset")
public class TzOffsetExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
