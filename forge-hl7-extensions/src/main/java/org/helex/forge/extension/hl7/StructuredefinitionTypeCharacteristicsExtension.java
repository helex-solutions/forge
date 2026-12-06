package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A code that indicates that a particular type characteristic and its associated element definition aspects apply to this type.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-type-characteristics}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-type-characteristics")
public class StructuredefinitionTypeCharacteristicsExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
