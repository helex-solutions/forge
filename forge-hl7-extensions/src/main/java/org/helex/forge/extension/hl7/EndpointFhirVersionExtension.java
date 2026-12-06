package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The Patient Access Endpoint's FHIR Version. This Extension is a denormalization to help clients focus on supported endpoints.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/endpoint-fhir-version}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/endpoint-fhir-version")
public class EndpointFhirVersionExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
