package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The base name of a roadway or artery recognized by a municipality (excluding street type and direction).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-streetNameBase}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-streetNameBase")
public class Iso21090ADXPStreetNameBaseExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
