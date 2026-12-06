package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Explains why an invariant is labelled as a best practice invariant.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/elementdefinition-bestpractice-explanation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/elementdefinition-bestpractice-explanation")
public class ElementdefinitionBestpracticeExplanationExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
