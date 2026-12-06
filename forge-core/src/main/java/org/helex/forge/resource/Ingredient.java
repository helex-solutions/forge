package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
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
import org.helex.forge.datatype.RatioRange;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Ingredient")
public abstract class Ingredient extends DomainResource {
    private String status;

    @JsonProperty("for")
    private List<Reference> for_;

    private CodeableConcept role;

    private List<CodeableConcept> function;

    private CodeableConcept group;

    private Boolean allergenicIndicator;

    private String comment;

    private List<Manufacturer> manufacturer;

    private Substance substance;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Manufacturer extends BackboneElement {
        private String role;

        private Reference manufacturer;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Substance extends BackboneElement {
        private CodeableReference code;

        private List<Strength> strength;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Strength extends BackboneElement {
            private Ratio presentationRatio;

            private RatioRange presentationRatioRange;

            private CodeableConcept presentationCodeableConcept;

            private Quantity presentationQuantity;

            private String textPresentation;

            private Ratio concentrationRatio;

            private RatioRange concentrationRatioRange;

            private CodeableConcept concentrationCodeableConcept;

            private Quantity concentrationQuantity;

            private String textConcentration;

            private CodeableConcept basis;

            private String measurementPoint;

            private List<CodeableConcept> country;

            private List<ReferenceStrength> referenceStrength;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ReferenceStrength extends BackboneElement {
                private CodeableReference substance;

                private Ratio strengthRatio;

                private RatioRange strengthRatioRange;

                private Quantity strengthQuantity;

                private String measurementPoint;

                private List<CodeableConcept> country;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Ingredient", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "for",
        "role",
        "function",
        "group",
        "allergenicIndicator",
        "comment",
        "manufacturer",
        "substance"
    })
    public static class R5 extends Ingredient {
        private Identifier identifier;

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setFor_(List<Reference> for_) {
            super.setFor_(for_);
            return this;
        }

        @Override
        public R5 setRole(CodeableConcept role) {
            super.setRole(role);
            return this;
        }

        @Override
        public R5 setFunction(List<CodeableConcept> function) {
            super.setFunction(function);
            return this;
        }

        @Override
        public R5 setGroup(CodeableConcept group) {
            super.setGroup(group);
            return this;
        }

        @Override
        public R5 setAllergenicIndicator(Boolean allergenicIndicator) {
            super.setAllergenicIndicator(allergenicIndicator);
            return this;
        }

        @Override
        public R5 setComment(String comment) {
            super.setComment(comment);
            return this;
        }

        @Override
        public R5 setManufacturer(List<Manufacturer> manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R5 setSubstance(Substance substance) {
            super.setSubstance(substance);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Ingredient", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "for",
        "role",
        "function",
        "group",
        "allergenicIndicator",
        "comment",
        "manufacturer",
        "substance"
    })
    public static class R6 extends Ingredient {
        private List<Identifier> identifier;

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setFor_(List<Reference> for_) {
            super.setFor_(for_);
            return this;
        }

        @Override
        public R6 setRole(CodeableConcept role) {
            super.setRole(role);
            return this;
        }

        @Override
        public R6 setFunction(List<CodeableConcept> function) {
            super.setFunction(function);
            return this;
        }

        @Override
        public R6 setGroup(CodeableConcept group) {
            super.setGroup(group);
            return this;
        }

        @Override
        public R6 setAllergenicIndicator(Boolean allergenicIndicator) {
            super.setAllergenicIndicator(allergenicIndicator);
            return this;
        }

        @Override
        public R6 setComment(String comment) {
            super.setComment(comment);
            return this;
        }

        @Override
        public R6 setManufacturer(List<Manufacturer> manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R6 setSubstance(Substance substance) {
            super.setSubstance(substance);
            return this;
        }
    }
}
