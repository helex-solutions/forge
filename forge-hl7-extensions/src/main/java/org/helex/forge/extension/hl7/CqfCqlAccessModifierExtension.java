package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates the access modifier (i.e. public or private) of a CQL declaration. When CQL library declarations are represented in FHIR structures such as ParameterDefinition, this extension represents the access modifier of the declaration.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-cqlAccessModifier}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-cqlAccessModifier")
public class CqfCqlAccessModifierExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
