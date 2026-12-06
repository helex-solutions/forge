package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Identifier;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SupplyDelivery")
public abstract class SupplyDelivery extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private List<Reference> partOf;

    private String status;

    private Reference patient;

    private CodeableConcept type;

    private OffsetDateTime occurrenceDateTime;

    private Period occurrencePeriod;

    private Timing occurrenceTiming;

    private Reference supplier;

    private Reference destination;

    private List<Reference> receiver;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SupplyDelivery", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "status",
        "patient",
        "type",
        "suppliedItem",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "supplier",
        "destination",
        "receiver"
    })
    public static class R4 extends SupplyDelivery {
        private SuppliedItem suppliedItem;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R4 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R4 setType(CodeableConcept type) {
            super.setType(type);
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
        public R4 setSupplier(Reference supplier) {
            super.setSupplier(supplier);
            return this;
        }

        @Override
        public R4 setDestination(Reference destination) {
            super.setDestination(destination);
            return this;
        }

        @Override
        public R4 setReceiver(List<Reference> receiver) {
            super.setReceiver(receiver);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SuppliedItem extends BackboneElement {
            private Quantity quantity;

            private CodeableConcept itemCodeableConcept;

            private Reference itemReference;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SupplyDelivery", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "status",
        "patient",
        "type",
        "suppliedItem",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "supplier",
        "destination",
        "receiver"
    })
    public static class R5 extends SupplyDelivery {
        private List<SuppliedItem> suppliedItem;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R5 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R5 setType(CodeableConcept type) {
            super.setType(type);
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
        public R5 setSupplier(Reference supplier) {
            super.setSupplier(supplier);
            return this;
        }

        @Override
        public R5 setDestination(Reference destination) {
            super.setDestination(destination);
            return this;
        }

        @Override
        public R5 setReceiver(List<Reference> receiver) {
            super.setReceiver(receiver);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SuppliedItem extends BackboneElement {
            private Quantity quantity;

            private CodeableConcept itemCodeableConcept;

            private Reference itemReference;
        }
    }
}
