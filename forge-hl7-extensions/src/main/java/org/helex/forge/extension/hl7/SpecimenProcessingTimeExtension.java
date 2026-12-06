package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Period;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Period or duration of processing. This is no longer relevant for R6 due to a matching element in R6. This extension is now deprecated.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/specimen-processingTime}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/specimen-processingTime")
public class SpecimenProcessingTimeExtension extends ExtensionModel {

    /** FHIR {@code valuePeriod}. */
    private Period value;
}
