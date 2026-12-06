package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PaymentReconciliation")
public abstract class PaymentReconciliation extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private Period period;

    private OffsetDateTime created;

    private Reference paymentIssuer;

    private Reference request;

    private Reference requestor;

    private String outcome;

    private String disposition;

    private Identifier paymentIdentifier;

    private CodeableConcept formCode;

    public abstract List<? extends ProcessNote> getProcessNote();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class ProcessNote extends BackboneElement {
        private String type;

        private String text;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PaymentReconciliation", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "period",
        "created",
        "paymentIssuer",
        "request",
        "requestor",
        "outcome",
        "disposition",
        "paymentDate",
        "paymentAmount",
        "paymentIdentifier",
        "detail",
        "formCode",
        "processNote"
    })
    public static class R4 extends PaymentReconciliation {
        private LocalDate paymentDate;

        private Money paymentAmount;

        private List<Detail> detail;

        private List<ProcessNote> processNote;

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
        public R4 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R4 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R4 setPaymentIssuer(Reference paymentIssuer) {
            super.setPaymentIssuer(paymentIssuer);
            return this;
        }

        @Override
        public R4 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R4 setRequestor(Reference requestor) {
            super.setRequestor(requestor);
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
        public R4 setPaymentIdentifier(Identifier paymentIdentifier) {
            super.setPaymentIdentifier(paymentIdentifier);
            return this;
        }

        @Override
        public R4 setFormCode(CodeableConcept formCode) {
            super.setFormCode(formCode);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Detail extends BackboneElement {
            private Identifier identifier;

            private Identifier predecessor;

            private CodeableConcept type;

            private Reference request;

            private Reference submitter;

            private Reference response;

            private LocalDate date;

            private Reference responsible;

            private Reference payee;

            private Money amount;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "text"})
        public static class ProcessNote extends PaymentReconciliation.ProcessNote {
            @Override
            public ProcessNote setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public ProcessNote setText(String text) {
                super.setText(text);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PaymentReconciliation", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "type",
        "status",
        "kind",
        "period",
        "created",
        "enterer",
        "issuerType",
        "paymentIssuer",
        "request",
        "requestor",
        "outcome",
        "disposition",
        "date",
        "location",
        "method",
        "cardBrand",
        "accountNumber",
        "expirationDate",
        "processor",
        "referenceNumber",
        "authorization",
        "tenderedAmount",
        "returnedAmount",
        "amount",
        "paymentIdentifier",
        "allocation",
        "formCode",
        "processNote"
    })
    public static class R5 extends PaymentReconciliation {
        private CodeableConcept type;

        private CodeableConcept kind;

        private Reference enterer;

        private CodeableConcept issuerType;

        private LocalDate date;

        private Reference location;

        private CodeableConcept method;

        private String cardBrand;

        private String accountNumber;

        private LocalDate expirationDate;

        private String processor;

        private String referenceNumber;

        private String authorization;

        private Money tenderedAmount;

        private Money returnedAmount;

        private Money amount;

        private List<Allocation> allocation;

        private List<ProcessNote> processNote;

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
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R5 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R5 setPaymentIssuer(Reference paymentIssuer) {
            super.setPaymentIssuer(paymentIssuer);
            return this;
        }

        @Override
        public R5 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R5 setRequestor(Reference requestor) {
            super.setRequestor(requestor);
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
        public R5 setPaymentIdentifier(Identifier paymentIdentifier) {
            super.setPaymentIdentifier(paymentIdentifier);
            return this;
        }

        @Override
        public R5 setFormCode(CodeableConcept formCode) {
            super.setFormCode(formCode);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Allocation extends BackboneElement {
            private Identifier identifier;

            private Identifier predecessor;

            private Reference target;

            private String targetItemString;

            private Identifier targetItemIdentifier;

            private Integer targetItemPositiveInt;

            private Reference encounter;

            private Reference account;

            private CodeableConcept type;

            private Reference submitter;

            private Reference response;

            private LocalDate date;

            private Reference responsible;

            private Reference payee;

            private Money amount;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "text"})
        public static class ProcessNote extends PaymentReconciliation.ProcessNote {
            @Override
            public ProcessNote setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public ProcessNote setText(String text) {
                super.setText(text);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PaymentReconciliation", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "type",
        "status",
        "statusReason",
        "kind",
        "period",
        "created",
        "enterer",
        "issuerType",
        "paymentIssuer",
        "request",
        "requestor",
        "outcome",
        "disposition",
        "date",
        "location",
        "method",
        "cardBrand",
        "accountNumber",
        "expirationDate",
        "processor",
        "referenceNumber",
        "authorization",
        "tenderedAmount",
        "returnedAmount",
        "amount",
        "paymentIdentifier",
        "allocation",
        "formCode",
        "processNote"
    })
    public static class R6 extends PaymentReconciliation {
        private CodeableConcept type;

        private String statusReason;

        private CodeableConcept kind;

        private Reference enterer;

        private CodeableConcept issuerType;

        private LocalDate date;

        private Reference location;

        private CodeableConcept method;

        private String cardBrand;

        private String accountNumber;

        private LocalDate expirationDate;

        private String processor;

        private String referenceNumber;

        private String authorization;

        private Money tenderedAmount;

        private Money returnedAmount;

        private Money amount;

        private List<Allocation> allocation;

        private List<ProcessNote> processNote;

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
        public R6 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R6 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R6 setPaymentIssuer(Reference paymentIssuer) {
            super.setPaymentIssuer(paymentIssuer);
            return this;
        }

        @Override
        public R6 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R6 setRequestor(Reference requestor) {
            super.setRequestor(requestor);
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
        public R6 setPaymentIdentifier(Identifier paymentIdentifier) {
            super.setPaymentIdentifier(paymentIdentifier);
            return this;
        }

        @Override
        public R6 setFormCode(CodeableConcept formCode) {
            super.setFormCode(formCode);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Allocation extends BackboneElement {
            private Identifier identifier;

            private Identifier predecessor;

            private Reference target;

            private String targetItemString;

            private Identifier targetItemIdentifier;

            private Integer targetItemPositiveInt;

            private Reference characteristics;

            private Reference encounter;

            private Reference account;

            private CodeableConcept type;

            private Reference submitter;

            private Reference response;

            private LocalDate date;

            private Reference responsible;

            private Reference payee;

            private Money amount;

            private List<Integer> noteNumber;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"class", "number", "type", "text"})
        public static class ProcessNote extends PaymentReconciliation.ProcessNote {
            @JsonProperty("class")
            private CodeableConcept class_;

            private Integer number;

            @Override
            public ProcessNote setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public ProcessNote setText(String text) {
                super.setText(text);
                return this;
            }
        }
    }
}
