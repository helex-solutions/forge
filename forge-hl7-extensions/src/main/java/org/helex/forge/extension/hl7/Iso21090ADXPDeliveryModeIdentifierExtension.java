package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Represents the routing information such as a letter carrier route number. It is the identifying number of the designator (the box number or rural route number).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-deliveryModeIdentifier}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-deliveryModeIdentifier")
public class Iso21090ADXPDeliveryModeIdentifierExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
