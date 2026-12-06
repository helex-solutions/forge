package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Provides a default value for a parameter definition.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-defaultValue}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-defaultValue")
public class CqfDefaultValueExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
