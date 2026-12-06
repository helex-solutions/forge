package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Status code taken from [HL7 template specification](http://www.hl7.org/implement/standards/product_brief.cfm?product_id=377) - allows for alignment with the template DSTU, and has more authoring status codes.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-template-status}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-template-status")
public class StructuredefinitionTemplateStatusExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
