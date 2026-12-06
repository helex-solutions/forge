package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Further conditions, problems, diagnoses, procedures or events or the substance that preceded this Condition.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/condition-occurredFollowing}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/condition-occurredFollowing")
public class ConditionOccurredFollowingExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableConcept}. */
    private CodeableConcept value;
}
