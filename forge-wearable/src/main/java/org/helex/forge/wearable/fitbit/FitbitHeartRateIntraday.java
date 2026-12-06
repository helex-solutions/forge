package org.helex.forge.wearable.fitbit;

import java.time.LocalDate;
import java.util.List;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/fitbit/FitbitHeartRateIntraday")
public class FitbitHeartRateIntraday extends Element {
    private LocalDate date;

    private Integer restingHeartRate;

    private String detailLevel;

    private List<FitbitHeartRateZone> zones;

    private List<FitbitIntradayPoint> points;
}
