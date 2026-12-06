package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Used to denote condition context for genetic testing, which may influence reported variants and interpretation for large genomic testing panels e.g. lung cancer or familial breast cancer.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/DiagnosticReport-geneticsAssessedCondition}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DiagnosticReport-geneticsAssessedCondition")
public class DiagnosticReportGeneticsAssessedConditionExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
