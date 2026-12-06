package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A number, letter or name identifying a delivery installation. For example, for Station A, the delivery installation qualifier would be 'A'.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-deliveryInstallationQualifier}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-deliveryInstallationQualifier")
public class Iso21090ADXPDeliveryInstallationQualifierExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
