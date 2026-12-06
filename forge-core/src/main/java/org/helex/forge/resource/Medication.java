package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Medication")
public abstract class Medication extends DomainResource {
    private List<Identifier> identifier;

    private CodeableConcept code;

    private String status;

    public abstract List<? extends Ingredient> getIngredient();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Ingredient extends BackboneElement {
        private Boolean isActive;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Medication", fhirVersion = "4.0.1")
    @ElementOrder({"identifier", "code", "status", "manufacturer", "form", "amount", "ingredient", "batch"})
    public static class R4 extends Medication {
        private Reference manufacturer;

        private CodeableConcept form;

        private Ratio amount;

        private List<Ingredient> ingredient;

        private Batch batch;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"itemCodeableConcept", "itemReference", "isActive", "strength"})
        public static class Ingredient extends Medication.Ingredient {
            private CodeableConcept itemCodeableConcept;

            private Reference itemReference;

            private Ratio strength;

            @Override
            public Ingredient setIsActive(Boolean isActive) {
                super.setIsActive(isActive);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Batch extends BackboneElement {
            private String lotNumber;

            private OffsetDateTime expirationDate;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Medication", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "code",
        "status",
        "marketingAuthorizationHolder",
        "doseForm",
        "totalVolume",
        "ingredient",
        "batch",
        "definition"
    })
    public static class R5 extends Medication {
        private Reference marketingAuthorizationHolder;

        private CodeableConcept doseForm;

        private Quantity totalVolume;

        private List<Ingredient> ingredient;

        private Batch batch;

        private Reference definition;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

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

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"item", "isActive", "strengthRatio", "strengthCodeableConcept", "strengthQuantity"})
        public static class Ingredient extends Medication.Ingredient {
            private CodeableReference item;

            private Ratio strengthRatio;

            private CodeableConcept strengthCodeableConcept;

            private Quantity strengthQuantity;

            @Override
            public Ingredient setIsActive(Boolean isActive) {
                super.setIsActive(isActive);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Batch extends BackboneElement {
            private String lotNumber;

            private OffsetDateTime expirationDate;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Medication", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "code",
        "status",
        "marketingAuthorizationHolder",
        "doseForm",
        "packageSize",
        "ingredient",
        "instance",
        "definition"
    })
    public static class R6 extends Medication {
        private Reference marketingAuthorizationHolder;

        private CodeableConcept doseForm;

        private PackageSize packageSize;

        private List<Ingredient> ingredient;

        private Instance instance;

        private Reference definition;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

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

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class PackageSize extends BackboneElement {
            private Quantity numberOfItems;

            private Ratio amountPerItem;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"item", "isActive", "role", "strengthRatio", "strengthCodeableConcept", "strengthQuantity"})
        public static class Ingredient extends Medication.Ingredient {
            private CodeableReference item;

            private CodeableConcept role;

            private Ratio strengthRatio;

            private CodeableConcept strengthCodeableConcept;

            private Quantity strengthQuantity;

            @Override
            public Ingredient setIsActive(Boolean isActive) {
                super.setIsActive(isActive);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Instance extends BackboneElement {
            private List<Identifier> identifier;

            private String lotNumber;

            private OffsetDateTime expirationDate;
        }
    }
}
