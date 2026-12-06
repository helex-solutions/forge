package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The number of refills allowed or remaining after a dispensing event. Does not include the current dispense.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/medicationdispense-refillsRemaining}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/medicationdispense-refillsRemaining")
public class MedicationdispenseRefillsRemainingExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
