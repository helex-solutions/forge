package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The logical URL of the ValueSet definition that was used to generate this expansion. valueset.url should be used instead of this extension.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-expansionSource}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-expansionSource")
public class ValuesetExpansionSourceExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
