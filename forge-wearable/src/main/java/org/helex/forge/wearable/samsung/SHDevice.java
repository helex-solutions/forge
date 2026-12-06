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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/samsung/SHDevice")
public class SHDevice extends Element {
    private String manufacturer;

    private String model;

    private String hardwareVersion;

    private String firmwareVersion;

    private String softwareVersion;

    private String deviceType;
}
