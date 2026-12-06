package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Delimiters are printed without framing white space. If no value component is provided, the delimiter appears as a line break.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-delimiter}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-ADXP-delimiter")
public class Iso21090ADXPDelimiterExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
