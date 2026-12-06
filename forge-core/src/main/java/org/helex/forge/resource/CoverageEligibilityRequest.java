package org.helex.forge.resource;

import java.time.LocalDate;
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
import org.helex.forge.datatype.Money;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CoverageEligibilityRequest")
public abstract class CoverageEligibilityRequest extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private CodeableConcept priority;

    private List<String> purpose;

    private Reference patient;

    private LocalDate servicedDate;

    private Period servicedPeriod;

    private OffsetDateTime created;

    private Reference enterer;

    private Reference provider;

    private Reference insurer;

    private Reference facility;

    private List<SupportingInfo> supportingInfo;

    private List<Insurance> insurance;

    public abstract List<? extends Item> getItem();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class SupportingInfo extends BackboneElement {
        private Integer sequence;

        private Reference information;

        private Boolean appliesToAll;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Insurance extends BackboneElement {
        private Boolean focal;

        private Reference coverage;

        private String businessArrangement;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Item extends BackboneElement {
        private List<Integer> supportingInfoSequence;

        private CodeableConcept category;

        private CodeableConcept productOrService;

        private List<CodeableConcept> modifier;

        private Reference provider;

        private Quantity quantity;

        private Money unitPrice;

        private Reference facility;

        private List<Reference> detail;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CoverageEligibilityRequest", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "priority",
        "purpose",
        "patient",
        "servicedDate",
        "servicedPeriod",
        "created",
        "enterer",
        "provider",
        "insurer",
        "facility",
        "supportingInfo",
        "insurance",
        "item"
    })
    public static class R4 extends CoverageEligibilityRequest {
        private List<Item> item;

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
        public R4 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R4 setPurpose(List<String> purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R4 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R4 setServicedDate(LocalDate servicedDate) {
            super.setServicedDate(servicedDate);
            return this;
        }

        @Override
        public R4 setServicedPeriod(Period servicedPeriod) {
            super.setServicedPeriod(servicedPeriod);
            return this;
        }

        @Override
        public R4 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R4 setEnterer(Reference enterer) {
            super.setEnterer(enterer);
            return this;
        }

        @Override
        public R4 setProvider(Reference provider) {
            super.setProvider(provider);
            return this;
        }

        @Override
        public R4 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R4 setFacility(Reference facility) {
            super.setFacility(facility);
            return this;
        }

        @Override
        public R4 setSupportingInfo(List<SupportingInfo> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
            return this;
        }

        @Override
        public R4 setInsurance(List<Insurance> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "supportingInfoSequence",
            "category",
            "productOrService",
            "modifier",
            "provider",
            "quantity",
            "unitPrice",
            "facility",
            "diagnosis",
            "detail"
        })
        public static class Item extends CoverageEligibilityRequest.Item {
            private List<Diagnosis> diagnosis;

            @Override
            public Item setSupportingInfoSequence(List<Integer> supportingInfoSequence) {
                super.setSupportingInfoSequence(supportingInfoSequence);
                return this;
            }

            @Override
            public Item setCategory(CodeableConcept category) {
                super.setCategory(category);
                return this;
            }

            @Override
            public Item setProductOrService(CodeableConcept productOrService) {
                super.setProductOrService(productOrService);
                return this;
            }

            @Override
            public Item setModifier(List<CodeableConcept> modifier) {
                super.setModifier(modifier);
                return this;
            }

            @Override
            public Item setProvider(Reference provider) {
                super.setProvider(provider);
                return this;
            }

            @Override
            public Item setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Item setUnitPrice(Money unitPrice) {
                super.setUnitPrice(unitPrice);
                return this;
            }

            @Override
            public Item setFacility(Reference facility) {
                super.setFacility(facility);
                return this;
            }

            @Override
            public Item setDetail(List<Reference> detail) {
                super.setDetail(detail);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Diagnosis extends BackboneElement {
                private CodeableConcept diagnosisCodeableConcept;

                private Reference diagnosisReference;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CoverageEligibilityRequest", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "priority",
        "purpose",
        "patient",
        "event",
        "servicedDate",
        "servicedPeriod",
        "created",
        "enterer",
        "provider",
        "insurer",
        "facility",
        "supportingInfo",
        "insurance",
        "item"
    })
    public static class R5 extends CoverageEligibilityRequest {
        private List<Event> event;

        private List<Item> item;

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
        public R5 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R5 setPurpose(List<String> purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R5 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R5 setServicedDate(LocalDate servicedDate) {
            super.setServicedDate(servicedDate);
            return this;
        }

        @Override
        public R5 setServicedPeriod(Period servicedPeriod) {
            super.setServicedPeriod(servicedPeriod);
            return this;
        }

        @Override
        public R5 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R5 setEnterer(Reference enterer) {
            super.setEnterer(enterer);
            return this;
        }

        @Override
        public R5 setProvider(Reference provider) {
            super.setProvider(provider);
            return this;
        }

        @Override
        public R5 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R5 setFacility(Reference facility) {
            super.setFacility(facility);
            return this;
        }

        @Override
        public R5 setSupportingInfo(List<SupportingInfo> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
            return this;
        }

        @Override
        public R5 setInsurance(List<Insurance> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Event extends BackboneElement {
            private CodeableConcept type;

            private OffsetDateTime whenDateTime;

            private Period whenPeriod;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "supportingInfoSequence",
            "category",
            "productOrService",
            "modifier",
            "provider",
            "quantity",
            "unitPrice",
            "facility",
            "diagnosis",
            "detail"
        })
        public static class Item extends CoverageEligibilityRequest.Item {
            private List<Diagnosis> diagnosis;

            @Override
            public Item setSupportingInfoSequence(List<Integer> supportingInfoSequence) {
                super.setSupportingInfoSequence(supportingInfoSequence);
                return this;
            }

            @Override
            public Item setCategory(CodeableConcept category) {
                super.setCategory(category);
                return this;
            }

            @Override
            public Item setProductOrService(CodeableConcept productOrService) {
                super.setProductOrService(productOrService);
                return this;
            }

            @Override
            public Item setModifier(List<CodeableConcept> modifier) {
                super.setModifier(modifier);
                return this;
            }

            @Override
            public Item setProvider(Reference provider) {
                super.setProvider(provider);
                return this;
            }

            @Override
            public Item setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Item setUnitPrice(Money unitPrice) {
                super.setUnitPrice(unitPrice);
                return this;
            }

            @Override
            public Item setFacility(Reference facility) {
                super.setFacility(facility);
                return this;
            }

            @Override
            public Item setDetail(List<Reference> detail) {
                super.setDetail(detail);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Diagnosis extends BackboneElement {
                private CodeableConcept diagnosisCodeableConcept;

                private Reference diagnosisReference;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(
            url = "http://hl7.org/fhir/StructureDefinition/CoverageEligibilityRequest",
            fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "statusReason",
        "priority",
        "purpose",
        "patient",
        "event",
        "servicedDate",
        "servicedPeriod",
        "created",
        "enterer",
        "provider",
        "insurer",
        "facility",
        "supportingInfo",
        "insurance",
        "item"
    })
    public static class R6 extends CoverageEligibilityRequest {
        private String statusReason;

        private List<Event> event;

        private List<Item> item;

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
        public R6 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R6 setPurpose(List<String> purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R6 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R6 setServicedDate(LocalDate servicedDate) {
            super.setServicedDate(servicedDate);
            return this;
        }

        @Override
        public R6 setServicedPeriod(Period servicedPeriod) {
            super.setServicedPeriod(servicedPeriod);
            return this;
        }

        @Override
        public R6 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R6 setEnterer(Reference enterer) {
            super.setEnterer(enterer);
            return this;
        }

        @Override
        public R6 setProvider(Reference provider) {
            super.setProvider(provider);
            return this;
        }

        @Override
        public R6 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R6 setFacility(Reference facility) {
            super.setFacility(facility);
            return this;
        }

        @Override
        public R6 setSupportingInfo(List<SupportingInfo> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
            return this;
        }

        @Override
        public R6 setInsurance(List<Insurance> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Event extends BackboneElement {
            private CodeableConcept type;

            private OffsetDateTime whenDateTime;

            private Period whenPeriod;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "supportingInfoSequence",
            "category",
            "productOrService",
            "modifier",
            "provider",
            "quantity",
            "unitPrice",
            "facility",
            "diagnosis",
            "detail"
        })
        public static class Item extends CoverageEligibilityRequest.Item {
            private List<Diagnosis> diagnosis;

            @Override
            public Item setSupportingInfoSequence(List<Integer> supportingInfoSequence) {
                super.setSupportingInfoSequence(supportingInfoSequence);
                return this;
            }

            @Override
            public Item setCategory(CodeableConcept category) {
                super.setCategory(category);
                return this;
            }

            @Override
            public Item setProductOrService(CodeableConcept productOrService) {
                super.setProductOrService(productOrService);
                return this;
            }

            @Override
            public Item setModifier(List<CodeableConcept> modifier) {
                super.setModifier(modifier);
                return this;
            }

            @Override
            public Item setProvider(Reference provider) {
                super.setProvider(provider);
                return this;
            }

            @Override
            public Item setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Item setUnitPrice(Money unitPrice) {
                super.setUnitPrice(unitPrice);
                return this;
            }

            @Override
            public Item setFacility(Reference facility) {
                super.setFacility(facility);
                return this;
            }

            @Override
            public Item setDetail(List<Reference> detail) {
                super.setDetail(detail);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Diagnosis extends BackboneElement {
                private CodeableReference diagnosis;
            }
        }
    }
}
