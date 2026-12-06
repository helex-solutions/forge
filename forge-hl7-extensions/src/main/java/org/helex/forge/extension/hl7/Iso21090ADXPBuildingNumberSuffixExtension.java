package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Any alphabetic character, fraction or other text that may appear after the numeric portion of a building number.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-buildingNumberSuffix}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-buildingNumberSuffix")
public class Iso21090ADXPBuildingNumberSuffixExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
