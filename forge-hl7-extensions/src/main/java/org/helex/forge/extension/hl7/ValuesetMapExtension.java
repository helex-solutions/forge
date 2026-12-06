package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A concept map that may help with understanding the use of the value set. For example, the concept map may supply a set of translations used or intended to be used with this value set.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-map}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-map")
public class ValuesetMapExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
