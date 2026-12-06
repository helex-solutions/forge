package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A set of codes that defines what the server is capable of.
 *
 * <p>Canonical URL: {@code http://fhir-registry.smarthealthit.org/StructureDefinition/capabilities}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://fhir-registry.smarthealthit.org/StructureDefinition/capabilities")
public class CapabilitiesExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
