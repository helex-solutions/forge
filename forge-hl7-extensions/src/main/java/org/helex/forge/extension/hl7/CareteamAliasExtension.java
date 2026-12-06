package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Alternate names by which the team is also known.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/careteam-alias}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/careteam-alias")
public class CareteamAliasExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
