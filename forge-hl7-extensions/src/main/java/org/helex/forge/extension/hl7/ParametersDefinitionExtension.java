package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.ParameterDefinition;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This specifies the definition for a parameter if needed. This is useful for communicating the type of a parameter when the parameter has no value.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/parameters-definition}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/parameters-definition")
public class ParametersDefinitionExtension extends ExtensionModel {

    /** FHIR {@code valueParameterDefinition}. */
    private ParameterDefinition value;
}
