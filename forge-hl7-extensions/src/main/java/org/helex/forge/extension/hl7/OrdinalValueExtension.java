package org.helex.forge.extension.hl7;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A numeric value that allows the comparison (less than, greater than) or other numerical manipulation of a concept (e.g. Adding up components of a score). Scores are usually a whole number, but occasionally decimals are encountered in scores.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/ordinalValue}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ordinalValue")
public class OrdinalValueExtension extends ExtensionModel {

    /** FHIR {@code valueDecimal}. */
    private BigDecimal value;
}
