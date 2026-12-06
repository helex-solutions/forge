package org.helex.forge.wearable.samsung;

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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/samsung/SHHealthDataPoint")
public class SHHealthDataPoint extends Element {
    private String uid;

    private SHDataType dataType;

    private OffsetDateTime startTime;

    private OffsetDateTime endTime;

    private String zoneOffset;

    private OffsetDateTime updateTime;

    private String clientDataId;

    private Integer clientVersion;

    private SHDataSource dataSource;

    private SHDevice device;
}
