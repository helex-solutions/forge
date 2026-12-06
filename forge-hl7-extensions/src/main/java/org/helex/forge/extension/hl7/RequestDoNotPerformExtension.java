package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * If true indicates that the request is asking for the specified action to not occur.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/request-doNotPerform}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/request-doNotPerform")
public class RequestDoNotPerformExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
