package org.helex.forge.wearable.apple;

import java.math.BigDecimal;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKWorkout")
public class HKWorkout extends HKSample {
    private String workoutActivityType;

    private BigDecimal duration;

    private HKQuantity totalEnergyBurned;

    private HKQuantity totalDistance;

    private HKQuantity totalSwimmingStrokeCount;

    private HKQuantity totalFlightsClimbed;

    private List<HKWorkoutEvent> workoutEvents;

    private List<HKWorkoutActivity> workoutActivities;

    private List<HKWorkoutStatistics> workoutStatistics;
}
