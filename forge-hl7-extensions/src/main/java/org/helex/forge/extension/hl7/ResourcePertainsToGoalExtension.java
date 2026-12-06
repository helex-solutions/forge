package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates that the resource is related to either the measurement, achievement or progress towards the referenced goal. For example, a Procedure to exercise pertainsToGoal of losing weight.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/resource-pertainsToGoal}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/resource-pertainsToGoal")
public class ResourcePertainsToGoalExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
