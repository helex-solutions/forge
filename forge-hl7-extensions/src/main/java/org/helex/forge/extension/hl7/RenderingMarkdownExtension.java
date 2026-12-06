package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This is an equivalent of the string on which the extension is sent, but includes additional markdown (see documentation about [markdown](datatypes.html#markdown). Note that using HTML [xhtml](StructureDefinition-rendering-xhtml.html) can allow for greater precision of display.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/rendering-markdown}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/rendering-markdown")
public class RenderingMarkdownExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
