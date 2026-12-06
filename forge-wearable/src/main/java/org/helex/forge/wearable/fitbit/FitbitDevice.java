package org.helex.forge.wearable.fitbit;

import java.time.OffsetDateTime;
import java.util.List;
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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/fitbit/FitbitDevice")
public class FitbitDevice extends Element {
    private String type;

    private String deviceVersion;

    private String mac;

    private String battery;

    private Integer batteryLevel;

    private OffsetDateTime lastSyncTime;

    private List<String> features;
}
