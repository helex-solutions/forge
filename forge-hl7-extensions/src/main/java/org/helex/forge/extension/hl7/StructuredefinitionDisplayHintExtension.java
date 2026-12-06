package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Hinting information for the narrative generator - a series of name: value; pairs.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-display-hint}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-display-hint")
public class StructuredefinitionDisplayHintExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
