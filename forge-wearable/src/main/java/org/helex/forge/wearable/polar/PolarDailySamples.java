package org.helex.forge.wearable.polar;

import java.time.LocalDate;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Element;
import org.helex.forge.validation.TypeForged;

/**
 * The regular per-sample activity series of one Polar Flow daily-activity export
 * ({@code activity-*.json} {@code samples}) — MET and step samples at a fixed cadence
 * (30 s in the observed exports). Kept separate from the {@link PolarDailyActivity}
 * summary so the summary row stays small; these feed the WEAR.02 SampledData grid.
 *
 * <p>Hand-maintained. This class deliberately carries no {@code @Generated("forge-wearable-gen")}
 * marker, so {@code :forge-wearable:generateModels} preserves it instead of overwriting the
 * documentation in this file, none of which is in the wearable IG. The trade-off is that the fields
 * no longer follow the IG by themselves — check them by hand when it moves. The proper fix is to
 * emit javadoc from the SD and restore the marker: forge#110.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/polar/PolarDailySamples")
public class PolarDailySamples extends Element {

    private LocalDate date;

    private String deviceId;

    /** MET (metabolic equivalent) samples, seconds-from-midnight cadence. */
    private List<PolarTimedValue> mets;

    /** Step-count samples, seconds-from-midnight cadence. */
    private List<PolarTimedValue> steps;
}
