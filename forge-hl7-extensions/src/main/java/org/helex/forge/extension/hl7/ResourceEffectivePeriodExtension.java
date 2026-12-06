package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The period during which the resource content was or is planned to be effective.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/resource-effectivePeriod}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/resource-effectivePeriod")
public class ResourceEffectivePeriodExtension extends ExtensionModel {

    /** FHIR {@code valuePeriod}. */
    private Period value;
}
