package org.helex.forge.wearable.apple;

import java.time.LocalDate;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKCharacteristic")
public class HKCharacteristic extends Element {
    private LocalDate dateOfBirth;

    private String biologicalSex;

    private String bloodType;

    private String fitzpatrickSkinType;

    private String wheelchairUse;

    private String activityMoveMode;
}
