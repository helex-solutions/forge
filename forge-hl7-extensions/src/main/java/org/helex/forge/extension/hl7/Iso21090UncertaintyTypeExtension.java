package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A code specifying the type of probability distribution for the uncertainty.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-uncertaintyType}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-uncertaintyType")
public class Iso21090UncertaintyTypeExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
