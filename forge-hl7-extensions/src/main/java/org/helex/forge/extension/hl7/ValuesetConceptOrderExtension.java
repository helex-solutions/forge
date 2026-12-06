package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies the relative order in which concepts within the value set should be presented to a user.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-conceptOrder}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-conceptOrder")
public class ValuesetConceptOrderExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
