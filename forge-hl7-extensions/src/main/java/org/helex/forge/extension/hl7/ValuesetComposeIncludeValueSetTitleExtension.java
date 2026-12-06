package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Human readable name for the included Value Set. This extension is deprecated. Please use https://hl7.org/fhir/extensions/StructureDefinition-display.html to provide a value set title in a value set definition.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-compose-include-valueSetTitle}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-compose-include-valueSetTitle")
public class ValuesetComposeIncludeValueSetTitleExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
