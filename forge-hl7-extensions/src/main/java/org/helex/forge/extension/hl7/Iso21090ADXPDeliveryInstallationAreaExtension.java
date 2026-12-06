package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The location of the delivery installation, usually a town or city, and is only required if the area is different from the municipality. Area to which mail delivery service is provided from any postal facility or service such as an individual letter carrier, rural route, or postal route.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-deliveryInstallationArea}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-deliveryInstallationArea")
public class Iso21090ADXPDeliveryInstallationAreaExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
