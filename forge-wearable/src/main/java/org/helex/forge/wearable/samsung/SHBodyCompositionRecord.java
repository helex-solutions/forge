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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/samsung/SHBodyCompositionRecord")
public class SHBodyCompositionRecord extends SHHealthDataPoint {
    private BigDecimal weight;

    private BigDecimal bodyFatPercent;

    private BigDecimal skeletalMuscleMass;

    private BigDecimal bodyWaterPercent;

    private BigDecimal bodyMassIndex;

    private BigDecimal basalMetabolicRate;

    private BigDecimal fatMass;

    private BigDecimal fatFreeMass;
}
