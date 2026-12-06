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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKCDADocumentSample")
public class HKCDADocumentSample extends HKDocumentSample {
    private String title;

    private String patientName;

    private String authorName;

    private String custodianName;

    private String documentData;
}
