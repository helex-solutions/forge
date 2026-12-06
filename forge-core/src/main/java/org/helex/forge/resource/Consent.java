package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Consent — a record of a patient's authorization for use of their data, including
 * policy references and specific provisions.
 *
 * <p>See https://hl7.org/fhir/consent.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Consent")
public abstract class Consent extends DomainResource {

    private List<Identifier> identifier;
    private String status; // draft | active | inactive | not-done | entered-in-error | unknown
    private List<CodeableConcept> category;

    public abstract List<? extends Verification> getVerification();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Verification extends BackboneElement {
        private Boolean verified;
        private Reference verifiedWith;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Actor extends BackboneElement {
        private CodeableConcept role;
        private Reference reference;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Data extends BackboneElement {
        private String meaning; // instance | related | dependents | authoredby
        private Reference reference;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Consent", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "scope",
        "category",
        "patient",
        "dateTime",
        "performer",
        "organization",
        "sourceAttachment",
        "sourceReference",
        "policy",
        "policyRule",
        "verification",
        "provision"
    })
    public static class R4 extends Consent {
        private CodeableConcept scope;

        private Reference patient;

        private OffsetDateTime dateTime;

        private List<Reference> performer;

        private List<Reference> organization;

        private Attachment sourceAttachment;

        private Reference sourceReference;

        private List<Policy> policy;

        private CodeableConcept policyRule;

        private List<Verification> verification;

        private Provision provision;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Policy extends BackboneElement {
            private String authority;

            private String uri;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"verified", "verifiedWith", "verificationDate"})
        public static class Verification extends Consent.Verification {
            private OffsetDateTime verificationDate;

            @Override
            public Verification setVerified(Boolean verified) {
                super.setVerified(verified);
                return this;
            }

            @Override
            public Verification setVerifiedWith(Reference verifiedWith) {
                super.setVerifiedWith(verifiedWith);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Provision extends BackboneElement {
            private String type;

            private Period period;

            private List<Actor> actor;

            private List<CodeableConcept> action;

            private List<Coding> securityLabel;

            private List<Coding> purpose;

            @JsonProperty("class")
            private List<Coding> class_;

            private List<CodeableConcept> code;

            private Period dataPeriod;

            private List<Data> data;

            private List<Provision> provision;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Actor extends BackboneElement {
                private CodeableConcept role;

                private Reference reference;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Data extends BackboneElement {
                private String meaning;

                private Reference reference;
            }
        }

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
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Consent", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "category",
        "subject",
        "date",
        "period",
        "grantor",
        "grantee",
        "manager",
        "controller",
        "sourceAttachment",
        "sourceReference",
        "regulatoryBasis",
        "policyBasis",
        "policyText",
        "verification",
        "decision",
        "provision"
    })
    public static class R5 extends Consent {
        private Reference subject;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime date;

        private Period period;
        private List<Reference> grantor;
        private List<Reference> grantee;
        private List<Reference> manager;
        private List<Reference> controller;
        private List<Attachment> sourceAttachment;
        private List<Reference> sourceReference;
        private List<CodeableConcept> regulatoryBasis;
        private PolicyBasis policyBasis;
        private List<Reference> policyText;
        private List<Verification> verification;
        private String decision; // deny | permit
        private List<Provision> provision;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class PolicyBasis extends BackboneElement {
            private Reference reference;
            private String url;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"verified", "verificationType", "verifiedBy", "verifiedWith", "verificationDate"})
        public static class Verification extends Consent.Verification {
            private CodeableConcept verificationType;
            private Reference verifiedBy;

            @JsonFormat(shape = JsonFormat.Shape.STRING)
            private List<OffsetDateTime> verificationDate;

            @Override
            public Verification setVerified(Boolean verified) {
                super.setVerified(verified);
                return this;
            }

            @Override
            public Verification setVerifiedWith(Reference verifiedWith) {
                super.setVerifiedWith(verifiedWith);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Provision extends BackboneElement {
            private Period period;
            private List<Actor> actor;
            private List<CodeableConcept> action;
            private List<Coding> securityLabel;
            private List<Coding> purpose;
            private List<Coding> documentType;
            private List<Coding> resourceType;
            private List<CodeableConcept> code;
            private Period dataPeriod;
            private List<Data> data;
            private Expression expression;
            private List<Provision> provision;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Actor extends BackboneElement {
                private CodeableConcept role;

                private Reference reference;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Data extends BackboneElement {
                private String meaning;

                private Reference reference;
            }
        }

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
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Consent", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "category",
        "subject",
        "date",
        "period",
        "grantor",
        "grantee",
        "manager",
        "controller",
        "sourceAttachment",
        "sourceReference",
        "regulatoryBasis",
        "policyBasis",
        "policyText",
        "verification",
        "decision",
        "provision"
    })
    public static class R6 extends Consent {
        private Reference subject;

        private LocalDate date;

        private Period period;

        private List<Reference> grantor;

        private List<Reference> grantee;

        private List<Reference> manager;

        private List<Reference> controller;

        private List<Attachment> sourceAttachment;

        private List<Reference> sourceReference;

        private List<CodeableConcept> regulatoryBasis;

        private PolicyBasis policyBasis;

        private List<Reference> policyText;

        private List<Verification> verification;

        private String decision;

        private List<Provision> provision;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class PolicyBasis extends BackboneElement {
            private Reference reference;

            private String uri;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"verified", "type", "verifiedBy", "verifiedWith", "date"})
        public static class Verification extends Consent.Verification {
            private CodeableConcept type;

            private Reference verifiedBy;

            private List<OffsetDateTime> date;

            @Override
            public Verification setVerified(Boolean verified) {
                super.setVerified(verified);
                return this;
            }

            @Override
            public Verification setVerifiedWith(Reference verifiedWith) {
                super.setVerifiedWith(verifiedWith);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Provision extends BackboneElement {
            private Period period;

            private List<Actor> actor;

            private List<CodeableConcept> action;

            private List<Coding> securityLabel;

            private List<Coding> purpose;

            private List<Coding> documentType;

            private List<Coding> resourceType;

            private List<CodeableConcept> code;

            private Period dataPeriod;

            private List<Data> data;

            private List<Provision> provision;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Actor extends BackboneElement {
                private CodeableConcept role;

                private Reference reference;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Data extends BackboneElement {
                private String meaning;

                private Reference reference;
            }
        }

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
    }
}
