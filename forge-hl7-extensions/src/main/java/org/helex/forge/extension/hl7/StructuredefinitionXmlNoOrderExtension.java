package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Whether elements can come in any order in XML.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-xml-no-order}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-xml-no-order")
public class StructuredefinitionXmlNoOrderExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
