package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This indicates a separate conformance resource instance that is superseded by the current instance.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/replaces}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/replaces")
public class ReplacesExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
