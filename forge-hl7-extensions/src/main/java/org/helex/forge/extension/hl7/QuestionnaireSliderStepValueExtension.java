package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * For slider-based controls, indicates the step size to use when toggling the control up or down.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaire-sliderStepValue}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaire-sliderStepValue")
public class QuestionnaireSliderStepValueExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
