package org.helex.forge.wearable.samsung;

import java.math.BigDecimal;
import java.time.LocalDate;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/samsung/SHActivitySummaryRecord")
public class SHActivitySummaryRecord extends SHHealthDataPoint {
    private LocalDate date;

    private Integer steps;

    private BigDecimal distanceMeters;

    private BigDecimal activeEnergyKcal;

    private BigDecimal totalEnergyKcal;

    private Integer activeMinutes;

    private BigDecimal runDistanceMeters;

    private Integer sleepDurationMin;
}
