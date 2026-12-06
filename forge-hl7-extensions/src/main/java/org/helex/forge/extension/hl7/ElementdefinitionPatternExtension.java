package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A pattern that all the target resources follow - that is, a pattern that they all declare their relationship to.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/elementdefinition-pattern}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/elementdefinition-pattern")
public class ElementdefinitionPatternExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
