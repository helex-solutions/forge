package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The prefix portion (e.g. voorvoegsel) of the family name that is derived from the person's own surname, as distinguished from any portion that is derived from the surname of the person's partner or spouse.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/humanname-own-prefix}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/humanname-own-prefix")
public class HumannameOwnPrefixExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
