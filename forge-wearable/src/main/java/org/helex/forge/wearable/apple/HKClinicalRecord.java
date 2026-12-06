package org.helex.forge.wearable.apple;

import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKClinicalRecord")
public class HKClinicalRecord extends HKSample {
    private String clinicalType;

    private String displayName;

    private String fhirResourceType;

    private String fhirResourceIdentifier;

    private String fhirVersion;

    private String sourceURL;

    private String data;
}
