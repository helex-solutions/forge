package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates an HTML style that should be applied when rendering this element.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/rendering-style}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/rendering-style")
public class RenderingStyleExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
