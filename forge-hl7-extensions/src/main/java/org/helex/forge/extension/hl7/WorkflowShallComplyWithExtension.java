package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * In satisfying this request or instantiating this definition, the expectations defined in the Definition resource are expected to be met. (This allows requirements defined elsewhere to be brought into play by reference rather than providing all of the detail in-line necessary to satisfy the referenced Definition.).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-shallComplyWith}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-shallComplyWith")
public class WorkflowShallComplyWithExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
