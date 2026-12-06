package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A code that represents the preferred display order of the components of this human name.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/humanname-assembly-order}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/humanname-assembly-order")
public class HumannameAssemblyOrderExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
