package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Declares what the source of this parameter is.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-parameterSource}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-parameterSource")
public class ValuesetParameterSourceExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
