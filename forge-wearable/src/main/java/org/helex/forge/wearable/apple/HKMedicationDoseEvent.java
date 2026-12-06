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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKMedicationDoseEvent")
public class HKMedicationDoseEvent extends HKSample {
    private String medicationConceptIdentifier;

    private String status;

    private OffsetDateTime scheduledDate;

    private OffsetDateTime loggedDate;

    private HKDosage dosage;
}
