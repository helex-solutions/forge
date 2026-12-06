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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/samsung/SHBloodPressureRecord")
public class SHBloodPressureRecord extends SHHealthDataPoint {
    private BigDecimal systolic;

    private BigDecimal diastolic;

    private BigDecimal meanArterialPressure;

    private BigDecimal pulseRate;

    private String measurementContext;
}
