package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * When present, this extension indicates that the event actually only occurs on the specified days of the month, on the times as otherwise specified by the timing schedule.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/timing-dayOfMonth}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/timing-dayOfMonth")
public class TimingDayOfMonthExtension extends ExtensionModel {

    /** FHIR {@code valuePositiveInt}. */
    private Integer value;
}
