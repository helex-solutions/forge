package org.helex.forge.wearable.apple;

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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKElectrocardiogram")
public class HKElectrocardiogram extends HKSample {
    private String classification;

    private HKQuantity averageHeartRate;

    private HKQuantity samplingFrequency;

    private Integer numberOfVoltageMeasurements;

    private String symptomsStatus;

    private String algorithmVersion;

    private List<VoltageMeasurements> voltageMeasurements;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class VoltageMeasurements extends BackboneElement {
        private BigDecimal timeSinceSampleStart;

        private HKQuantity voltage;
    }
}
