package org.helex.forge.wearable.fitbit;

import java.time.OffsetDateTime;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/fitbit/FitbitSleepLevelSegment")
public class FitbitSleepLevelSegment extends Element {
    private OffsetDateTime dateTime;

    private String level;

    private Integer seconds;
}
