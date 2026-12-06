package org.helex.forge.wearable.fitbit;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/fitbit/FitbitBreathingRateRecord")
public class FitbitBreathingRateRecord extends Element {
    private OffsetDateTime dateTime;

    private BigDecimal fullSleepBreathingRate;

    private BigDecimal deepSleepBreathingRate;

    private BigDecimal lightSleepBreathingRate;

    private BigDecimal remSleepBreathingRate;
}
