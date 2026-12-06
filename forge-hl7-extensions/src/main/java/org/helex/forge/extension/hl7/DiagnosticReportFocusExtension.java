package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * States what the diagnostic report is about if it is not the subject of the report
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/diagnosticReport-focus}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/diagnosticReport-focus")
public class DiagnosticReportFocusExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
