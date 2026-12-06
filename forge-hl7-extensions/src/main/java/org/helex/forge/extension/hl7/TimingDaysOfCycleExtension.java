package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Days of a possibly repeating cycle on which the action is to be performed. The cycle is defined by the first action with a timing element that is a parent of the daysOfCycle.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/timing-daysOfCycle}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/timing-daysOfCycle")
public class TimingDaysOfCycleExtension extends ExtensionModel {

    /** {@code extension[day]} (1..*) — value[x] = {@code integer}. */
    private Day day;

    /** {@code extension[day].value[x]} ({@code integer}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Day extends ExtensionModel {
        private Integer value;
    }
}
