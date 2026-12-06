package org.helex.forge.wearable.samsung;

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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/samsung/SHDataType")
public class SHDataType extends Element {
    private String name;

    private String category;

    private List<String> fields;

    private List<String> aggregateOperations;
}
