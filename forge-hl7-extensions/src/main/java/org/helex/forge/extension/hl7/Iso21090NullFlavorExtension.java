package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * If the value is not a proper value, indicates the reason.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-nullFlavor}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-nullFlavor")
public class Iso21090NullFlavorExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
