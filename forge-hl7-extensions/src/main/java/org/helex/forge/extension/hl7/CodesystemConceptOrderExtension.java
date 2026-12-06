package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies the relative order in which concepts within the value set should be presented to a user. This extension has been deprecated and is not recommended for use as the purpose of this extension does not make sense for a code system.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/codesystem-conceptOrder}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/codesystem-conceptOrder")
public class CodesystemConceptOrderExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
