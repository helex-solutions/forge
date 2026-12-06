package org.helex.forge.wearable.fitbit;

import java.math.BigDecimal;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/fitbit/FitbitHeartRateZone")
public class FitbitHeartRateZone extends Element {
    private String name;

    private Integer min;

    private Integer max;

    private Integer minutes;

    private BigDecimal caloriesOut;
}
