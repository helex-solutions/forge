package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Surfaces the CQL type of the parameter definition on which it appears.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-cqlType}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-cqlType")
public class CqfCqlTypeExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
