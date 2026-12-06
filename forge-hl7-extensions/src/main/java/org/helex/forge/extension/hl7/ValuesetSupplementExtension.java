package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension declares that a value set depends on a particular [CodeSystem supplement](codesystem.html#supplements) and should not be used in its absence.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-supplement}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-supplement")
public class ValuesetSupplementExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
