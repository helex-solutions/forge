package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates one of the resources that was used to infer the specified maturity or standards status.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-conformance-derivedFrom}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-conformance-derivedFrom")
public class StructuredefinitionConformanceDerivedFromExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
