package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The default/suggested phrasing to use when prompting a human to capture the data element in question form (e.g. In a survey).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/elementdefinition-question}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/elementdefinition-question")
public class ElementdefinitionQuestionExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
