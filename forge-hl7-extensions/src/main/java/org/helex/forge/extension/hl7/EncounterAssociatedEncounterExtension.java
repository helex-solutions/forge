package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This encounter occurs within the scope of the referenced encounter.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/encounter-associatedEncounter}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/encounter-associatedEncounter")
public class EncounterAssociatedEncounterExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
