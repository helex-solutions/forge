package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.ParameterDefinition;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The definition of a parameter that is expected to be provided as part of the invocation of the trigger.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-parameterDefinition}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-parameterDefinition")
public class CqfParameterDefinitionExtension extends ExtensionModel {

    /** FHIR {@code valueParameterDefinition}. */
    private ParameterDefinition value;
}
