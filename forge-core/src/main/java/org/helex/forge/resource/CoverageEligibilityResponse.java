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
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Money;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CoverageEligibilityResponse")
public abstract class CoverageEligibilityResponse extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private List<String> purpose;

    private Reference patient;

    private LocalDate servicedDate;

    private Period servicedPeriod;

    private OffsetDateTime created;

    private Reference requestor;

    private Reference request;

    private String outcome;

    private String disposition;

    private Reference insurer;

    private List<Insurance> insurance;

    private String preAuthRef;

    private CodeableConcept form;

    public abstract List<? extends Error> getError();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Insurance extends BackboneElement {
        private Reference coverage;

        private Boolean inforce;

        private Period benefitPeriod;

        private List<Item> item;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Item extends BackboneElement {
            private CodeableConcept category;

            private CodeableConcept productOrService;

            private List<CodeableConcept> modifier;

            private Reference provider;

            private Boolean excluded;

            private String name;

            private String description;

            private CodeableConcept network;

            private CodeableConcept unit;

            private CodeableConcept term;

            private List<Benefit> benefit;

            private Boolean authorizationRequired;

            private List<CodeableConcept> authorizationSupporting;

            private String authorizationUrl;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Benefit extends BackboneElement {
                private CodeableConcept type;

                private Integer allowedUnsignedInt;

                private String allowedString;

                private Money allowedMoney;

                private Integer usedUnsignedInt;

                private String usedString;

                private Money usedMoney;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Error extends BackboneElement {
        private CodeableConcept code;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CoverageEligibilityResponse", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "purpose",
        "patient",
        "servicedDate",
        "servicedPeriod",
        "created",
        "requestor",
        "request",
        "outcome",
        "disposition",
        "insurer",
        "insurance",
        "preAuthRef",
        "form",
        "error"
    })
    public static class R4 extends CoverageEligibilityResponse {
        private List<Error> error;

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
        public R4 setRequestor(Reference requestor) {
            super.setRequestor(requestor);
            return this;
        }

        @Override
        public R4 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R4 setOutcome(String outcome) {
            super.setOutcome(outcome);
            return this;
        }

        @Override
        public R4 setDisposition(String disposition) {
            super.setDisposition(disposition);
            return this;
        }

        @Override
        public R4 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R4 setInsurance(List<Insurance> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R4 setPreAuthRef(String preAuthRef) {
            super.setPreAuthRef(preAuthRef);
            return this;
        }

        @Override
        public R4 setForm(CodeableConcept form) {
            super.setForm(form);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code"})
        public static class Error extends CoverageEligibilityResponse.Error {
            @Override
            public Error setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CoverageEligibilityResponse", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "purpose",
        "patient",
        "event",
        "servicedDate",
        "servicedPeriod",
        "created",
        "requestor",
        "request",
        "outcome",
        "disposition",
        "insurer",
        "insurance",
        "preAuthRef",
        "form",
        "error"
    })
    public static class R5 extends CoverageEligibilityResponse {
        private List<Event> event;

        private List<Error> error;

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
        public R5 setRequestor(Reference requestor) {
            super.setRequestor(requestor);
            return this;
        }

        @Override
        public R5 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R5 setOutcome(String outcome) {
            super.setOutcome(outcome);
            return this;
        }

        @Override
        public R5 setDisposition(String disposition) {
            super.setDisposition(disposition);
            return this;
        }

        @Override
        public R5 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R5 setInsurance(List<Insurance> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R5 setPreAuthRef(String preAuthRef) {
            super.setPreAuthRef(preAuthRef);
            return this;
        }

        @Override
        public R5 setForm(CodeableConcept form) {
            super.setForm(form);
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
        @ElementOrder({"code", "expression"})
        public static class Error extends CoverageEligibilityResponse.Error {
            private List<String> expression;

            @Override
            public Error setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(
            url = "http://hl7.org/fhir/StructureDefinition/CoverageEligibilityResponse",
            fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "statusReason",
        "purpose",
        "patient",
        "event",
        "servicedDate",
        "servicedPeriod",
        "created",
        "requestor",
        "request",
        "outcome",
        "disposition",
        "insurer",
        "insurance",
        "preAuthRef",
        "form",
        "error"
    })
    public static class R6 extends CoverageEligibilityResponse {
        private String statusReason;

        private List<Event> event;

        private List<Error> error;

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
        public R6 setRequestor(Reference requestor) {
            super.setRequestor(requestor);
            return this;
        }

        @Override
        public R6 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R6 setOutcome(String outcome) {
            super.setOutcome(outcome);
            return this;
        }

        @Override
        public R6 setDisposition(String disposition) {
            super.setDisposition(disposition);
            return this;
        }

        @Override
        public R6 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R6 setInsurance(List<Insurance> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R6 setPreAuthRef(String preAuthRef) {
            super.setPreAuthRef(preAuthRef);
            return this;
        }

        @Override
        public R6 setForm(CodeableConcept form) {
            super.setForm(form);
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
        @ElementOrder({"code", "expression"})
        public static class Error extends CoverageEligibilityResponse.Error {
            private List<String> expression;

            @Override
            public Error setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }
        }
    }
}
