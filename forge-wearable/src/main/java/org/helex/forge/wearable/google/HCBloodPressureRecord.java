package org.helex.forge.wearable.google;

import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/google/HCBloodPressureRecord")
public class HCBloodPressureRecord extends HCInstantRecord {
    private HCQuantity systolic;

    private HCQuantity diastolic;

    private String bodyPosition;

    private String measurementLocation;
}
