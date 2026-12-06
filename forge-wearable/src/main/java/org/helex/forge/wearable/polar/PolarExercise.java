package org.helex.forge.wearable.polar;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Element;
import org.helex.forge.validation.TypeForged;

/**
 * One Polar training session ("exercise") summary, as returned by the Polar
 * AccessLink {@code GET /v3/exercises/{id}} endpoint. Dense per-second signal
 * streams are NOT carried here — they live in the companion
 * {@link PolarSampleSet} records (each carries this record's {@code id} as its
 * {@code exerciseId}), so
 * the summary row stays small and the sample runs stay compact.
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/polar/PolarExercise")
public class PolarExercise extends Element {

    /** Polar exercise id (stable across syncs). */
    private String id;

    private OffsetDateTime uploadTime;

    /** Absolute AccessLink user URL, e.g. {@code https://.../v3/users/12345678}. */
    private String polarUser;

    private Long transactionId;

    /** Human-readable device model name, e.g. {@code Polar Vantage V3}. */
    private String device;

    /** Device serial / hardware id — the natural key for the paired FHIR Device. */
    private String deviceId;

    /** Session start, offset applied from {@code start-time-utc-offset}. */
    private OffsetDateTime startTime;

    /** Original UTC offset in minutes, retained for fidelity. */
    private Integer startTimeUtcOffset;

    /** ISO-8601 duration string, e.g. {@code PT1H0M25S}. */
    private String duration;

    private Integer calories;

    /** Metres. */
    private BigDecimal distance;

    private Integer heartRateAverage;

    private Integer heartRateMaximum;

    /** Polar Training Load (proprietary). */
    private BigDecimal trainingLoad;

    private String sport;

    private String detailedSportInfo;

    private Boolean hasRoute;

    private Integer fatPercentage;

    private Integer carbohydratePercentage;

    private Integer proteinPercentage;

    private Integer runningIndex;
}
