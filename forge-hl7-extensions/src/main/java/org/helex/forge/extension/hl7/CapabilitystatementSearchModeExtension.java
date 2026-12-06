package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Which search modes the server supports: GET, POST, or both.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/capabilitystatement-search-mode}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/capabilitystatement-search-mode")
public class CapabilitystatementSearchModeExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
