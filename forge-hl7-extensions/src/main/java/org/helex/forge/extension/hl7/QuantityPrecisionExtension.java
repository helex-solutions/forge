package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Explicit precision of the number. This is the number of significant decimal places after the decimal point, irrespective of how many are actually present in the explicitly represented decimal.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/quantity-precision}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/quantity-precision")
public class QuantityPrecisionExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
