package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies the maximum number of decimal places that may be specified for the data element.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/maxDecimalPlaces}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/maxDecimalPlaces")
public class MaxDecimalPlacesExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
