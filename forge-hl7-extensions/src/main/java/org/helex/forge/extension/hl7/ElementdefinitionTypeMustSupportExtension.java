package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * If true indicates that the specified type, profile or targetProfile must be supported by implementations.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/elementdefinition-type-must-support}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/elementdefinition-type-must-support")
public class ElementdefinitionTypeMustSupportExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
