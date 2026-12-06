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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/fitbit/FitbitHRVRecord")
public class FitbitHRVRecord extends Element {
    private OffsetDateTime dateTime;

    private BigDecimal dailyRmssd;

    private BigDecimal deepRmssd;

    private BigDecimal lowFrequency;

    private BigDecimal highFrequency;

    private BigDecimal coverage;

    private List<FitbitIntradayPoint> points;
}
