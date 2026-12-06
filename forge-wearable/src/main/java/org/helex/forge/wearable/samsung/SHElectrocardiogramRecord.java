package org.helex.forge.wearable.samsung;

import java.math.BigDecimal;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/samsung/SHElectrocardiogramRecord")
public class SHElectrocardiogramRecord extends SHHealthDataPoint {
    private String classification;

    private BigDecimal averageHeartRate;

    private BigDecimal samplingFrequency;

    private Integer numberOfVoltageMeasurements;

    private List<VoltageMeasurements> voltageMeasurements;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class VoltageMeasurements extends BackboneElement {
        private BigDecimal timeSinceSampleStart;

        private BigDecimal voltage;
    }
}
