package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * When present, this extension indicates that the date of a period start or end is uncertain and falls within its own period. DEPRECATED: use [uncertainPeriod](StructureDefinition-uncertainPeriod.html) instead.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/timing-uncertainDate}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/timing-uncertainDate")
public class TimingUncertainDateExtension extends ExtensionModel {

    /** FHIR {@code valuePeriod}. */
    private Period value;
}
