package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension is deprecated. The DiagnosticReport Location Performed is same as Event Location extension. Old description: Facility location where this report was prepared.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/diagnosticReport-locationPerformed}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/diagnosticReport-locationPerformed")
public class DiagnosticReportLocationPerformedExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
