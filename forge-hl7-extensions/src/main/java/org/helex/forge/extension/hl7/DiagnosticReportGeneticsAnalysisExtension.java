package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Knowledge-based comments on the effect of the sequence on patient's condition/medication reaction.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/DiagnosticReport-geneticsAnalysis}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DiagnosticReport-geneticsAnalysis")
public class DiagnosticReportGeneticsAnalysisExtension extends ExtensionModel {

    /** {@code extension[type]} (1..1) — value[x] = {@code CodeableConcept}. */
    private Type type;
    /** {@code extension[interpretation]} (0..1) — value[x] = {@code CodeableConcept}. */
    private Interpretation interpretation;

    /** {@code extension[type].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends ExtensionModel {
        private CodeableConcept value;
    }

    /** {@code extension[interpretation].value[x]} ({@code CodeableConcept}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Interpretation extends ExtensionModel {
        private CodeableConcept value;
    }
}
