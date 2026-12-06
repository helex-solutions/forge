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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Substance")
public abstract class Substance extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private List<CodeableConcept> category;

    private String description;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Substance", fhirVersion = "4.0.1")
    @ElementOrder({"identifier", "status", "category", "code", "description", "instance", "ingredient"})
    public static class R4 extends Substance {
        private CodeableConcept code;

        private List<Instance> instance;

        private List<Ingredient> ingredient;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Instance extends BackboneElement {
            private Identifier identifier;

            private OffsetDateTime expiry;

            private Quantity quantity;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Ingredient extends BackboneElement {
            private Ratio quantity;

            private CodeableConcept substanceCodeableConcept;

            private Reference substanceReference;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Substance", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instance",
        "status",
        "category",
        "code",
        "description",
        "expiry",
        "quantity",
        "ingredient"
    })
    public static class R5 extends Substance {
        private Boolean instance;

        private CodeableReference code;

        private OffsetDateTime expiry;

        private Quantity quantity;

        private List<Ingredient> ingredient;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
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
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Ingredient extends BackboneElement {
            private Ratio quantity;

            private CodeableConcept substanceCodeableConcept;

            private Reference substanceReference;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Substance", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({"identifier", "status", "category", "code", "description", "expiry", "quantity"})
    public static class R6 extends Substance {
        private CodeableReference code;

        private OffsetDateTime expiry;

        private Quantity quantity;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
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
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }
    }
}
