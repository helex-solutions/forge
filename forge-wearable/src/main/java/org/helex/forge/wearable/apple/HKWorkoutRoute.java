package org.helex.forge.wearable.apple;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKWorkoutRoute")
public class HKWorkoutRoute extends HKSample {
    private String parentWorkoutUuid;

    private String gpxFileReference;

    private Integer count;

    private List<Locations> locations;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Locations extends BackboneElement {
        private OffsetDateTime timestamp;

        private BigDecimal latitude;

        private BigDecimal longitude;

        private BigDecimal altitude;

        private BigDecimal horizontalAccuracy;

        private BigDecimal verticalAccuracy;

        private BigDecimal speed;

        private BigDecimal course;
    }
}
