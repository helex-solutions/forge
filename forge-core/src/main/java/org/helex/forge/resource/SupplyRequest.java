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
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SupplyRequest")
public abstract class SupplyRequest extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private CodeableConcept category;

    private String priority;

    private Quantity quantity;

    private List<Parameter> parameter;

    private OffsetDateTime occurrenceDateTime;

    private Period occurrencePeriod;

    private Timing occurrenceTiming;

    private OffsetDateTime authoredOn;

    private Reference requester;

    private List<Reference> supplier;

    private Reference deliverFrom;

    private Reference deliverTo;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Parameter extends BackboneElement {
        private CodeableConcept code;

        private CodeableConcept valueCodeableConcept;

        private Quantity valueQuantity;

        private Range valueRange;

        private Boolean valueBoolean;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SupplyRequest", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "category",
        "priority",
        "itemCodeableConcept",
        "itemReference",
        "quantity",
        "parameter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "authoredOn",
        "requester",
        "supplier",
        "reasonCode",
        "reasonReference",
        "deliverFrom",
        "deliverTo"
    })
    public static class R4 extends SupplyRequest {
        private CodeableConcept itemCodeableConcept;

        private Reference itemReference;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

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
        public R4 setCategory(CodeableConcept category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setPriority(String priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R4 setQuantity(Quantity quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R4 setParameter(List<Parameter> parameter) {
            super.setParameter(parameter);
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
        public R4 setAuthoredOn(OffsetDateTime authoredOn) {
            super.setAuthoredOn(authoredOn);
            return this;
        }

        @Override
        public R4 setRequester(Reference requester) {
            super.setRequester(requester);
            return this;
        }

        @Override
        public R4 setSupplier(List<Reference> supplier) {
            super.setSupplier(supplier);
            return this;
        }

        @Override
        public R4 setDeliverFrom(Reference deliverFrom) {
            super.setDeliverFrom(deliverFrom);
            return this;
        }

        @Override
        public R4 setDeliverTo(Reference deliverTo) {
            super.setDeliverTo(deliverTo);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SupplyRequest", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "basedOn",
        "category",
        "priority",
        "deliverFor",
        "item",
        "quantity",
        "parameter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "authoredOn",
        "requester",
        "supplier",
        "reason",
        "deliverFrom",
        "deliverTo"
    })
    public static class R5 extends SupplyRequest {
        private List<Reference> basedOn;

        private Reference deliverFor;

        private CodeableReference item;

        private List<CodeableReference> reason;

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
        public R5 setCategory(CodeableConcept category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setPriority(String priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R5 setQuantity(Quantity quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R5 setParameter(List<Parameter> parameter) {
            super.setParameter(parameter);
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
        public R5 setAuthoredOn(OffsetDateTime authoredOn) {
            super.setAuthoredOn(authoredOn);
            return this;
        }

        @Override
        public R5 setRequester(Reference requester) {
            super.setRequester(requester);
            return this;
        }

        @Override
        public R5 setSupplier(List<Reference> supplier) {
            super.setSupplier(supplier);
            return this;
        }

        @Override
        public R5 setDeliverFrom(Reference deliverFrom) {
            super.setDeliverFrom(deliverFrom);
            return this;
        }

        @Override
        public R5 setDeliverTo(Reference deliverTo) {
            super.setDeliverTo(deliverTo);
            return this;
        }
    }
}
