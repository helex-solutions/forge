package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The workflow status of the diagnostic report.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/diagnosticReport-workflowStatus}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/diagnosticReport-workflowStatus")
public class DiagnosticReportWorkflowStatusExtension extends ExtensionModel {

    /** {@code extension[value]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Value value;
    /** {@code extension[timestamp]} (1..1) — value[x] = {@code instant}. */
    private Timestamp timestamp;

    /** {@code extension[value].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Value extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[timestamp].value[x]} ({@code instant}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Timestamp extends ExtensionModel {
        private OffsetDateTime value;
    }
}
