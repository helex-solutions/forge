package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Name Representation.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-EN-representation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-EN-representation")
public class Iso21090ENRepresentationExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
