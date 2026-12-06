package org.helex.forge.wearable.apple;

import java.util.List;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKMetadata")
public class HKMetadata extends Element {
    private String deviceSerialNumber;

    private Integer heartRateMotionContext;

    private Boolean wasUserEntered;

    private List<Entry> entry;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Entry extends BackboneElement {
        private String key;

        private String value;
    }
}
