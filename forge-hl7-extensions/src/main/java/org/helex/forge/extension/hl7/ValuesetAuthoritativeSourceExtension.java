package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A reference to the authoritative accessible, persisted source of truth of the entire Value Set Definition, including textual information and available versions.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-authoritativeSource}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-authoritativeSource")
public class ValuesetAuthoritativeSourceExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
