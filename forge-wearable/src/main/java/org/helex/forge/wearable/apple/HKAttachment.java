package org.helex.forge.wearable.apple;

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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKAttachment")
public class HKAttachment extends Element {
    private String identifier;

    private String name;

    private String contentType;

    private Integer size;

    private OffsetDateTime creationDate;

    private HKMetadata metadata;
}
