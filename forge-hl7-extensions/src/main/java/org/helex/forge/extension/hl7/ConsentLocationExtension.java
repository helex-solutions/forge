package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Restricts this exception to only apply a specific location as defined.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/consent-location}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/consent-location")
public class ConsentLocationExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
