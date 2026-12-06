package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Timing;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The schedule that was followed. Use Procedure.occurrenceTiming in R5+
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/procedure-schedule}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/procedure-schedule")
public class ProcedureScheduleExtension extends ExtensionModel {

    /** FHIR {@code valueTiming}. */
    private Timing value;
}
