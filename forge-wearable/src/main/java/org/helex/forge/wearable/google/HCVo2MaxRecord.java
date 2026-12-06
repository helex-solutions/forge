package org.helex.forge.wearable.google;

import java.math.BigDecimal;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/google/HCVo2MaxRecord")
public class HCVo2MaxRecord extends HCInstantRecord {
    private BigDecimal vo2MillilitersPerMinuteKilogram;

    private String measurementMethod;
}
