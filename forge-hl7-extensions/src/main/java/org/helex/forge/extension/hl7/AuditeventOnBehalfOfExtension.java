package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * When an AuditEvent is attributed to an agent that is acting on behalf of another agent. Typically needed when multiple agents are acting on behalf of different organizations, and when PractitionerRole is not appropriate.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/auditevent-OnBehalfOf}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/auditevent-OnBehalfOf")
public class AuditeventOnBehalfOfExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
