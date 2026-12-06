package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Asserts that instances that are valid against the profile declaring this extension are also automatically valid against the StructureDefinition referenced by this extension.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-compliesWithProfile}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-compliesWithProfile")
public class StructuredefinitionCompliesWithProfileExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
