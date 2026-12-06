package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The name of the party who will take receipt at the specified address, and will take on responsibility for ensuring delivery to the target recipient.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-careOf}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-careOf")
public class Iso21090ADXPCareOfExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
