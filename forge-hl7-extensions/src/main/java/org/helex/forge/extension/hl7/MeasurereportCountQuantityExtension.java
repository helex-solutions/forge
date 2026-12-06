package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Size of the population as a quantity.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/measurereport-countQuantity}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/measurereport-countQuantity")
public class MeasurereportCountQuantityExtension extends ExtensionModel {

    /** FHIR {@code valueQuantity}. */
    private Quantity value;
}
