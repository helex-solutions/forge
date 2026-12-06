package org.helex.forge.wearable.fitbit;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/fitbit/FitbitSpO2Record")
public class FitbitSpO2Record extends Element {
    private OffsetDateTime dateTime;

    private BigDecimal avgPercent;

    private BigDecimal minPercent;

    private BigDecimal maxPercent;

    private List<FitbitIntradayPoint> points;
}
