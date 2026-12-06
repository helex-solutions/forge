package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The time stamp associated with the generation of the analytical result.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/observation-analysis-date-time}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/observation-analysis-date-time")
public class ObservationAnalysisDateTimeExtension extends ExtensionModel {

    /** FHIR {@code valueDateTime}. */
    private OffsetDateTime value;
}
