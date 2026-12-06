package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * When the base type is an abstract type (e.g. Resource or Element) then this extension defines which concrete types are allowed to be used for a parameter. In the absence of this extension, any type is allowed. Replaced by OperationDefinition.parameter.allowedType in R5+
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/operationdefinition-allowed-type}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/operationdefinition-allowed-type")
public class OperationdefinitionAllowedTypeExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
