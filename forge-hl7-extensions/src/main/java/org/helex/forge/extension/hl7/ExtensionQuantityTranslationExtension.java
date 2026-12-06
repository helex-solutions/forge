package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An alternative representation of the same physical quantity expressed in a different unit from a different unit code system and possibly with a different value.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/extension-quantity-translation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/extension-quantity-translation")
public class ExtensionQuantityTranslationExtension extends ExtensionModel {

    /** FHIR {@code valueQuantity}. */
    private Quantity value;
}
