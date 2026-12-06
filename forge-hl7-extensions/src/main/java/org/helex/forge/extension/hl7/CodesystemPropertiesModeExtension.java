package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The extent to which the properties of the code system (including the filters) are represented in this resource instance.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/codesystem-properties-mode}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/codesystem-properties-mode")
public class CodesystemPropertiesModeExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
