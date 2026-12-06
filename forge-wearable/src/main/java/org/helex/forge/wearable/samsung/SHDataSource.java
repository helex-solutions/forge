package org.helex.forge.wearable.samsung;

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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/samsung/SHDataSource")
public class SHDataSource extends Element {
    private String appPackageName;

    private String appVersion;

    private String deviceId;

    private String platformType;

    private String dataOrigin;
}
