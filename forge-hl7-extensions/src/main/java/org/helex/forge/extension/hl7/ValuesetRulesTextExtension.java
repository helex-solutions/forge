package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An expression that provides an alternative definition of the content of the value set in some form that is not computable - e.g instructions that could only be followed by a human.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-rules-text}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-rules-text")
public class ValuesetRulesTextExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
