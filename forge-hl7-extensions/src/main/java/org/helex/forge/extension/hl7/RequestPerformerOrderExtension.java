package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies the relative preference of alternative performers when the request lists multiple performers.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/request-performerOrder}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/request-performerOrder")
public class RequestPerformerOrderExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
