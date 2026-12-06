package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates the type of service offered, method of delivery. For example: post office box, rural route, general delivery, etc.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-deliveryMode}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-deliveryMode")
public class Iso21090ADXPDeliveryModeExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
