package org.helex.forge.wearable.polar;

import java.time.LocalDate;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Element;
import org.helex.forge.validation.TypeForged;

/**
 * One day of Polar 24/7 continuous heart rate (Polar Flow export {@code 247ohr_*.json},
 * one {@code deviceDays[]} entry). The samples are <b>irregular</b> — dense (~1 s) during
 * activity, sparse (~5 min) at rest — so they are a point series to be LTTB-resampled
 * onto a regular grid downstream (WEAR.02), not a fixed-cadence run.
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/polar/PolarContinuousHeartRate")
public class PolarContinuousHeartRate extends Element {

    private LocalDate date;

    private String deviceId;

    /** Irregular (secondsFromDayStart, bpm) points across the local day. */
    private List<PolarHeartRatePoint> samples;
}
