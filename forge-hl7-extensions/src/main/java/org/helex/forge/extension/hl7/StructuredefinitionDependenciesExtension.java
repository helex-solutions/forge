package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Instances can only be valid against this StructureDefinition, if they also sucessfully validate against the dependent profile identified in this extension.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-dependencies}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-dependencies")
public class StructuredefinitionDependenciesExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
