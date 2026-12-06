package org.helex.forge.wearable.apple;

import java.time.OffsetDateTime;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.Element;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKWorkoutEvent")
public class HKWorkoutEvent extends Element {
    private String type;

    private DateInterval dateInterval;

    private HKMetadata metadata;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class DateInterval extends BackboneElement {
        private OffsetDateTime start;

        private OffsetDateTime end;
    }
}
