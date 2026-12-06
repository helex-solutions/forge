package org.helex.forge.wearable.apple;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKAudiogramSample")
public class HKAudiogramSample extends HKSample {
    private List<HKAudiogramSensitivityPoint> sensitivityPoints;
}
