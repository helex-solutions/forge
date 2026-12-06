package org.helex.forge.wearable.fitbit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/fitbit/FitbitWeightLog")
public class FitbitWeightLog extends Element {
    private String logId;

    private LocalDate date;

    private LocalTime time;

    private BigDecimal weight;

    private BigDecimal bmi;

    private BigDecimal fat;

    private String source;
}
