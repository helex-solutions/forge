package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Duration;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The amount of time the individual was exposed to the Substance.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/openEHR-exposureDuration}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/openEHR-exposureDuration")
public class OpenEHRExposureDurationExtension extends ExtensionModel {

    /** FHIR {@code valueDuration}. */
    private Duration value;
}
