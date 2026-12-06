package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Duration;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies the duration of the period, based on the starting date, rather than specifying the end date of the period.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-periodDuration}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-periodDuration")
public class ArtifactPeriodDurationExtension extends ExtensionModel {

    /** FHIR {@code valueDuration}. */
    private Duration value;
}
