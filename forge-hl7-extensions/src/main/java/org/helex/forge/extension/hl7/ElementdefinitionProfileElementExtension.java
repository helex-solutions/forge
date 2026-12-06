package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The specific element to use in the referenced profile, identified by the ElementDefinition.id. This is used when a backbone element is being profiled, rather than an established type.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/elementdefinition-profile-element}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/elementdefinition-profile-element")
public class ElementdefinitionProfileElementExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
