package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The minimum number of characters that must be present in the simple data type to be considered a "valid" instance.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/minLength}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/minLength")
public class MinLengthExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
