package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A plan, proposal or order that is fulfilled in whole or in part by this event.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/event-basedOn}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/event-basedOn")
public class EventBasedOnExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
