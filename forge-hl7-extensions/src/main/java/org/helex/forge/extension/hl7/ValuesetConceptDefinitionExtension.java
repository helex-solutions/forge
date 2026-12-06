package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A definition that describes the meaning of this code when used as part of this value set. Use of this extension should NEVER result in a definition for a concept that changes the meaning of the concept as described in the code system. This SHALL only be used to further clarify or provide additional nuances to the meaning.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-concept-definition}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-concept-definition")
public class ValuesetConceptDefinitionExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
