package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Defines the level of expectation associated with a given system capability. See the capabilitystatement-prohibited modifier extension to set expectations to *not* support a feature.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/capabilitystatement-expectation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/capabilitystatement-expectation")
public class CapabilitystatementExpectationExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
