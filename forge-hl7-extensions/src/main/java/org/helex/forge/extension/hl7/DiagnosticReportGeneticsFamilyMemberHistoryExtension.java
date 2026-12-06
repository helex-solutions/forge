package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Significant health events and conditions for a person related to the patient relevant in the context of care for the patient.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/DiagnosticReport-geneticsFamilyMemberHistory}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DiagnosticReport-geneticsFamilyMemberHistory")
public class DiagnosticReportGeneticsFamilyMemberHistoryExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
