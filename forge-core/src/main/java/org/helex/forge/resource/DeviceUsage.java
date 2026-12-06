package org.helex.forge.resource;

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
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceUsage")
public abstract class DeviceUsage extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private String status;

    private List<Reference> derivedFrom;

    private Timing timingTiming;

    private Period timingPeriod;

    private OffsetDateTime timingDateTime;

    private List<Annotation> note;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceUseStatement", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "status",
        "subject",
        "derivedFrom",
        "timingTiming",
        "timingPeriod",
        "timingDateTime",
        "recordedOn",
        "source",
        "device",
        "reasonCode",
        "reasonReference",
        "bodySite",
        "note"
    })
    public static class R4 extends DeviceUsage {
        private Reference subject;

        private OffsetDateTime recordedOn;

        private Reference source;

        private Reference device;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private CodeableConcept bodySite;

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
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setDerivedFrom(List<Reference> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Override
        public R4 setTimingTiming(Timing timingTiming) {
            super.setTimingTiming(timingTiming);
            return this;
        }

        @Override
        public R4 setTimingPeriod(Period timingPeriod) {
            super.setTimingPeriod(timingPeriod);
            return this;
        }

        @Override
        public R4 setTimingDateTime(OffsetDateTime timingDateTime) {
            super.setTimingDateTime(timingDateTime);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceUsage", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "basedOn",
        "status",
        "category",
        "patient",
        "derivedFrom",
        "context",
        "timingTiming",
        "timingPeriod",
        "timingDateTime",
        "dateAsserted",
        "usageStatus",
        "usageReason",
        "adherence",
        "informationSource",
        "device",
        "reason",
        "bodySite",
        "note"
    })
    public static class R5 extends DeviceUsage {
        private List<CodeableConcept> category;

        private Reference patient;

        private Reference context;

        private OffsetDateTime dateAsserted;

        private CodeableConcept usageStatus;

        private List<CodeableConcept> usageReason;

        private Adherence adherence;

        private Reference informationSource;

        private CodeableReference device;

        private List<CodeableReference> reason;

        private CodeableReference bodySite;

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
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setDerivedFrom(List<Reference> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Override
        public R5 setTimingTiming(Timing timingTiming) {
            super.setTimingTiming(timingTiming);
            return this;
        }

        @Override
        public R5 setTimingPeriod(Period timingPeriod) {
            super.setTimingPeriod(timingPeriod);
            return this;
        }

        @Override
        public R5 setTimingDateTime(OffsetDateTime timingDateTime) {
            super.setTimingDateTime(timingDateTime);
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
        public static class Adherence extends BackboneElement {
            private CodeableConcept code;

            private List<CodeableConcept> reason;
        }
    }
}
