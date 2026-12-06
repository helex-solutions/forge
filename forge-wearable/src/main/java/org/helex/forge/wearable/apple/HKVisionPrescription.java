package org.helex.forge.wearable.apple;

import java.time.OffsetDateTime;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKVisionPrescription")
public class HKVisionPrescription extends HKSample {
    private String prescriptionType;

    private OffsetDateTime dateIssued;

    private OffsetDateTime expirationDate;

    private String prescribedBy;

    private HKLensSpecification rightEye;

    private HKLensSpecification leftEye;
}
