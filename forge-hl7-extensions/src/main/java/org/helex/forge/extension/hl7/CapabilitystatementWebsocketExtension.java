package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Where the server provides its web socket end-point. Note: this extension is deprecated because it's poorly defined and is also over-constrained to just 1 occurrence. If there is a need for an extension like this as a common extension, please submit a change request and we will create one that is better defined, clear about its purpose, and has an appropriate cardinality.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/capabilitystatement-websocket}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/capabilitystatement-websocket")
public class CapabilitystatementWebsocketExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
