package org.helex.forge.wearable.samsung;

import java.math.BigDecimal;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/samsung/SHExerciseSession")
public class SHExerciseSession extends SHHealthDataPoint {
    private String exerciseType;

    private Integer activeDurationSeconds;

    private Integer totalDurationSeconds;

    private BigDecimal distanceMeters;

    private BigDecimal energyKcal;

    private Integer steps;

    private BigDecimal meanHeartRateBpm;

    private BigDecimal minHeartRateBpm;

    private BigDecimal maxHeartRateBpm;

    private BigDecimal maxSpeedMetersPerSec;
}
