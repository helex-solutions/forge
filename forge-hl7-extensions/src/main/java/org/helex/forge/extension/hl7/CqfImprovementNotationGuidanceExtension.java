package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Narrative text to explain the improvement notation and how to interpret it.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-improvementNotationGuidance}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-improvementNotationGuidance")
public class CqfImprovementNotationGuidanceExtension extends ExtensionModel {

    /** FHIR {@code valueMarkdown}. */
    private String value;
}
