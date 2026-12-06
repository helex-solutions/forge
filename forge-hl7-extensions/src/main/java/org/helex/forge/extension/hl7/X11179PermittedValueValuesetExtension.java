package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Allows expressing the value set that must be stored internally by the system (as distinct from the base value set which defines values for exchange).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/11179-permitted-value-valueset}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/11179-permitted-value-valueset")
public class X11179PermittedValueValuesetExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
