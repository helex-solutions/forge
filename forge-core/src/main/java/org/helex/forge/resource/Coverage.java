package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Coverage")
public abstract class Coverage extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private CodeableConcept type;

    private Reference policyHolder;

    private Reference subscriber;

    private Reference beneficiary;

    private String dependent;

    private CodeableConcept relationship;

    private Period period;

    private Integer order;

    private Boolean subrogation;

    public abstract List<? extends CoverageClass> getClass_();

    public abstract List<? extends CostToBeneficiary> getCostToBeneficiary();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class CoverageClass extends BackboneElement {
        private CodeableConcept type;

        private String name;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class CostToBeneficiary extends BackboneElement {
        private CodeableConcept type;

        private Quantity valueQuantity;

        private Money valueMoney;

        private List<Exception> exception;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Exception extends BackboneElement {
            private CodeableConcept type;

            private Period period;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Coverage", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "type",
        "policyHolder",
        "subscriber",
        "subscriberId",
        "beneficiary",
        "dependent",
        "relationship",
        "period",
        "payor",
        "class",
        "order",
        "network",
        "costToBeneficiary",
        "subrogation",
        "contract"
    })
    public static class R4 extends Coverage {
        private String subscriberId;

        private List<Reference> payor;

        @JsonProperty("class")
        private List<CoverageClass> class_;

        private String network;

        private List<CostToBeneficiary> costToBeneficiary;

        private List<Reference> contract;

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
        public R4 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setPolicyHolder(Reference policyHolder) {
            super.setPolicyHolder(policyHolder);
            return this;
        }

        @Override
        public R4 setSubscriber(Reference subscriber) {
            super.setSubscriber(subscriber);
            return this;
        }

        @Override
        public R4 setBeneficiary(Reference beneficiary) {
            super.setBeneficiary(beneficiary);
            return this;
        }

        @Override
        public R4 setDependent(String dependent) {
            super.setDependent(dependent);
            return this;
        }

        @Override
        public R4 setRelationship(CodeableConcept relationship) {
            super.setRelationship(relationship);
            return this;
        }

        @Override
        public R4 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R4 setOrder(Integer order) {
            super.setOrder(order);
            return this;
        }

        @Override
        public R4 setSubrogation(Boolean subrogation) {
            super.setSubrogation(subrogation);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "value", "name"})
        public static class CoverageClass extends Coverage.CoverageClass {
            private String value;

            @Override
            public CoverageClass setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public CoverageClass setName(String name) {
                super.setName(name);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "valueQuantity", "valueMoney", "exception"})
        public static class CostToBeneficiary extends Coverage.CostToBeneficiary {
            @Override
            public CostToBeneficiary setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public CostToBeneficiary setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public CostToBeneficiary setValueMoney(Money valueMoney) {
                super.setValueMoney(valueMoney);
                return this;
            }

            @Override
            public CostToBeneficiary setException(List<Coverage.CostToBeneficiary.Exception> exception) {
                super.setException(exception);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Coverage", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "kind",
        "paymentBy",
        "type",
        "policyHolder",
        "subscriber",
        "subscriberId",
        "beneficiary",
        "dependent",
        "relationship",
        "period",
        "insurer",
        "class",
        "order",
        "network",
        "costToBeneficiary",
        "subrogation",
        "contract",
        "insurancePlan"
    })
    public static class R5 extends Coverage {
        private String kind;

        private List<PaymentBy> paymentBy;

        private List<Identifier> subscriberId;

        private Reference insurer;

        @JsonProperty("class")
        private List<CoverageClass> class_;

        private String network;

        private List<CostToBeneficiary> costToBeneficiary;

        private List<Reference> contract;

        private Reference insurancePlan;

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
        public R5 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setPolicyHolder(Reference policyHolder) {
            super.setPolicyHolder(policyHolder);
            return this;
        }

        @Override
        public R5 setSubscriber(Reference subscriber) {
            super.setSubscriber(subscriber);
            return this;
        }

        @Override
        public R5 setBeneficiary(Reference beneficiary) {
            super.setBeneficiary(beneficiary);
            return this;
        }

        @Override
        public R5 setDependent(String dependent) {
            super.setDependent(dependent);
            return this;
        }

        @Override
        public R5 setRelationship(CodeableConcept relationship) {
            super.setRelationship(relationship);
            return this;
        }

        @Override
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R5 setOrder(Integer order) {
            super.setOrder(order);
            return this;
        }

        @Override
        public R5 setSubrogation(Boolean subrogation) {
            super.setSubrogation(subrogation);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class PaymentBy extends BackboneElement {
            private Reference party;

            private String responsibility;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "value", "name"})
        public static class CoverageClass extends Coverage.CoverageClass {
            private Identifier value;

            @Override
            public CoverageClass setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public CoverageClass setName(String name) {
                super.setName(name);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "category", "network", "unit", "term", "valueQuantity", "valueMoney", "exception"})
        public static class CostToBeneficiary extends Coverage.CostToBeneficiary {
            private CodeableConcept category;

            private CodeableConcept network;

            private CodeableConcept unit;

            private CodeableConcept term;

            @Override
            public CostToBeneficiary setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public CostToBeneficiary setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public CostToBeneficiary setValueMoney(Money valueMoney) {
                super.setValueMoney(valueMoney);
                return this;
            }

            @Override
            public CostToBeneficiary setException(List<Coverage.CostToBeneficiary.Exception> exception) {
                super.setException(exception);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Coverage", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "statusReason",
        "kind",
        "paymentBy",
        "type",
        "policyHolder",
        "subscriber",
        "subscriberId",
        "beneficiary",
        "dependent",
        "relationship",
        "period",
        "insurer",
        "class",
        "order",
        "network",
        "costToBeneficiary",
        "subrogation"
    })
    public static class R6 extends Coverage {
        private CodeableConcept statusReason;

        private String kind;

        private List<PaymentBy> paymentBy;

        private List<Identifier> subscriberId;

        private Reference insurer;

        @JsonProperty("class")
        private List<CoverageClass> class_;

        private Reference network;

        private List<CostToBeneficiary> costToBeneficiary;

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
        public R6 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setPolicyHolder(Reference policyHolder) {
            super.setPolicyHolder(policyHolder);
            return this;
        }

        @Override
        public R6 setSubscriber(Reference subscriber) {
            super.setSubscriber(subscriber);
            return this;
        }

        @Override
        public R6 setBeneficiary(Reference beneficiary) {
            super.setBeneficiary(beneficiary);
            return this;
        }

        @Override
        public R6 setDependent(String dependent) {
            super.setDependent(dependent);
            return this;
        }

        @Override
        public R6 setRelationship(CodeableConcept relationship) {
            super.setRelationship(relationship);
            return this;
        }

        @Override
        public R6 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R6 setOrder(Integer order) {
            super.setOrder(order);
            return this;
        }

        @Override
        public R6 setSubrogation(Boolean subrogation) {
            super.setSubrogation(subrogation);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class PaymentBy extends BackboneElement {
            private Reference party;

            private String responsibility;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "value", "code", "name"})
        public static class CoverageClass extends Coverage.CoverageClass {
            private Identifier value;

            private Coding code;

            @Override
            public CoverageClass setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public CoverageClass setName(String name) {
                super.setName(name);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "category", "network", "unit", "term", "valueQuantity", "valueMoney", "exception"})
        public static class CostToBeneficiary extends Coverage.CostToBeneficiary {
            private CodeableConcept category;

            private CodeableConcept network;

            private CodeableConcept unit;

            private CodeableConcept term;

            @Override
            public CostToBeneficiary setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public CostToBeneficiary setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public CostToBeneficiary setValueMoney(Money valueMoney) {
                super.setValueMoney(valueMoney);
                return this;
            }

            @Override
            public CostToBeneficiary setException(List<Coverage.CostToBeneficiary.Exception> exception) {
                super.setException(exception);
                return this;
            }
        }
    }
}
