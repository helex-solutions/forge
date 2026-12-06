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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/fitbit/FitbitCardioFitnessRecord")
public class FitbitCardioFitnessRecord extends Element {
    private OffsetDateTime dateTime;

    private BigDecimal vo2Max;

    private BigDecimal vo2MaxLow;

    private BigDecimal vo2MaxHigh;
}
