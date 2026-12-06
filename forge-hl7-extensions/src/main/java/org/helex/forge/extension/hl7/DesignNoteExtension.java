package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Information captured by the author/maintainer of the questionnaire for development purposes, not intended to be seen by users.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/designNote}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/designNote")
public class DesignNoteExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
