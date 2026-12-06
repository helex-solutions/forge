package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The URL pointing to a FHIR-defined protocol, guideline, orderset or other definition that is adhered to in whole or in part by the event or request resource.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-instantiatesCanonical}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-instantiatesCanonical")
public class WorkflowInstantiatesCanonicalExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
