package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An assertion of whether the code is case sensitive or not. This assertion SHALL be based on how the code system is defined. If the server generating the expansion does not know how the code system defined case sensitivity of codes, this extension SHALL NOT be used.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-caseSensitive}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-caseSensitive")
public class ValuesetCaseSensitiveExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
