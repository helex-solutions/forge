package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Links to *Provenance* records for past versions of this resource that document key state transitions or updates that are deemed "relevant" or important to a user looking at the current version of the resource. E.g, when an observation was verified or corrected. This extension does not point to the Provenance associated with the current version of the resource - as it would be created after this version existed. The *Provenance* for the current version can be retrieved with a [` _revinclude`](s
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/event-eventHistory}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/event-eventHistory")
public class EventEventHistoryExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
