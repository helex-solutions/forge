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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceRequest")
public abstract class DeviceRequest extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private Identifier groupIdentifier;

    private String status;

    private String intent;

    private String priority;

    private List<Parameter> parameter;

    private Reference subject;

    private Reference encounter;

    private OffsetDateTime occurrenceDateTime;

    private Period occurrencePeriod;

    private Timing occurrenceTiming;

    private OffsetDateTime authoredOn;

    private Reference requester;

    private List<Reference> insurance;

    private List<Reference> supportingInfo;

    private List<Annotation> note;

    private List<Reference> relevantHistory;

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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceRequest", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "priorRequest",
        "groupIdentifier",
        "status",
        "intent",
        "priority",
        "codeReference",
        "codeCodeableConcept",
        "parameter",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "authoredOn",
        "requester",
        "performerType",
        "performer",
        "reasonCode",
        "reasonReference",
        "insurance",
        "supportingInfo",
        "note",
        "relevantHistory"
    })
    public static class R4 extends DeviceRequest {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private List<Reference> priorRequest;

        private Reference codeReference;

        private CodeableConcept codeCodeableConcept;

        private CodeableConcept performerType;

        private Reference performer;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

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
        public R4 setGroupIdentifier(Identifier groupIdentifier) {
            super.setGroupIdentifier(groupIdentifier);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setIntent(String intent) {
            super.setIntent(intent);
            return this;
        }

        @Override
        public R4 setPriority(String priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R4 setParameter(List<Parameter> parameter) {
            super.setParameter(parameter);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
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
        public R4 setInsurance(List<Reference> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R4 setSupportingInfo(List<Reference> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setRelevantHistory(List<Reference> relevantHistory) {
            super.setRelevantHistory(relevantHistory);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceRequest", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "replaces",
        "groupIdentifier",
        "status",
        "intent",
        "priority",
        "doNotPerform",
        "code",
        "quantity",
        "parameter",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "authoredOn",
        "requester",
        "performer",
        "reason",
        "asNeeded",
        "asNeededFor",
        "insurance",
        "supportingInfo",
        "note",
        "relevantHistory"
    })
    public static class R5 extends DeviceRequest {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private List<Reference> replaces;

        private Boolean doNotPerform;

        private CodeableReference code;

        private Integer quantity;

        private CodeableReference performer;

        private List<CodeableReference> reason;

        private Boolean asNeeded;

        private CodeableConcept asNeededFor;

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
        public R5 setGroupIdentifier(Identifier groupIdentifier) {
            super.setGroupIdentifier(groupIdentifier);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setIntent(String intent) {
            super.setIntent(intent);
            return this;
        }

        @Override
        public R5 setPriority(String priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R5 setParameter(List<Parameter> parameter) {
            super.setParameter(parameter);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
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
        public R5 setInsurance(List<Reference> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R5 setSupportingInfo(List<Reference> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setRelevantHistory(List<Reference> relevantHistory) {
            super.setRelevantHistory(relevantHistory);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceRequest", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "replaces",
        "groupIdentifier",
        "status",
        "intent",
        "priority",
        "doNotPerform",
        "productCodeableConcept",
        "productReference",
        "productCanonical",
        "quantity",
        "parameter",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "authoredOn",
        "requester",
        "performer",
        "location",
        "reason",
        "asNeeded",
        "asNeededFor",
        "insurance",
        "supportingInfo",
        "note",
        "relevantHistory"
    })
    public static class R6 extends DeviceRequest {
        private List<Reference> replaces;

        private Boolean doNotPerform;

        private CodeableConcept productCodeableConcept;

        private Reference productReference;

        private String productCanonical;

        private Integer quantity;

        private CodeableReference performer;

        private List<CodeableReference> location;

        private List<CodeableReference> reason;

        private Boolean asNeeded;

        private CodeableConcept asNeededFor;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R6 setGroupIdentifier(Identifier groupIdentifier) {
            super.setGroupIdentifier(groupIdentifier);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setIntent(String intent) {
            super.setIntent(intent);
            return this;
        }

        @Override
        public R6 setPriority(String priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R6 setParameter(List<Parameter> parameter) {
            super.setParameter(parameter);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R6 setOccurrenceDateTime(OffsetDateTime occurrenceDateTime) {
            super.setOccurrenceDateTime(occurrenceDateTime);
            return this;
        }

        @Override
        public R6 setOccurrencePeriod(Period occurrencePeriod) {
            super.setOccurrencePeriod(occurrencePeriod);
            return this;
        }

        @Override
        public R6 setOccurrenceTiming(Timing occurrenceTiming) {
            super.setOccurrenceTiming(occurrenceTiming);
            return this;
        }

        @Override
        public R6 setAuthoredOn(OffsetDateTime authoredOn) {
            super.setAuthoredOn(authoredOn);
            return this;
        }

        @Override
        public R6 setRequester(Reference requester) {
            super.setRequester(requester);
            return this;
        }

        @Override
        public R6 setInsurance(List<Reference> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R6 setSupportingInfo(List<Reference> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setRelevantHistory(List<Reference> relevantHistory) {
            super.setRelevantHistory(relevantHistory);
            return this;
        }
    }
}
