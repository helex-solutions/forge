package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A FHIRPath statement that defines whether an element is in the slice. DEPRECATED: This was never used. The relevant FHIRPath is automatically calculated by the tooling.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/elementdefinition-selector}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/elementdefinition-selector")
public class ElementdefinitionSelectorExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
