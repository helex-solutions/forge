package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Used when the actual type is not allowed by the definition of the element. In general, this should only arise when wrangling between versions using cross-version extensions - see [Cross Version Extensions](versions.html#extensions).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/_datatype}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/_datatype")
public class DatatypeExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
