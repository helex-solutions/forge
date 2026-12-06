package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Address;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.ExtendedContactDetail;
import org.helex.forge.datatype.HumanName;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/InsurancePlan")
public abstract class InsurancePlan extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private List<CodeableConcept> type;

    private String name;

    private List<String> alias;

    private Period period;

    private Reference ownedBy;

    private Reference administeredBy;

    private List<Reference> coverageArea;

    private List<Reference> endpoint;

    private List<Reference> network;

    private List<Coverage> coverage;

    private List<Plan> plan;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Coverage extends BackboneElement {
        private CodeableConcept type;

        private List<Reference> network;

        private List<Benefit> benefit;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Benefit extends BackboneElement {
            private CodeableConcept type;

            private String requirement;

            private List<Limit> limit;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Limit extends BackboneElement {
                private Quantity value;

                private CodeableConcept code;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Plan extends BackboneElement {
        private List<Identifier> identifier;

        private CodeableConcept type;

        private List<Reference> coverageArea;

        private List<Reference> network;

        private List<GeneralCost> generalCost;

        private List<SpecificCost> specificCost;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class GeneralCost extends BackboneElement {
            private CodeableConcept type;

            private Integer groupSize;

            private Money cost;

            private String comment;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SpecificCost extends BackboneElement {
            private CodeableConcept category;

            private List<Benefit> benefit;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Benefit extends BackboneElement {
                private CodeableConcept type;

                private List<Cost> cost;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class Cost extends BackboneElement {
                    private CodeableConcept type;

                    private CodeableConcept applicability;

                    private List<CodeableConcept> qualifiers;

                    private Quantity value;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/InsurancePlan", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "type",
        "name",
        "alias",
        "period",
        "ownedBy",
        "administeredBy",
        "coverageArea",
        "contact",
        "endpoint",
        "network",
        "coverage",
        "plan"
    })
    public static class R4 extends InsurancePlan {
        private List<Contact> contact;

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
        public R4 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setAlias(List<String> alias) {
            super.setAlias(alias);
            return this;
        }

        @Override
        public R4 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R4 setOwnedBy(Reference ownedBy) {
            super.setOwnedBy(ownedBy);
            return this;
        }

        @Override
        public R4 setAdministeredBy(Reference administeredBy) {
            super.setAdministeredBy(administeredBy);
            return this;
        }

        @Override
        public R4 setCoverageArea(List<Reference> coverageArea) {
            super.setCoverageArea(coverageArea);
            return this;
        }

        @Override
        public R4 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }

        @Override
        public R4 setNetwork(List<Reference> network) {
            super.setNetwork(network);
            return this;
        }

        @Override
        public R4 setCoverage(List<Coverage> coverage) {
            super.setCoverage(coverage);
            return this;
        }

        @Override
        public R4 setPlan(List<Plan> plan) {
            super.setPlan(plan);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Contact extends BackboneElement {
            private CodeableConcept purpose;

            private HumanName name;

            private List<ContactPoint> telecom;

            private Address address;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/InsurancePlan", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "type",
        "name",
        "alias",
        "period",
        "ownedBy",
        "administeredBy",
        "coverageArea",
        "contact",
        "endpoint",
        "network",
        "coverage",
        "plan"
    })
    public static class R5 extends InsurancePlan {
        private List<ExtendedContactDetail> contact;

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
        public R5 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setAlias(List<String> alias) {
            super.setAlias(alias);
            return this;
        }

        @Override
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R5 setOwnedBy(Reference ownedBy) {
            super.setOwnedBy(ownedBy);
            return this;
        }

        @Override
        public R5 setAdministeredBy(Reference administeredBy) {
            super.setAdministeredBy(administeredBy);
            return this;
        }

        @Override
        public R5 setCoverageArea(List<Reference> coverageArea) {
            super.setCoverageArea(coverageArea);
            return this;
        }

        @Override
        public R5 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }

        @Override
        public R5 setNetwork(List<Reference> network) {
            super.setNetwork(network);
            return this;
        }

        @Override
        public R5 setCoverage(List<Coverage> coverage) {
            super.setCoverage(coverage);
            return this;
        }

        @Override
        public R5 setPlan(List<Plan> plan) {
            super.setPlan(plan);
            return this;
        }
    }
}
