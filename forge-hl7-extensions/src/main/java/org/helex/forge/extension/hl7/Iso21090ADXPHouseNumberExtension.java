package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The number of a building, house or lot alongside the street. Also known as "primary street number". This does not number the street but rather the building.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-houseNumber}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-houseNumber")
public class Iso21090ADXPHouseNumberExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
