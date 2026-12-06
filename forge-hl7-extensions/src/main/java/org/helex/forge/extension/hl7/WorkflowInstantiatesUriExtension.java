package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The URL pointing to an externally maintained protocol, guideline, orderset or other definition that is adhered to in whole or in part by the event or request resource.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-instantiatesUri}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-instantiatesUri")
public class WorkflowInstantiatesUriExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
