package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NutritionProduct")
public abstract class NutritionProduct extends DomainResource {
    private CodeableConcept code;

    private String status;

    private List<CodeableConcept> category;

    private List<Reference> manufacturer;

    private List<Characteristic> characteristic;

    private List<Instance> instance;

    private List<Annotation> note;

    public abstract List<? extends Nutrient> getNutrient();

    public abstract List<? extends Ingredient> getIngredient();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Characteristic extends BackboneElement {
        private CodeableConcept type;

        private CodeableConcept valueCodeableConcept;

        private String valueString;

        private Quantity valueQuantity;

        private String valueBase64Binary;

        private Attachment valueAttachment;

        private Boolean valueBoolean;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Instance extends BackboneElement {
        private Quantity quantity;

        private List<Identifier> identifier;

        private String name;

        private String lotNumber;

        private OffsetDateTime expiry;

        private OffsetDateTime useBy;

        private Identifier biologicalSourceEvent;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Nutrient extends BackboneElement {
        private CodeableReference item;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Ingredient extends BackboneElement {
        private CodeableReference item;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NutritionProduct", fhirVersion = "5.0.0")
    @ElementOrder({
        "code",
        "status",
        "category",
        "manufacturer",
        "nutrient",
        "ingredient",
        "knownAllergen",
        "characteristic",
        "instance",
        "note"
    })
    public static class R5 extends NutritionProduct {
        private List<Nutrient> nutrient;

        private List<Ingredient> ingredient;

        private List<CodeableReference> knownAllergen;

        @Override
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setManufacturer(List<Reference> manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R5 setCharacteristic(List<Characteristic> characteristic) {
            super.setCharacteristic(characteristic);
            return this;
        }

        @Override
        public R5 setInstance(List<Instance> instance) {
            super.setInstance(instance);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"item", "amount"})
        public static class Nutrient extends NutritionProduct.Nutrient {
            private List<Ratio> amount;

            @Override
            public Nutrient setItem(CodeableReference item) {
                super.setItem(item);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"item", "amount"})
        public static class Ingredient extends NutritionProduct.Ingredient {
            private List<Ratio> amount;

            @Override
            public Ingredient setItem(CodeableReference item) {
                super.setItem(item);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NutritionProduct", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "status",
        "code",
        "category",
        "manufacturer",
        "nutrient",
        "ingredientSummary",
        "ingredient",
        "energy",
        "characteristic",
        "instance",
        "note"
    })
    public static class R6 extends NutritionProduct {
        private List<Nutrient> nutrient;

        private String ingredientSummary;

        private List<Ingredient> ingredient;

        private Quantity energy;

        @Override
        public R6 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setManufacturer(List<Reference> manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R6 setCharacteristic(List<Characteristic> characteristic) {
            super.setCharacteristic(characteristic);
            return this;
        }

        @Override
        public R6 setInstance(List<Instance> instance) {
            super.setInstance(instance);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"item", "amountRatio", "amountQuantity"})
        public static class Nutrient extends NutritionProduct.Nutrient {
            private Ratio amountRatio;

            private Quantity amountQuantity;

            @Override
            public Nutrient setItem(CodeableReference item) {
                super.setItem(item);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"item", "amountRatio", "amountQuantity", "allergen"})
        public static class Ingredient extends NutritionProduct.Ingredient {
            private Ratio amountRatio;

            private Quantity amountQuantity;

            private Boolean allergen;

            @Override
            public Ingredient setItem(CodeableReference item) {
                super.setItem(item);
                return this;
            }
        }
    }
}
