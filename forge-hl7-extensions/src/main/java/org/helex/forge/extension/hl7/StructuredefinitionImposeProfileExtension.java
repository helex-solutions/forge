package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Instances can only be valid against this profile, if they also successfully validate against the profile referenced by this extension.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-imposeProfile}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-imposeProfile")
public class StructuredefinitionImposeProfileExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
