package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates that this event is relevant to the specified research study(ies).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-researchStudy}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-researchStudy")
public class WorkflowResearchStudyExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
