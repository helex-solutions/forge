package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Coding;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies whether a patient arrives at the reporting facility via ambulance and the type of ambulance that was used.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/encounter-modeOfArrival}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/encounter-modeOfArrival")
public class EncounterModeOfArrivalExtension extends ExtensionModel {

    /** FHIR {@code valueCoding}. */
    private Coding value;
}
