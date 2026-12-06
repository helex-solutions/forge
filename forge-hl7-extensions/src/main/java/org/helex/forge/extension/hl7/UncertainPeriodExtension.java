package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Used to express an uncertain date(+time) value by specifying an allowed or observed upper and lower bound.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/uncertainPeriod}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/uncertainPeriod")
public class UncertainPeriodExtension extends ExtensionModel {

    /** FHIR {@code valuePeriod}. */
    private Period value;
}
