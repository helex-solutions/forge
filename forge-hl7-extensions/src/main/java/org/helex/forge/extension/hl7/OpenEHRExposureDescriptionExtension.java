package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Text description about exposure to the Substance.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/openEHR-exposureDescription}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/openEHR-exposureDescription")
public class OpenEHRExposureDescriptionExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
