package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates an authoritative source for performing value set expansions.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/codesystem-trusted-expansion}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/codesystem-trusted-expansion")
public class CodesystemTrustedExpansionExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
