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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/samsung/SHHeartRateRecord")
public class SHHeartRateRecord extends SHHealthDataPoint {
    private BigDecimal beatsPerMinute;

    private BigDecimal min;

    private BigDecimal max;

    private String measurementContext;
}
