package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The portion of the family name that is derived from the person's partner's surname, as distinguished from any portion that is derived from the surname of the person's own name.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/humanname-partner-name}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/humanname-partner-name")
public class HumannamePartnerNameExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
