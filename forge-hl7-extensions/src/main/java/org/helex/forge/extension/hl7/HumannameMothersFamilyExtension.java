package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The portion of the family name that is derived from the person's mother.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/humanname-mothers-family}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/humanname-mothers-family")
public class HumannameMothersFamilyExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
