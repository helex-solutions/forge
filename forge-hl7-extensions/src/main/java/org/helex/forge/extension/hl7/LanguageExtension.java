package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The Human Language of the item.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/language}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/language")
public class LanguageExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
