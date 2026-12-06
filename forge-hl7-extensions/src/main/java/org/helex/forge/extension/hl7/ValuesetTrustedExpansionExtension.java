package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A trusted FHIR terminology server endpoint (the [base] url of the FHIR server) where an expansion of the valueset may be performed.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-trusted-expansion}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-trusted-expansion")
public class ValuesetTrustedExpansionExtension extends ExtensionModel {

    /** FHIR {@code valueUrl}. */
    private String value;
}
