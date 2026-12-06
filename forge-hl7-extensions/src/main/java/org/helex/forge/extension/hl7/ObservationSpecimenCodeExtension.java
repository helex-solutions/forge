package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A code representing the the type of specimen used for this observation. Should only be used if not implicit in the code found in `Observation.code`.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-specimenCode}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-specimenCode")
public class ObservationSpecimenCodeExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
