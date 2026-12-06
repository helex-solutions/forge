package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates the date on which request or event resource that has a status of 'on-hold' or 'suspended' should be moved back to an active state.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/workflow-releaseDate}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/workflow-releaseDate")
public class WorkflowReleaseDateExtension extends ExtensionModel {

    /** FHIR {@code valueDateTime}. */
    private OffsetDateTime value;
}
