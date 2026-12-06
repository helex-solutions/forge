package org.helex.forge.wearable.apple;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Element;
import org.helex.forge.validation.TypeForged;

/**
 * One {@code <WorkoutStatistics>} of an Apple Health workout: a quantity type with its sum (distance, energy) or its
 * average / minimum / maximum (heart rate) over the workout, in {@link #unit}.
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKWorkoutStatistics")
public class HKWorkoutStatistics extends Element {
    /** Lower-camel suffix of {@code HKQuantityTypeIdentifier…}, e.g. {@code distanceWalkingRunning}, {@code heartRate}. */
    private String quantityType;

    private OffsetDateTime startDate;

    private OffsetDateTime endDate;

    private BigDecimal sum;

    private BigDecimal average;

    private BigDecimal minimum;

    private BigDecimal maximum;

    private String unit;
}
