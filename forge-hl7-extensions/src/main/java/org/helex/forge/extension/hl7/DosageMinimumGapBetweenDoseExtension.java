package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The minimum amount of time that must pass between administering the specified dose amount.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/dosage-minimumGapBetweenDose}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/dosage-minimumGapBetweenDose")
public class DosageMinimumGapBetweenDoseExtension extends ExtensionModel {}
