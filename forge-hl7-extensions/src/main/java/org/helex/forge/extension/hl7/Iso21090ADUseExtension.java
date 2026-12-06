package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Uses of Addresses - codes not defined as part of Address.use.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-AD-use}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-AD-use")
public class Iso21090ADUseExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
