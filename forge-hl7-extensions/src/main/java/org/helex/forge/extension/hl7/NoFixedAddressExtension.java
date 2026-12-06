package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension applies to the Address data type and is used to indicate that a location address is not a fixed address for an individual.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/no-fixed-address}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/no-fixed-address")
public class NoFixedAddressExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
