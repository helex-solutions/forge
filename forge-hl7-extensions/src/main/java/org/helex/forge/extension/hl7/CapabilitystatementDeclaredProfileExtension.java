package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension identifies a profile the system will recognize. If the system supports the _profile search parameter, it will be capable of searching on the profile. The system may support validation against the profile.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/capabilitystatement-declared-profile}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/capabilitystatement-declared-profile")
public class CapabilitystatementDeclaredProfileExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
