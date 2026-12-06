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
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/apple/HKLensSpecification")
public class HKLensSpecification extends Element {
    private HKQuantity sphere;

    private HKQuantity cylinder;

    private HKQuantity axis;

    private HKQuantity add;

    private HKQuantity prism;

    private String prismBase;

    private HKQuantity vertexDistance;

    private HKQuantity farPD;

    private HKQuantity nearPD;

    private HKQuantity baseCurve;

    private HKQuantity diameter;
}
