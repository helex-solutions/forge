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
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ServiceRequest")
public abstract class ServiceRequest extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private List<Reference> replaces;

    private Identifier requisition;

    private String status;

    private String intent;

    private List<CodeableConcept> category;

    private String priority;

    private Boolean doNotPerform;

    private Quantity quantityQuantity;

    private Ratio quantityRatio;

    private Range quantityRange;

    private Reference subject;

    private Reference encounter;

    private OffsetDateTime occurrenceDateTime;

    private Period occurrencePeriod;

    private Timing occurrenceTiming;

    private OffsetDateTime authoredOn;

    private Reference requester;

    private CodeableConcept performerType;

    private List<Reference> performer;

    private List<Reference> insurance;

    private List<Annotation> note;

    private List<Reference> relevantHistory;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ServiceRequest", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "replaces",
        "requisition",
        "status",
        "intent",
        "category",
        "priority",
        "doNotPerform",
        "code",
        "orderDetail",
        "quantityQuantity",
        "quantityRatio",
        "quantityRange",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "asNeededBoolean",
        "asNeededCodeableConcept",
        "authoredOn",
        "requester",
        "performerType",
        "performer",
        "locationCode",
        "locationReference",
        "reasonCode",
        "reasonReference",
        "insurance",
        "supportingInfo",
        "specimen",
        "bodySite",
        "note",
        "patientInstruction",
        "relevantHistory"
    })
    public static class R4 extends ServiceRequest {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private CodeableConcept code;

        private List<CodeableConcept> orderDetail;

        private Boolean asNeededBoolean;

        private CodeableConcept asNeededCodeableConcept;

        private List<CodeableConcept> locationCode;

        private List<Reference> locationReference;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private List<Reference> supportingInfo;

        private List<Reference> specimen;

        private List<CodeableConcept> bodySite;

        private String patientInstruction;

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
        public R4 setReplaces(List<Reference> replaces) {
            super.setReplaces(replaces);
            return this;
        }

        @Override
        public R4 setRequisition(Identifier requisition) {
            super.setRequisition(requisition);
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
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setPriority(String priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R4 setDoNotPerform(Boolean doNotPerform) {
            super.setDoNotPerform(doNotPerform);
            return this;
        }

        @Override
        public R4 setQuantityQuantity(Quantity quantityQuantity) {
            super.setQuantityQuantity(quantityQuantity);
            return this;
        }

        @Override
        public R4 setQuantityRatio(Ratio quantityRatio) {
            super.setQuantityRatio(quantityRatio);
            return this;
        }

        @Override
        public R4 setQuantityRange(Range quantityRange) {
            super.setQuantityRange(quantityRange);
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
        public R4 setPerformerType(CodeableConcept performerType) {
            super.setPerformerType(performerType);
            return this;
        }

        @Override
        public R4 setPerformer(List<Reference> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R4 setInsurance(List<Reference> insurance) {
            super.setInsurance(insurance);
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ServiceRequest", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "replaces",
        "requisition",
        "status",
        "intent",
        "category",
        "priority",
        "doNotPerform",
        "code",
        "orderDetail",
        "quantityQuantity",
        "quantityRatio",
        "quantityRange",
        "subject",
        "focus",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "asNeededBoolean",
        "asNeededCodeableConcept",
        "authoredOn",
        "requester",
        "performerType",
        "performer",
        "location",
        "reason",
        "insurance",
        "supportingInfo",
        "specimen",
        "bodySite",
        "bodyStructure",
        "note",
        "patientInstruction",
        "relevantHistory"
    })
    public static class R5 extends ServiceRequest {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private CodeableReference code;

        private List<OrderDetail> orderDetail;

        private List<Reference> focus;

        private Boolean asNeededBoolean;

        private CodeableConcept asNeededCodeableConcept;

        private List<CodeableReference> location;

        private List<CodeableReference> reason;

        private List<CodeableReference> supportingInfo;

        private List<Reference> specimen;

        private List<CodeableConcept> bodySite;

        private Reference bodyStructure;

        private List<PatientInstruction> patientInstruction;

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
        public R5 setReplaces(List<Reference> replaces) {
            super.setReplaces(replaces);
            return this;
        }

        @Override
        public R5 setRequisition(Identifier requisition) {
            super.setRequisition(requisition);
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
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setPriority(String priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R5 setDoNotPerform(Boolean doNotPerform) {
            super.setDoNotPerform(doNotPerform);
            return this;
        }

        @Override
        public R5 setQuantityQuantity(Quantity quantityQuantity) {
            super.setQuantityQuantity(quantityQuantity);
            return this;
        }

        @Override
        public R5 setQuantityRatio(Ratio quantityRatio) {
            super.setQuantityRatio(quantityRatio);
            return this;
        }

        @Override
        public R5 setQuantityRange(Range quantityRange) {
            super.setQuantityRange(quantityRange);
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
        public R5 setPerformerType(CodeableConcept performerType) {
            super.setPerformerType(performerType);
            return this;
        }

        @Override
        public R5 setPerformer(List<Reference> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R5 setInsurance(List<Reference> insurance) {
            super.setInsurance(insurance);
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

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class OrderDetail extends BackboneElement {
            private CodeableReference parameterFocus;

            private List<Parameter> parameter;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Parameter extends BackboneElement {
                private CodeableConcept code;

                private Quantity valueQuantity;

                private Ratio valueRatio;

                private Range valueRange;

                private Boolean valueBoolean;

                private CodeableConcept valueCodeableConcept;

                private String valueString;

                private Period valuePeriod;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class PatientInstruction extends BackboneElement {
            private String instructionMarkdown;

            private Reference instructionReference;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ServiceRequest", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "replaces",
        "requisition",
        "status",
        "statusReason",
        "intent",
        "category",
        "priority",
        "doNotPerform",
        "code",
        "orderDetail",
        "quantityQuantity",
        "quantityRatio",
        "quantityRange",
        "subject",
        "focus",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "asNeeded",
        "asNeededFor",
        "authoredOn",
        "requester",
        "performerType",
        "performer",
        "location",
        "reason",
        "insurance",
        "supportingInfo",
        "bodyStructure",
        "note",
        "patientInstruction",
        "relevantHistory"
    })
    public static class R6 extends ServiceRequest {
        private List<CodeableConcept> statusReason;

        private CodeableReference code;

        private List<OrderDetail> orderDetail;

        private List<Reference> focus;

        private Boolean asNeeded;

        private List<CodeableConcept> asNeededFor;

        private List<CodeableReference> location;

        private List<CodeableReference> reason;

        private List<CodeableReference> supportingInfo;

        private List<CodeableReference> bodyStructure;

        private List<PatientInstruction> patientInstruction;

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
        public R6 setReplaces(List<Reference> replaces) {
            super.setReplaces(replaces);
            return this;
        }

        @Override
        public R6 setRequisition(Identifier requisition) {
            super.setRequisition(requisition);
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
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setPriority(String priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R6 setDoNotPerform(Boolean doNotPerform) {
            super.setDoNotPerform(doNotPerform);
            return this;
        }

        @Override
        public R6 setQuantityQuantity(Quantity quantityQuantity) {
            super.setQuantityQuantity(quantityQuantity);
            return this;
        }

        @Override
        public R6 setQuantityRatio(Ratio quantityRatio) {
            super.setQuantityRatio(quantityRatio);
            return this;
        }

        @Override
        public R6 setQuantityRange(Range quantityRange) {
            super.setQuantityRange(quantityRange);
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
        public R6 setPerformerType(CodeableConcept performerType) {
            super.setPerformerType(performerType);
            return this;
        }

        @Override
        public R6 setPerformer(List<Reference> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R6 setInsurance(List<Reference> insurance) {
            super.setInsurance(insurance);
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

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class OrderDetail extends BackboneElement {
            private CodeableConcept parameterFocusCodeableConcept;

            private Reference parameterFocusReference;

            private String parameterFocusCanonical;

            private List<Parameter> parameter;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Parameter extends BackboneElement {
                private CodeableConcept code;

                private Quantity valueQuantity;

                private Ratio valueRatio;

                private Range valueRange;

                private Boolean valueBoolean;

                private CodeableConcept valueCodeableConcept;

                private String valueString;

                private Period valuePeriod;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class PatientInstruction extends BackboneElement {
            private String instructionMarkdown;

            private Reference instructionReference;
        }
    }
}
