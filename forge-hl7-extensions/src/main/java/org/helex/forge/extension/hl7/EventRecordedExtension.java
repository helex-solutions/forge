package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Captures the recorded date of the event.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/event-recorded}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/event-recorded")
public class EventRecordedExtension extends ExtensionModel {

    /** FHIR {@code valueDateTime}. */
    private OffsetDateTime value;
}
