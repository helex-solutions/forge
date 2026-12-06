package org.helex.forge.wearable.apple;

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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKWorkoutActivity")
public class HKWorkoutActivity extends Element {
    private String uuid;

    private OffsetDateTime startDate;

    private OffsetDateTime endDate;

    private BigDecimal duration;

    private HKWorkoutConfiguration workoutConfiguration;

    private List<HKWorkoutEvent> workoutEvents;

    private HKMetadata metadata;
}
