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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/samsung/SHStepCountRecord")
public class SHStepCountRecord extends SHHealthDataPoint {
    private Integer count;

    private BigDecimal distanceMeters;

    private BigDecimal energyKcal;

    private BigDecimal speedMetersPerSec;
}
