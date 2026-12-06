package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CommunicationRequest")
public abstract class CommunicationRequest extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private List<Reference> replaces;

    private Identifier groupIdentifier;

    private String status;

    private CodeableConcept statusReason;

    private List<CodeableConcept> category;

    private String priority;

    private Boolean doNotPerform;

    private List<CodeableConcept> medium;

    private Reference subject;

    private List<Reference> about;

    private Reference encounter;

    private OffsetDateTime occurrenceDateTime;

    private Period occurrencePeriod;

    private OffsetDateTime authoredOn;

    private Reference requester;

    private List<Reference> recipient;

    private List<Annotation> note;

    public abstract List<? extends Payload> getPayload();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Payload extends BackboneElement {
        private Attachment contentAttachment;

        private Reference contentReference;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CommunicationRequest", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "replaces",
        "groupIdentifier",
        "status",
        "statusReason",
        "category",
        "priority",
        "doNotPerform",
        "medium",
        "subject",
        "about",
        "encounter",
        "payload",
        "occurrenceDateTime",
        "occurrencePeriod",
        "authoredOn",
        "requester",
        "recipient",
        "sender",
        "reasonCode",
        "reasonReference",
        "note"
    })
    public static class R4 extends CommunicationRequest {
        private List<Payload> payload;

        private Reference sender;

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
        public R4 setReplaces(List<Reference> replaces) {
            super.setReplaces(replaces);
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
        public R4 setStatusReason(CodeableConcept statusReason) {
            super.setStatusReason(statusReason);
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
        public R4 setMedium(List<CodeableConcept> medium) {
            super.setMedium(medium);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setAbout(List<Reference> about) {
            super.setAbout(about);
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
        public R4 setRecipient(List<Reference> recipient) {
            super.setRecipient(recipient);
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
        @ElementOrder({"contentString", "contentAttachment", "contentReference"})
        public static class Payload extends CommunicationRequest.Payload {
            private String contentString;

            @Override
            public Payload setContentAttachment(Attachment contentAttachment) {
                super.setContentAttachment(contentAttachment);
                return this;
            }

            @Override
            public Payload setContentReference(Reference contentReference) {
                super.setContentReference(contentReference);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CommunicationRequest", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "basedOn",
        "replaces",
        "groupIdentifier",
        "status",
        "statusReason",
        "intent",
        "category",
        "priority",
        "doNotPerform",
        "medium",
        "subject",
        "about",
        "encounter",
        "payload",
        "occurrenceDateTime",
        "occurrencePeriod",
        "authoredOn",
        "requester",
        "recipient",
        "informationProvider",
        "reason",
        "note"
    })
    public static class R5 extends CommunicationRequest {
        private String intent;

        private List<Payload> payload;

        private List<Reference> informationProvider;

        private List<CodeableReference> reason;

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
        public R5 setStatusReason(CodeableConcept statusReason) {
            super.setStatusReason(statusReason);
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
        public R5 setMedium(List<CodeableConcept> medium) {
            super.setMedium(medium);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setAbout(List<Reference> about) {
            super.setAbout(about);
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
        public R5 setRecipient(List<Reference> recipient) {
            super.setRecipient(recipient);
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
        @ElementOrder({"contentAttachment", "contentReference", "contentCodeableConcept"})
        public static class Payload extends CommunicationRequest.Payload {
            private CodeableConcept contentCodeableConcept;

            @Override
            public Payload setContentAttachment(Attachment contentAttachment) {
                super.setContentAttachment(contentAttachment);
                return this;
            }

            @Override
            public Payload setContentReference(Reference contentReference) {
                super.setContentReference(contentReference);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CommunicationRequest", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "replaces",
        "groupIdentifier",
        "status",
        "statusReason",
        "intent",
        "category",
        "priority",
        "doNotPerform",
        "medium",
        "subject",
        "about",
        "encounter",
        "payload",
        "occurrenceDateTime",
        "occurrencePeriod",
        "authoredOn",
        "requester",
        "recipient",
        "informationProvider",
        "reason",
        "note"
    })
    public static class R6 extends CommunicationRequest {
        private String intent;

        private List<Payload> payload;

        private List<Reference> informationProvider;

        private List<CodeableReference> reason;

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
        public R6 setStatusReason(CodeableConcept statusReason) {
            super.setStatusReason(statusReason);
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
        public R6 setMedium(List<CodeableConcept> medium) {
            super.setMedium(medium);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setAbout(List<Reference> about) {
            super.setAbout(about);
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
        public R6 setRecipient(List<Reference> recipient) {
            super.setRecipient(recipient);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"contentAttachment", "contentReference", "contentCodeableConcept", "contentString"})
        public static class Payload extends CommunicationRequest.Payload {
            private CodeableConcept contentCodeableConcept;

            private String contentString;

            @Override
            public Payload setContentAttachment(Attachment contentAttachment) {
                super.setContentAttachment(contentAttachment);
                return this;
            }

            @Override
            public Payload setContentReference(Reference contentReference) {
                super.setContentReference(contentReference);
                return this;
            }
        }
    }
}
