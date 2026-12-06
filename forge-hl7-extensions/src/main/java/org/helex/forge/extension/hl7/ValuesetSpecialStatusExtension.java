package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A special note for implementers about the status of the resource. This extension is deprecated as Terminology Infrastructure was unable to determine a use for it.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-special-status}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-special-status")
public class ValuesetSpecialStatusExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
