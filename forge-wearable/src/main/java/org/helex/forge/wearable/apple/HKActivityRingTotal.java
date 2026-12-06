package org.helex.forge.wearable.apple;

import java.math.BigDecimal;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKActivityRingTotal")
public class HKActivityRingTotal extends Element {
    private BigDecimal current;

    private BigDecimal goal;

    private String unit;
}
