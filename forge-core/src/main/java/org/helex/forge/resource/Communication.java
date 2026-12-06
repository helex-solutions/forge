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
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Communication")
public abstract class Communication extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private List<Reference> partOf;

    private List<Reference> inResponseTo;

    private String status;

    private CodeableConcept statusReason;

    private List<CodeableConcept> category;

    private String priority;

    private List<CodeableConcept> medium;

    private Reference subject;

    private CodeableConcept topic;

    private List<Reference> about;

    private Reference encounter;

    private OffsetDateTime sent;

    private OffsetDateTime received;

    private List<Reference> recipient;

    private Reference sender;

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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Communication", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "partOf",
        "inResponseTo",
        "status",
        "statusReason",
        "category",
        "priority",
        "medium",
        "subject",
        "topic",
        "about",
        "encounter",
        "sent",
        "received",
        "recipient",
        "sender",
        "reasonCode",
        "reasonReference",
        "payload",
        "note"
    })
    public static class R4 extends Communication {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private List<Payload> payload;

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
        public R4 setInResponseTo(List<Reference> inResponseTo) {
            super.setInResponseTo(inResponseTo);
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
        public R4 setTopic(CodeableConcept topic) {
            super.setTopic(topic);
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
        public R4 setSent(OffsetDateTime sent) {
            super.setSent(sent);
            return this;
        }

        @Override
        public R4 setReceived(OffsetDateTime received) {
            super.setReceived(received);
            return this;
        }

        @Override
        public R4 setRecipient(List<Reference> recipient) {
            super.setRecipient(recipient);
            return this;
        }

        @Override
        public R4 setSender(Reference sender) {
            super.setSender(sender);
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
        public static class Payload extends Communication.Payload {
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Communication", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "partOf",
        "inResponseTo",
        "status",
        "statusReason",
        "category",
        "priority",
        "medium",
        "subject",
        "topic",
        "about",
        "encounter",
        "sent",
        "received",
        "recipient",
        "sender",
        "reason",
        "payload",
        "note"
    })
    public static class R5 extends Communication {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private List<CodeableReference> reason;

        private List<Payload> payload;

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
        public R5 setInResponseTo(List<Reference> inResponseTo) {
            super.setInResponseTo(inResponseTo);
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
        public R5 setTopic(CodeableConcept topic) {
            super.setTopic(topic);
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
        public R5 setSent(OffsetDateTime sent) {
            super.setSent(sent);
            return this;
        }

        @Override
        public R5 setReceived(OffsetDateTime received) {
            super.setReceived(received);
            return this;
        }

        @Override
        public R5 setRecipient(List<Reference> recipient) {
            super.setRecipient(recipient);
            return this;
        }

        @Override
        public R5 setSender(Reference sender) {
            super.setSender(sender);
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
        public static class Payload extends Communication.Payload {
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Communication", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "inResponseTo",
        "status",
        "statusReason",
        "category",
        "priority",
        "medium",
        "subject",
        "topic",
        "about",
        "encounter",
        "sent",
        "received",
        "recipient",
        "sender",
        "reason",
        "payload",
        "note"
    })
    public static class R6 extends Communication {
        private List<CodeableReference> reason;

        private List<Payload> payload;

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
        public R6 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R6 setInResponseTo(List<Reference> inResponseTo) {
            super.setInResponseTo(inResponseTo);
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
        public R6 setTopic(CodeableConcept topic) {
            super.setTopic(topic);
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
        public R6 setSent(OffsetDateTime sent) {
            super.setSent(sent);
            return this;
        }

        @Override
        public R6 setReceived(OffsetDateTime received) {
            super.setReceived(received);
            return this;
        }

        @Override
        public R6 setRecipient(List<Reference> recipient) {
            super.setRecipient(recipient);
            return this;
        }

        @Override
        public R6 setSender(Reference sender) {
            super.setSender(sender);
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
        public static class Payload extends Communication.Payload {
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
