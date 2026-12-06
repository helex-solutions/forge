package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This artifact was algorithmically produced by applying the referenced artifact to the context relevant for this request.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-generatedFrom}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-generatedFrom")
public class WorkflowGeneratedFromExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
