package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The quanity left to be dispensed after a dispensing event.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/medicationdispense-quantityRemaining}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/medicationdispense-quantityRemaining")
public class MedicationdispenseQuantityRemainingExtension extends ExtensionModel {

    /** FHIR {@code valueQuantity}. */
    private Quantity value;
}
