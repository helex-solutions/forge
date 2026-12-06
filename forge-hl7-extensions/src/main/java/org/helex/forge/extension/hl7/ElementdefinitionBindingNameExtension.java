package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A name that can be used for code generation when generating named enumerations for the binding.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/elementdefinition-bindingName}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/elementdefinition-bindingName")
public class ElementdefinitionBindingNameExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
