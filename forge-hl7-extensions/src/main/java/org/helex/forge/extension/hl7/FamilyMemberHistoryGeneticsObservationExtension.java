package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Allows capturing risk-relevant observations about the relative that aren't themselves a specific health condition; e.g. Certain ethnic ancestries that are disease-relevant, presence of particular genetic markers, etc.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/family-member-history-genetics-observation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/family-member-history-genetics-observation")
public class FamilyMemberHistoryGeneticsObservationExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
