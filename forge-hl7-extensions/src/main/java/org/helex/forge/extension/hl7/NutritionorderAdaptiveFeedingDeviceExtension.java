package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Materials used or needed to feed the patient.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/nutritionorder-adaptiveFeedingDevice}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/nutritionorder-adaptiveFeedingDevice")
public class NutritionorderAdaptiveFeedingDeviceExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
