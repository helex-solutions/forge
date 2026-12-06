package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A subsection of a municipality.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-precinct}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-precinct")
public class Iso21090ADXPPrecinctExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
