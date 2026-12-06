package org.helex.forge.wearable.google;

import java.time.OffsetDateTime;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/google/HCMetadata")
public class HCMetadata extends Element {
    private String dataOriginPackageName;

    private String clientRecordId;

    private Integer clientRecordVersion;

    private OffsetDateTime lastModifiedTime;

    private String recordingMethod;

    private HCDevice device;
}
