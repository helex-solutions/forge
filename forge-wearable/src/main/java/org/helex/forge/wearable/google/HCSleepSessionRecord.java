package org.helex.forge.wearable.google;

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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/google/HCSleepSessionRecord")
public class HCSleepSessionRecord extends HCIntervalRecord {
    private String title;

    private String notes;

    private List<Stages> stages;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Stages extends BackboneElement {
        private OffsetDateTime startTime;

        private OffsetDateTime endTime;

        private String stage;
    }
}
