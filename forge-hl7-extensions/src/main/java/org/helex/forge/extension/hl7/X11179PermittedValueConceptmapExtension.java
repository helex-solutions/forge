package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Expresses the linkage between the internal codes used for storage and the codes used for exchange.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/11179-permitted-value-conceptmap}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/11179-permitted-value-conceptmap")
public class X11179PermittedValueConceptmapExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
