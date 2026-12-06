package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The title or other name to display when referencing a resource by canonical URL.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/display}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/display")
public class DisplayExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
