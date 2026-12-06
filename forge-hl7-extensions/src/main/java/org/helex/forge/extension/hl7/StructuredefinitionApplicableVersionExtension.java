package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An additional version that this profile apples to, other than the version explicitly stated in StructureDefinition.fhirVersion.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-applicable-version}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-applicable-version")
public class StructuredefinitionApplicableVersionExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
