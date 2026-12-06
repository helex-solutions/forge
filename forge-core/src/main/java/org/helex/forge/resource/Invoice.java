package org.helex.forge.resource;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.MonetaryComponent;
import org.helex.forge.datatype.Money;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Invoice")
public abstract class Invoice extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private String cancelledReason;

    private CodeableConcept type;

    private Reference subject;

    private Reference recipient;

    private OffsetDateTime date;

    private List<Participant> participant;

    private Reference issuer;

    private Reference account;

    private Money totalNet;

    private Money totalGross;

    private String paymentTerms;

    private List<Annotation> note;

    public abstract List<? extends LineItem> getLineItem();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Participant extends BackboneElement {
        private CodeableConcept role;

        private Reference actor;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class LineItem extends BackboneElement {
        private Integer sequence;

        private Reference chargeItemReference;

        private CodeableConcept chargeItemCodeableConcept;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Invoice", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "cancelledReason",
        "type",
        "subject",
        "recipient",
        "date",
        "participant",
        "issuer",
        "account",
        "lineItem",
        "totalPriceComponent",
        "totalNet",
        "totalGross",
        "paymentTerms",
        "note"
    })
    public static class R4 extends Invoice {
        private List<LineItem> lineItem;

        private List<LineItem.PriceComponent> totalPriceComponent;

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
        public R4 setCancelledReason(String cancelledReason) {
            super.setCancelledReason(cancelledReason);
            return this;
        }

        @Override
        public R4 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setRecipient(Reference recipient) {
            super.setRecipient(recipient);
            return this;
        }

        @Override
        public R4 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R4 setParticipant(List<Participant> participant) {
            super.setParticipant(participant);
            return this;
        }

        @Override
        public R4 setIssuer(Reference issuer) {
            super.setIssuer(issuer);
            return this;
        }

        @Override
        public R4 setAccount(Reference account) {
            super.setAccount(account);
            return this;
        }

        @Override
        public R4 setTotalNet(Money totalNet) {
            super.setTotalNet(totalNet);
            return this;
        }

        @Override
        public R4 setTotalGross(Money totalGross) {
            super.setTotalGross(totalGross);
            return this;
        }

        @Override
        public R4 setPaymentTerms(String paymentTerms) {
            super.setPaymentTerms(paymentTerms);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"sequence", "chargeItemReference", "chargeItemCodeableConcept", "priceComponent"})
        public static class LineItem extends Invoice.LineItem {
            private List<PriceComponent> priceComponent;

            @Override
            public LineItem setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public LineItem setChargeItemReference(Reference chargeItemReference) {
                super.setChargeItemReference(chargeItemReference);
                return this;
            }

            @Override
            public LineItem setChargeItemCodeableConcept(CodeableConcept chargeItemCodeableConcept) {
                super.setChargeItemCodeableConcept(chargeItemCodeableConcept);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class PriceComponent extends BackboneElement {
                private String type;

                private CodeableConcept code;

                private BigDecimal factor;

                private Money amount;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Invoice", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "cancelledReason",
        "type",
        "subject",
        "recipient",
        "date",
        "creation",
        "periodDate",
        "periodPeriod",
        "participant",
        "issuer",
        "account",
        "lineItem",
        "totalPriceComponent",
        "totalNet",
        "totalGross",
        "paymentTerms",
        "note"
    })
    public static class R5 extends Invoice {
        private OffsetDateTime creation;

        private LocalDate periodDate;

        private Period periodPeriod;

        private List<LineItem> lineItem;

        private List<MonetaryComponent> totalPriceComponent;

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
        public R5 setCancelledReason(String cancelledReason) {
            super.setCancelledReason(cancelledReason);
            return this;
        }

        @Override
        public R5 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setRecipient(Reference recipient) {
            super.setRecipient(recipient);
            return this;
        }

        @Override
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R5 setParticipant(List<Participant> participant) {
            super.setParticipant(participant);
            return this;
        }

        @Override
        public R5 setIssuer(Reference issuer) {
            super.setIssuer(issuer);
            return this;
        }

        @Override
        public R5 setAccount(Reference account) {
            super.setAccount(account);
            return this;
        }

        @Override
        public R5 setTotalNet(Money totalNet) {
            super.setTotalNet(totalNet);
            return this;
        }

        @Override
        public R5 setTotalGross(Money totalGross) {
            super.setTotalGross(totalGross);
            return this;
        }

        @Override
        public R5 setPaymentTerms(String paymentTerms) {
            super.setPaymentTerms(paymentTerms);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "sequence",
            "servicedDate",
            "servicedPeriod",
            "chargeItemReference",
            "chargeItemCodeableConcept",
            "priceComponent"
        })
        public static class LineItem extends Invoice.LineItem {
            private LocalDate servicedDate;

            private Period servicedPeriod;

            private List<MonetaryComponent> priceComponent;

            @Override
            public LineItem setSequence(Integer sequence) {
                super.setSequence(sequence);
                return this;
            }

            @Override
            public LineItem setChargeItemReference(Reference chargeItemReference) {
                super.setChargeItemReference(chargeItemReference);
                return this;
            }

            @Override
            public LineItem setChargeItemCodeableConcept(CodeableConcept chargeItemCodeableConcept) {
                super.setChargeItemCodeableConcept(chargeItemCodeableConcept);
                return this;
            }
        }
    }
}
