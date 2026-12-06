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
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AdministrableProductDefinition")
public abstract class AdministrableProductDefinition extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private List<Reference> formOf;

    private CodeableConcept administrableDoseForm;

    private CodeableConcept unitOfPresentation;

    private List<Reference> producedFrom;

    private List<CodeableConcept> ingredient;

    private Reference device;

    private String description;

    private List<RouteOfAdministration> routeOfAdministration;

    public abstract List<? extends Property> getProperty();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class RouteOfAdministration extends BackboneElement {
        private CodeableConcept code;

        private Quantity firstDose;

        private Quantity maxSingleDose;

        private Quantity maxDosePerDay;

        private Ratio maxDosePerTreatmentPeriod;

        private Duration maxTreatmentPeriod;

        private List<TargetSpecies> targetSpecies;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class TargetSpecies extends BackboneElement {
            private CodeableConcept code;

            private List<WithdrawalPeriod> withdrawalPeriod;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class WithdrawalPeriod extends BackboneElement {
                private CodeableConcept tissue;

                private Quantity value;

                private String supportingInformation;
            }
        }
    }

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

        private CodeableConcept status;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AdministrableProductDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "formOf",
        "administrableDoseForm",
        "unitOfPresentation",
        "producedFrom",
        "ingredient",
        "device",
        "description",
        "property",
        "routeOfAdministration"
    })
    public static class R5 extends AdministrableProductDefinition {
        private List<Property> property;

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
        public R5 setFormOf(List<Reference> formOf) {
            super.setFormOf(formOf);
            return this;
        }

        @Override
        public R5 setAdministrableDoseForm(CodeableConcept administrableDoseForm) {
            super.setAdministrableDoseForm(administrableDoseForm);
            return this;
        }

        @Override
        public R5 setUnitOfPresentation(CodeableConcept unitOfPresentation) {
            super.setUnitOfPresentation(unitOfPresentation);
            return this;
        }

        @Override
        public R5 setProducedFrom(List<Reference> producedFrom) {
            super.setProducedFrom(producedFrom);
            return this;
        }

        @Override
        public R5 setIngredient(List<CodeableConcept> ingredient) {
            super.setIngredient(ingredient);
            return this;
        }

        @Override
        public R5 setDevice(Reference device) {
            super.setDevice(device);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setRouteOfAdministration(List<RouteOfAdministration> routeOfAdministration) {
            super.setRouteOfAdministration(routeOfAdministration);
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
            "valueReference",
            "status"
        })
        public static class Property extends AdministrableProductDefinition.Property {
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

            @Override
            public Property setStatus(CodeableConcept status) {
                super.setStatus(status);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(
            url = "http://hl7.org/fhir/StructureDefinition/AdministrableProductDefinition",
            fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "formOf",
        "administrableDoseForm",
        "unitOfPresentation",
        "producedFrom",
        "ingredient",
        "device",
        "description",
        "code",
        "property",
        "routeOfAdministration"
    })
    public static class R6 extends AdministrableProductDefinition {
        private List<Coding> code;

        private List<Property> property;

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
        public R6 setFormOf(List<Reference> formOf) {
            super.setFormOf(formOf);
            return this;
        }

        @Override
        public R6 setAdministrableDoseForm(CodeableConcept administrableDoseForm) {
            super.setAdministrableDoseForm(administrableDoseForm);
            return this;
        }

        @Override
        public R6 setUnitOfPresentation(CodeableConcept unitOfPresentation) {
            super.setUnitOfPresentation(unitOfPresentation);
            return this;
        }

        @Override
        public R6 setProducedFrom(List<Reference> producedFrom) {
            super.setProducedFrom(producedFrom);
            return this;
        }

        @Override
        public R6 setIngredient(List<CodeableConcept> ingredient) {
            super.setIngredient(ingredient);
            return this;
        }

        @Override
        public R6 setDevice(Reference device) {
            super.setDevice(device);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setRouteOfAdministration(List<RouteOfAdministration> routeOfAdministration) {
            super.setRouteOfAdministration(routeOfAdministration);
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
            "valueReference",
            "status"
        })
        public static class Property extends AdministrableProductDefinition.Property {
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

            @Override
            public Property setStatus(CodeableConcept status) {
                super.setStatus(status);
                return this;
            }
        }
    }
}
