package org.helex.forge.wearable.polar;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Element;
import org.helex.forge.validation.TypeForged;

/**
 * One day of Polar daily-activity summary, as found in the Polar Flow data
 * export ({@code activity-YYYY-MM-DD-*.json}). This is the resource the
 * AccessLink API cannot backfill — it only exists in the GDPR file export — so
 * it is the primary payload of the export importer.
 *
 * <p>Compact by design: the per-minute {@code samples} run and the raw
 * {@code activityLevels} breakdown are folded into a handful of scalar totals
 * ({@link #activeSeconds}, {@link #sedentarySeconds}) so a month of history is
 * one small row per day.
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/polar/PolarDailyActivity")
public class PolarDailyActivity extends Element {

    private LocalDate date;

    private Integer stepCount;

    /** Metres walked, from {@code summary.stepsDistance}. */
    private BigDecimal distanceMeters;

    private Integer calories;

    /** Sleep duration in seconds (from the ISO-8601 {@code summary.sleepDuration}). */
    private Integer sleepDurationSeconds;

    /** 0..1 sleep-quality score. */
    private BigDecimal sleepQuality;

    private Integer inactivityAlertCount;

    private BigDecimal dailyMetMinutes;

    /** Seconds in active levels (light / moderate / vigorous / continuous) — not sleep/sedentary. */
    private Integer activeSeconds;

    /** Seconds in the SEDENTARY activity level. */
    private Integer sedentarySeconds;

    /** Device that recorded the day, when present. */
    private String deviceId;
}
