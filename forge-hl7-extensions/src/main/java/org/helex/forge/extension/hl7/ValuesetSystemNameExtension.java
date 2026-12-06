package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The human-readable name for the code system. This extension is deprecated. Please use https://hl7.org/fhir/extensions/StructureDefinition-display.html to provide a code system name in a value set definition.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/valueset-systemName}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/valueset-systemName")
public class ValuesetSystemNameExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
