package org.helex.forge.wearable.fitbit;

import java.math.BigDecimal;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/fitbit/FitbitActivitySummary")
public class FitbitActivitySummary extends Element {
    private LocalDate date;

    private Integer steps;

    private BigDecimal distanceKm;

    private Integer floors;

    private BigDecimal elevation;

    private BigDecimal caloriesOut;

    private BigDecimal activityCalories;

    private BigDecimal caloriesBMR;

    private BigDecimal marginalCalories;

    private Integer restingHeartRate;

    private Integer sedentaryMinutes;

    private Integer lightlyActiveMinutes;

    private Integer fairlyActiveMinutes;

    private Integer veryActiveMinutes;
}
