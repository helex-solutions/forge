package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Use this extension to indicate tha the element has an XML namespace different to http://hl7.org/fhir.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/elementdefinition-namespace}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/elementdefinition-namespace")
public class ElementdefinitionNamespaceExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
