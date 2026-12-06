package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A set of codes each of which specifies a certain subcategory of the name part in addition to the main name part type.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-EN-qualifier}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-EN-qualifier")
public class Iso21090ENQualifierExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
