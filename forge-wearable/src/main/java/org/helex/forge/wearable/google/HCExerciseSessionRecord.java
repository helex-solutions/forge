package org.helex.forge.wearable.google;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.validation.TypeForged;

/**
 * {@code HCExerciseSessionRecord} — see the field documentation below.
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/google/HCExerciseSessionRecord")
public class HCExerciseSessionRecord extends HCIntervalRecord {
    private String exerciseType;

    private String title;

    private String notes;

    private List<Segments> segments;

    private List<Laps> laps;

    /** Distance over the session, metres — summed by the sending app from the Distance records inside it. */
    private BigDecimal totalDistance;

    /** Active energy over the session, kcal — summed from the ActiveCaloriesBurned records inside it. */
    private BigDecimal totalActiveCalories;

    /** Heart rate during the session, beats per minute — from the HeartRate samples inside it. */
    private BigDecimal heartRateAverage;

    private BigDecimal heartRateMinimum;

    private BigDecimal heartRateMaximum;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Segments extends BackboneElement {
        private OffsetDateTime startTime;

        private OffsetDateTime endTime;

        private String segmentType;

        private Integer repetitions;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Laps extends BackboneElement {
        private OffsetDateTime startTime;

        private OffsetDateTime endTime;

        private BigDecimal length;
    }
}
