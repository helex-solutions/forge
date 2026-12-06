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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Account")
public abstract class Account extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private CodeableConcept type;

    private String name;

    private List<Reference> subject;

    private Period servicePeriod;

    private List<Coverage> coverage;

    private Reference owner;

    private String description;

    public abstract List<? extends Guarantor> getGuarantor();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Coverage extends BackboneElement {
        private Reference coverage;

        private Integer priority;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Guarantor extends BackboneElement {
        private Reference party;

        private Boolean onHold;

        private Period period;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Account", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "type",
        "name",
        "subject",
        "servicePeriod",
        "coverage",
        "owner",
        "description",
        "guarantor",
        "partOf"
    })
    public static class R4 extends Account {
        private List<Guarantor> guarantor;

        private Reference partOf;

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
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setSubject(List<Reference> subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setServicePeriod(Period servicePeriod) {
            super.setServicePeriod(servicePeriod);
            return this;
        }

        @Override
        public R4 setCoverage(List<Coverage> coverage) {
            super.setCoverage(coverage);
            return this;
        }

        @Override
        public R4 setOwner(Reference owner) {
            super.setOwner(owner);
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
        @ElementOrder({"party", "onHold", "period"})
        public static class Guarantor extends Account.Guarantor {
            @Override
            public Guarantor setParty(Reference party) {
                super.setParty(party);
                return this;
            }

            @Override
            public Guarantor setOnHold(Boolean onHold) {
                super.setOnHold(onHold);
                return this;
            }

            @Override
            public Guarantor setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Account", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "billingStatus",
        "type",
        "name",
        "subject",
        "servicePeriod",
        "coverage",
        "owner",
        "description",
        "guarantor",
        "diagnosis",
        "procedure",
        "relatedAccount",
        "currency",
        "balance",
        "calculatedAt"
    })
    public static class R5 extends Account {
        private CodeableConcept billingStatus;

        private List<Guarantor> guarantor;

        private List<Diagnosis> diagnosis;

        private List<Procedure> procedure;

        private List<RelatedAccount> relatedAccount;

        private CodeableConcept currency;

        private List<Balance> balance;

        private OffsetDateTime calculatedAt;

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
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setSubject(List<Reference> subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setServicePeriod(Period servicePeriod) {
            super.setServicePeriod(servicePeriod);
            return this;
        }

        @Override
        public R5 setCoverage(List<Coverage> coverage) {
            super.setCoverage(coverage);
            return this;
        }

        @Override
        public R5 setOwner(Reference owner) {
            super.setOwner(owner);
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
        @ElementOrder({"party", "onHold", "period"})
        public static class Guarantor extends Account.Guarantor {
            @Override
            public Guarantor setParty(Reference party) {
                super.setParty(party);
                return this;
            }

            @Override
            public Guarantor setOnHold(Boolean onHold) {
                super.setOnHold(onHold);
                return this;
            }

            @Override
            public Guarantor setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Diagnosis extends BackboneElement {
            private Integer sequence;

            private CodeableReference condition;

            private OffsetDateTime dateOfDiagnosis;

            private List<CodeableConcept> type;

            private Boolean onAdmission;

            private List<CodeableConcept> packageCode;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Procedure extends BackboneElement {
            private Integer sequence;

            private CodeableReference code;

            private OffsetDateTime dateOfService;

            private List<CodeableConcept> type;

            private List<CodeableConcept> packageCode;

            private List<Reference> device;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class RelatedAccount extends BackboneElement {
            private CodeableConcept relationship;

            private Reference account;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Balance extends BackboneElement {
            private CodeableConcept aggregate;

            private CodeableConcept term;

            private Boolean estimate;

            private Money amount;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Account", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "billingStatus",
        "type",
        "name",
        "subject",
        "servicePeriod",
        "covers",
        "coverage",
        "owner",
        "description",
        "guarantor",
        "diagnosis",
        "procedure",
        "parent",
        "currency",
        "balance",
        "calculatedAt"
    })
    public static class R6 extends Account {
        private CodeableConcept billingStatus;

        private List<Reference> covers;

        private List<Guarantor> guarantor;

        private List<Diagnosis> diagnosis;

        private List<Procedure> procedure;

        private Reference parent;

        private CodeableConcept currency;

        private List<Balance> balance;

        private OffsetDateTime calculatedAt;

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
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setSubject(List<Reference> subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setServicePeriod(Period servicePeriod) {
            super.setServicePeriod(servicePeriod);
            return this;
        }

        @Override
        public R6 setCoverage(List<Coverage> coverage) {
            super.setCoverage(coverage);
            return this;
        }

        @Override
        public R6 setOwner(Reference owner) {
            super.setOwner(owner);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"party", "onHold", "period", "account", "responsibility", "limit", "rank"})
        public static class Guarantor extends Account.Guarantor {
            private Reference account;

            private Quantity responsibility;

            private Money limit;

            private Integer rank;

            @Override
            public Guarantor setParty(Reference party) {
                super.setParty(party);
                return this;
            }

            @Override
            public Guarantor setOnHold(Boolean onHold) {
                super.setOnHold(onHold);
                return this;
            }

            @Override
            public Guarantor setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Diagnosis extends BackboneElement {
            private Integer sequence;

            private CodeableReference condition;

            private OffsetDateTime dateOfDiagnosis;

            private List<CodeableConcept> type;

            private Boolean onAdmission;

            private List<CodeableConcept> packageCode;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Procedure extends BackboneElement {
            private Integer sequence;

            private CodeableReference code;

            private OffsetDateTime dateOfService;

            private List<CodeableConcept> type;

            private List<CodeableConcept> packageCode;

            private List<Reference> device;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Balance extends BackboneElement {
            private CodeableConcept aggregate;

            private CodeableConcept term;

            private Boolean estimate;

            private Money amount;
        }
    }
}
