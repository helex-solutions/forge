package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies what potential diagnoses have been ruled out for this condition.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/condition-ruledOut}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/condition-ruledOut")
public class ConditionRuledOutExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
