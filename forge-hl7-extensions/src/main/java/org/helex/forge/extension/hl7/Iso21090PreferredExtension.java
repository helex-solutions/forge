package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Flag denoting whether parent item is preferred - e.g., a preferred address or telephone number. DEPRECATED: Use rank element or extension instead
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/iso21090-preferred}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/iso21090-preferred")
public class Iso21090PreferredExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
