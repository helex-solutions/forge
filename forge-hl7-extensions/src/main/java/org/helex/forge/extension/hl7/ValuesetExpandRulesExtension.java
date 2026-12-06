package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Defines how concepts are processed into the expansion when it's for UI presentation.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-expand-rules}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-expand-rules")
public class ValuesetExpandRulesExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
