package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Provides a link to an assessment of prognosis or risk as informed by the diagnostic results (For example, genetic results and possibly by patient genetic family history information). This extension is used when need RiskAssessment as an alternate choice for `Observation.hasMember` or `DiagnosticReport.result`.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/diagnosticReport-risk}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/diagnosticReport-risk")
public class DiagnosticReportRiskExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
