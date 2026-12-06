package org.helex.forge.wearable.apple;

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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKSourceRevision")
public class HKSourceRevision extends Element {
    private HKSource source;

    private String version;

    private String productType;

    private HKOperatingSystemVersion operatingSystemVersion;
}
