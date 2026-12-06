package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * if ture, indicates that the concept is deprecated from the value set - that is, it should not be used, and is planned to be withdrawn.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-deprecated}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-deprecated")
public class ValuesetDeprecatedExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
