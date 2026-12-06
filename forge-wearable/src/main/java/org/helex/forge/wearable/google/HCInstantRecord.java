package org.helex.forge.wearable.google;

import java.time.OffsetDateTime;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/google/HCInstantRecord")
public class HCInstantRecord extends HCRecord {
    private OffsetDateTime time;

    private String zoneOffset;
}
