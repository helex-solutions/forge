package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This condition has an unspecified relationship with another condition.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/condition-related}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/condition-related")
public class ConditionRelatedExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
