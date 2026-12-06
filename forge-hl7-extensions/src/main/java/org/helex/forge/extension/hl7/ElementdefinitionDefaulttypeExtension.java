package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The default type that applies if the instance doesn't specify a particular type, and there is a choice of types. Only for use on logical models.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/elementdefinition-defaulttype}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/elementdefinition-defaulttype")
public class ElementdefinitionDefaulttypeExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
