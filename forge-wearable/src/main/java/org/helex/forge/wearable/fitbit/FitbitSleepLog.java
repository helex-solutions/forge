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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/fitbit/FitbitSleepLog")
public class FitbitSleepLog extends Element {
    private String logId;

    private String type;

    private OffsetDateTime startTime;

    private OffsetDateTime endTime;

    private Integer duration;

    private Integer minutesAsleep;

    private Integer minutesAwake;

    private Integer minutesAfterWakeup;

    private Integer timeInBed;

    private BigDecimal efficiency;

    private Boolean mainSleep;

    private List<FitbitSleepLevelSegment> levelSegments;
}
