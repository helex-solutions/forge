package org.helex.forge.resource;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Money;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PaymentNotice")
public abstract class PaymentNotice extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private Reference request;

    private Reference response;

    private OffsetDateTime created;

    private Reference payment;

    private LocalDate paymentDate;

    private Reference payee;

    private Reference recipient;

    private Money amount;

    private CodeableConcept paymentStatus;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PaymentNotice", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "request",
        "response",
        "created",
        "provider",
        "payment",
        "paymentDate",
        "payee",
        "recipient",
        "amount",
        "paymentStatus"
    })
    public static class R4 extends PaymentNotice {
        private Reference provider;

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
        public R4 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R4 setResponse(Reference response) {
            super.setResponse(response);
            return this;
        }

        @Override
        public R4 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R4 setPayment(Reference payment) {
            super.setPayment(payment);
            return this;
        }

        @Override
        public R4 setPaymentDate(LocalDate paymentDate) {
            super.setPaymentDate(paymentDate);
            return this;
        }

        @Override
        public R4 setPayee(Reference payee) {
            super.setPayee(payee);
            return this;
        }

        @Override
        public R4 setRecipient(Reference recipient) {
            super.setRecipient(recipient);
            return this;
        }

        @Override
        public R4 setAmount(Money amount) {
            super.setAmount(amount);
            return this;
        }

        @Override
        public R4 setPaymentStatus(CodeableConcept paymentStatus) {
            super.setPaymentStatus(paymentStatus);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PaymentNotice", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "request",
        "response",
        "created",
        "reporter",
        "payment",
        "paymentDate",
        "payee",
        "recipient",
        "amount",
        "paymentStatus"
    })
    public static class R5 extends PaymentNotice {
        private Reference reporter;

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
        public R5 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R5 setResponse(Reference response) {
            super.setResponse(response);
            return this;
        }

        @Override
        public R5 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R5 setPayment(Reference payment) {
            super.setPayment(payment);
            return this;
        }

        @Override
        public R5 setPaymentDate(LocalDate paymentDate) {
            super.setPaymentDate(paymentDate);
            return this;
        }

        @Override
        public R5 setPayee(Reference payee) {
            super.setPayee(payee);
            return this;
        }

        @Override
        public R5 setRecipient(Reference recipient) {
            super.setRecipient(recipient);
            return this;
        }

        @Override
        public R5 setAmount(Money amount) {
            super.setAmount(amount);
            return this;
        }

        @Override
        public R5 setPaymentStatus(CodeableConcept paymentStatus) {
            super.setPaymentStatus(paymentStatus);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PaymentNotice", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "statusReason",
        "request",
        "response",
        "created",
        "reporter",
        "payment",
        "paymentDate",
        "claimIdentifier",
        "payee",
        "recipient",
        "patient",
        "amount",
        "paymentStatus"
    })
    public static class R6 extends PaymentNotice {
        private String statusReason;

        private Reference reporter;

        private List<Identifier> claimIdentifier;

        private Reference patient;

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
        public R6 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R6 setResponse(Reference response) {
            super.setResponse(response);
            return this;
        }

        @Override
        public R6 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R6 setPayment(Reference payment) {
            super.setPayment(payment);
            return this;
        }

        @Override
        public R6 setPaymentDate(LocalDate paymentDate) {
            super.setPaymentDate(paymentDate);
            return this;
        }

        @Override
        public R6 setPayee(Reference payee) {
            super.setPayee(payee);
            return this;
        }

        @Override
        public R6 setRecipient(Reference recipient) {
            super.setRecipient(recipient);
            return this;
        }

        @Override
        public R6 setAmount(Money amount) {
            super.setAmount(amount);
            return this;
        }

        @Override
        public R6 setPaymentStatus(CodeableConcept paymentStatus) {
            super.setPaymentStatus(paymentStatus);
            return this;
        }
    }
}
