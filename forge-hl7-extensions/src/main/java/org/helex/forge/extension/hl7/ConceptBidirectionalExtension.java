package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Set to true if the concept map can be safely intepreted in reverse.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/concept-bidirectional}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/concept-bidirectional")
public class ConceptBidirectionalExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
