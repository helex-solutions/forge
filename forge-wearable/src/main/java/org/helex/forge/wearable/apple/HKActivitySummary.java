package org.helex.forge.wearable.apple;

import java.time.LocalDate;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Element;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKActivitySummary")
public class HKActivitySummary extends Element {
    private LocalDate date;

    private String activityMoveMode;

    private HKActivityRingTotal activeEnergyBurned;

    private HKActivityRingTotal appleMoveTime;

    private HKActivityRingTotal appleExerciseTime;

    private HKActivityRingTotal appleStandHours;
}
