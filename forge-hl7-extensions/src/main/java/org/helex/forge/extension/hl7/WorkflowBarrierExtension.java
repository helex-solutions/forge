package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Any obstacle that limits or prevents obtaining care. Barriers in health and social care include, but are not limited to, physical barriers, psychological barriers, physiological barriers, financial barriers, geographical barriers, cultural/language barriers and resource barriers.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-barrier}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-barrier")
public class WorkflowBarrierExtension extends ExtensionModel {

    /** FHIR {@code valueCodeableReference}. */
    private CodeableReference value;
}
