package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Conditions that apply to this set of dosing instructions.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/dosage-conditions}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/dosage-conditions")
public class DosageConditionsExtension extends ExtensionModel {}
