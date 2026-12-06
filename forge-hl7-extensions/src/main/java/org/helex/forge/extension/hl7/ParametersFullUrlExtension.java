package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This specifies the fullUrl for the resource in parameters.resource, if there is one. When fullUrl is provided, ithe [resource resolution method described for Bundle](bundle.html#references).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/parameters-fullUrl}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/parameters-fullUrl")
public class ParametersFullUrlExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
