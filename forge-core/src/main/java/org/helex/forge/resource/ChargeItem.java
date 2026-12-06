package org.helex.forge.resource;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.MonetaryComponent;
import org.helex.forge.datatype.Money;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ChargeItem")
public abstract class ChargeItem extends DomainResource {
    private List<Identifier> identifier;

    private List<String> definitionUri;

    private List<String> definitionCanonical;

    private String status;

    private List<Reference> partOf;

    private CodeableConcept code;

    private Reference subject;

    private OffsetDateTime occurrenceDateTime;

    private Period occurrencePeriod;

    private Timing occurrenceTiming;

    private List<Performer> performer;

    private Reference performingOrganization;

    private Reference requestingOrganization;

    private Reference costCenter;

    private Quantity quantity;

    private List<CodeableConcept> bodysite;

    private Reference enterer;

    private OffsetDateTime enteredDate;

    private List<CodeableConcept> reason;

    private List<Reference> account;

    private List<Annotation> note;

    private List<Reference> supportingInformation;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Performer extends BackboneElement {
        private CodeableConcept function;

        private Reference actor;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ChargeItem", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "definitionUri",
        "definitionCanonical",
        "status",
        "partOf",
        "code",
        "subject",
        "context",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "performer",
        "performingOrganization",
        "requestingOrganization",
        "costCenter",
        "quantity",
        "bodysite",
        "factorOverride",
        "priceOverride",
        "overrideReason",
        "enterer",
        "enteredDate",
        "reason",
        "service",
        "productReference",
        "productCodeableConcept",
        "account",
        "note",
        "supportingInformation"
    })
    public static class R4 extends ChargeItem {
        private Reference context;

        private BigDecimal factorOverride;

        private Money priceOverride;

        private String overrideReason;

        private List<Reference> service;

        private Reference productReference;

        private CodeableConcept productCodeableConcept;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setDefinitionUri(List<String> definitionUri) {
            super.setDefinitionUri(definitionUri);
            return this;
        }

        @Override
        public R4 setDefinitionCanonical(List<String> definitionCanonical) {
            super.setDefinitionCanonical(definitionCanonical);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R4 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setOccurrenceDateTime(OffsetDateTime occurrenceDateTime) {
            super.setOccurrenceDateTime(occurrenceDateTime);
            return this;
        }

        @Override
        public R4 setOccurrencePeriod(Period occurrencePeriod) {
            super.setOccurrencePeriod(occurrencePeriod);
            return this;
        }

        @Override
        public R4 setOccurrenceTiming(Timing occurrenceTiming) {
            super.setOccurrenceTiming(occurrenceTiming);
            return this;
        }

        @Override
        public R4 setPerformer(List<Performer> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R4 setPerformingOrganization(Reference performingOrganization) {
            super.setPerformingOrganization(performingOrganization);
            return this;
        }

        @Override
        public R4 setRequestingOrganization(Reference requestingOrganization) {
            super.setRequestingOrganization(requestingOrganization);
            return this;
        }

        @Override
        public R4 setCostCenter(Reference costCenter) {
            super.setCostCenter(costCenter);
            return this;
        }

        @Override
        public R4 setQuantity(Quantity quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R4 setBodysite(List<CodeableConcept> bodysite) {
            super.setBodysite(bodysite);
            return this;
        }

        @Override
        public R4 setEnterer(Reference enterer) {
            super.setEnterer(enterer);
            return this;
        }

        @Override
        public R4 setEnteredDate(OffsetDateTime enteredDate) {
            super.setEnteredDate(enteredDate);
            return this;
        }

        @Override
        public R4 setReason(List<CodeableConcept> reason) {
            super.setReason(reason);
            return this;
        }

        @Override
        public R4 setAccount(List<Reference> account) {
            super.setAccount(account);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ChargeItem", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "definitionUri",
        "definitionCanonical",
        "status",
        "partOf",
        "code",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "performer",
        "performingOrganization",
        "requestingOrganization",
        "costCenter",
        "quantity",
        "bodysite",
        "unitPriceComponent",
        "totalPriceComponent",
        "overrideReason",
        "enterer",
        "enteredDate",
        "reason",
        "service",
        "product",
        "account",
        "note",
        "supportingInformation"
    })
    public static class R5 extends ChargeItem {
        private Reference encounter;

        private MonetaryComponent unitPriceComponent;

        private MonetaryComponent totalPriceComponent;

        private CodeableConcept overrideReason;

        private List<CodeableReference> service;

        private List<CodeableReference> product;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setDefinitionUri(List<String> definitionUri) {
            super.setDefinitionUri(definitionUri);
            return this;
        }

        @Override
        public R5 setDefinitionCanonical(List<String> definitionCanonical) {
            super.setDefinitionCanonical(definitionCanonical);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setOccurrenceDateTime(OffsetDateTime occurrenceDateTime) {
            super.setOccurrenceDateTime(occurrenceDateTime);
            return this;
        }

        @Override
        public R5 setOccurrencePeriod(Period occurrencePeriod) {
            super.setOccurrencePeriod(occurrencePeriod);
            return this;
        }

        @Override
        public R5 setOccurrenceTiming(Timing occurrenceTiming) {
            super.setOccurrenceTiming(occurrenceTiming);
            return this;
        }

        @Override
        public R5 setPerformer(List<Performer> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R5 setPerformingOrganization(Reference performingOrganization) {
            super.setPerformingOrganization(performingOrganization);
            return this;
        }

        @Override
        public R5 setRequestingOrganization(Reference requestingOrganization) {
            super.setRequestingOrganization(requestingOrganization);
            return this;
        }

        @Override
        public R5 setCostCenter(Reference costCenter) {
            super.setCostCenter(costCenter);
            return this;
        }

        @Override
        public R5 setQuantity(Quantity quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R5 setBodysite(List<CodeableConcept> bodysite) {
            super.setBodysite(bodysite);
            return this;
        }

        @Override
        public R5 setEnterer(Reference enterer) {
            super.setEnterer(enterer);
            return this;
        }

        @Override
        public R5 setEnteredDate(OffsetDateTime enteredDate) {
            super.setEnteredDate(enteredDate);
            return this;
        }

        @Override
        public R5 setReason(List<CodeableConcept> reason) {
            super.setReason(reason);
            return this;
        }

        @Override
        public R5 setAccount(List<Reference> account) {
            super.setAccount(account);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
            return this;
        }
    }
}
