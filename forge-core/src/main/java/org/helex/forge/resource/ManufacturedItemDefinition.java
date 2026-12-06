package org.helex.forge.resource;

import java.time.LocalDate;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.MarketingStatus;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ManufacturedItemDefinition")
public abstract class ManufacturedItemDefinition extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private String name;

    private CodeableConcept manufacturedDoseForm;

    private CodeableConcept unitOfPresentation;

    private List<Reference> manufacturer;

    private List<MarketingStatus> marketingStatus;

    private List<CodeableConcept> ingredient;

    public abstract List<? extends Property> getProperty();

    public abstract List<? extends Component> getComponent();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Property extends BackboneElement {
        private CodeableConcept type;

        private CodeableConcept valueCodeableConcept;

        private Quantity valueQuantity;

        private LocalDate valueDate;

        private Boolean valueBoolean;

        private String valueMarkdown;

        private Attachment valueAttachment;

        private Reference valueReference;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Component extends BackboneElement {
        private CodeableConcept type;

        private List<CodeableConcept> function;

        private List<Quantity> amount;

        private List<Constituent> constituent;

        public abstract List<? extends Property> getProperty();

        public abstract List<? extends Component> getComponent();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Constituent extends BackboneElement {
            private List<Quantity> amount;

            private List<CodeableConcept> location;

            private List<CodeableConcept> function;

            private List<CodeableReference> hasIngredient;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ManufacturedItemDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "name",
        "manufacturedDoseForm",
        "unitOfPresentation",
        "manufacturer",
        "marketingStatus",
        "ingredient",
        "property",
        "component"
    })
    public static class R5 extends ManufacturedItemDefinition {
        private List<Property> property;

        private List<Component> component;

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
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setManufacturedDoseForm(CodeableConcept manufacturedDoseForm) {
            super.setManufacturedDoseForm(manufacturedDoseForm);
            return this;
        }

        @Override
        public R5 setUnitOfPresentation(CodeableConcept unitOfPresentation) {
            super.setUnitOfPresentation(unitOfPresentation);
            return this;
        }

        @Override
        public R5 setManufacturer(List<Reference> manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R5 setMarketingStatus(List<MarketingStatus> marketingStatus) {
            super.setMarketingStatus(marketingStatus);
            return this;
        }

        @Override
        public R5 setIngredient(List<CodeableConcept> ingredient) {
            super.setIngredient(ingredient);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueCodeableConcept",
            "valueQuantity",
            "valueDate",
            "valueBoolean",
            "valueMarkdown",
            "valueAttachment",
            "valueReference"
        })
        public static class Property extends ManufacturedItemDefinition.Property {
            @Override
            public Property setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Property setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Property setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Property setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Property setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Property setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Property setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public Property setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "function", "amount", "constituent", "property", "component"})
        public static class Component extends ManufacturedItemDefinition.Component {
            private List<Property> property;

            private List<Component> component;

            @Override
            public Component setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Component setFunction(List<CodeableConcept> function) {
                super.setFunction(function);
                return this;
            }

            @Override
            public Component setAmount(List<Quantity> amount) {
                super.setAmount(amount);
                return this;
            }

            @Override
            public Component setConstituent(List<ManufacturedItemDefinition.Component.Constituent> constituent) {
                super.setConstituent(constituent);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(
            url = "http://hl7.org/fhir/StructureDefinition/ManufacturedItemDefinition",
            fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "name",
        "manufacturedDoseForm",
        "unitOfPresentation",
        "manufacturer",
        "marketingStatus",
        "ingredient",
        "property",
        "component"
    })
    public static class R6 extends ManufacturedItemDefinition {
        private List<Property> property;

        private List<Component> component;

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
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setManufacturedDoseForm(CodeableConcept manufacturedDoseForm) {
            super.setManufacturedDoseForm(manufacturedDoseForm);
            return this;
        }

        @Override
        public R6 setUnitOfPresentation(CodeableConcept unitOfPresentation) {
            super.setUnitOfPresentation(unitOfPresentation);
            return this;
        }

        @Override
        public R6 setManufacturer(List<Reference> manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R6 setMarketingStatus(List<MarketingStatus> marketingStatus) {
            super.setMarketingStatus(marketingStatus);
            return this;
        }

        @Override
        public R6 setIngredient(List<CodeableConcept> ingredient) {
            super.setIngredient(ingredient);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueCodeableConcept",
            "valueQuantity",
            "valueRange",
            "valueDate",
            "valueBoolean",
            "valueMarkdown",
            "valueAttachment",
            "valueReference"
        })
        public static class Property extends ManufacturedItemDefinition.Property {
            private Range valueRange;

            @Override
            public Property setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Property setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Property setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Property setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Property setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Property setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Property setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public Property setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "function", "amount", "constituent", "property", "component"})
        public static class Component extends ManufacturedItemDefinition.Component {
            private List<Property> property;

            private List<Component> component;

            @Override
            public Component setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Component setFunction(List<CodeableConcept> function) {
                super.setFunction(function);
                return this;
            }

            @Override
            public Component setAmount(List<Quantity> amount) {
                super.setAmount(amount);
                return this;
            }

            @Override
            public Component setConstituent(List<ManufacturedItemDefinition.Component.Constituent> constituent) {
                super.setConstituent(constituent);
                return this;
            }
        }
    }
}
