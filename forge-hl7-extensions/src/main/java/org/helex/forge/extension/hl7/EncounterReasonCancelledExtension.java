package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * If the encountered was cancelled after it was planned, why? Applies only if the status is cancelled.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/encounter-reasonCancelled}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/encounter-reasonCancelled")
public class EncounterReasonCancelledExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
