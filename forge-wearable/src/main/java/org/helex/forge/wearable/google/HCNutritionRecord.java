package org.helex.forge.wearable.google;

import java.math.BigDecimal;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-wearable-gen")
@TypeForged(url = "https://helex.org/fhir/StructureDefinition/google/HCNutritionRecord")
public class HCNutritionRecord extends HCIntervalRecord {
    private String name;

    private String mealType;

    private BigDecimal energy;

    private BigDecimal protein;

    private BigDecimal carbohydrate;

    private BigDecimal sugar;

    private BigDecimal dietaryFiber;

    private BigDecimal totalFat;

    private BigDecimal saturatedFat;

    private BigDecimal sodium;

    private BigDecimal cholesterol;
}
