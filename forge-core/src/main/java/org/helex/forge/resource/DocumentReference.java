package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR DocumentReference — metadata about a document (a PDF, a CDA, a scanned image, a FHIR
 * document Bundle, …) so it can be found: what it is, about whom, who wrote and attested it, the
 * care context, and one {@link Content} entry per format the document is available in.
 *
 * <p>Hand-written in FHIR <b>R5</b> shape, one class, no R4 variant: {@code version}, {@code
 * basedOn}, {@code modality}, {@code attester} and {@code content.profile} are new; the R4 {@code
 * context} backbone is flattened onto the resource ({@code context} references, {@code event},
 * {@code bodySite}, {@code facilityType}, {@code practiceSetting}, {@code period}); {@code
 * masterIdentifier} and {@code authenticator} are gone; {@code relatesTo.code} is a {@link
 * CodeableConcept} and {@code content.profile.value[x]} is one field per slot. R4 wire output is an
 * edge conversion in the consumer, not a second model.
 *
 * <p>Validation ({@link Validatable}): {@code docRef-1} ({@code facilityType} only when no {@code
 * context} is an Encounter) and {@code docRef-2} (the same for {@code practiceSetting}). The R5
 * expressions use {@code resolve()}; Forge cannot dereference, so a context reference counts as an
 * Encounter when its {@code type} says so or its {@code reference} points at {@code Encounter/…}.
 * {@code content.profile} checks its {@code value[x]} choice.
 *
 * <p>See https://hl7.org/fhir/R5/documentreference.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DocumentReference")
public abstract class DocumentReference extends DomainResource {

    private List<Identifier> identifier;

    /** current | superseded | entered-in-error (1..1). */
    private String status;

    /** registered | partial | preliminary | final | amended | corrected | appended | cancelled | entered-in-error | deprecated | unknown. */
    private String docStatus;

    private CodeableConcept type;

    private List<CodeableConcept> category;

    private Reference subject;

    /** When this document reference was created ({@code instant}). */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    private List<Reference> author;

    /** The {@code Organization} which maintains the document. */
    private Reference custodian;

    /** Markdown. */
    private String description;

    private List<CodeableConcept> securityLabel;

    public abstract List<? extends RelatesTo> getRelatesTo();

    /** 1..*. */
    public abstract List<? extends Content> getContent();

    /** {@code DocumentReference.relatesTo} — how this document relates to another {@code DocumentReference}. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class RelatesTo extends BackboneElement {

        /** The other {@code DocumentReference} (1..1). */
        private Reference target;
    }

    /** {@code DocumentReference.content} — the document in one format, with the profiles it conforms to. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Content extends BackboneElement {
        /** 1..1. */
        private Attachment attachment;
    }

    /** {@code Encounter/id}, absolute or relative, optionally versioned. */
    private static final Pattern ENCOUNTER_REFERENCE = Pattern.compile("(^|/)Encounter/[^/]+(/_history/[^/]+)?$");

    public DocumentReference addIdentifier(Identifier i) {
        this.identifier = Lists.add(this.identifier, i);
        return this;
    }

    public DocumentReference addCategory(CodeableConcept c) {
        this.category = Lists.add(this.category, c);
        return this;
    }

    public DocumentReference addAuthor(Reference r) {
        this.author = Lists.add(this.author, r);
        return this;
    }

    public DocumentReference addSecurityLabel(CodeableConcept c) {
        this.securityLabel = Lists.add(this.securityLabel, c);
        return this;
    }

    private static boolean isEncounter(Reference r) {
        if (r == null) {
            return false;
        }
        if ("Encounter".equals(r.getType())) {
            return true;
        }
        return r.getReference() != null
                && ENCOUNTER_REFERENCE.matcher(r.getReference()).find();
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DocumentReference", fhirVersion = "4.0.1")
    @ElementOrder({
        "masterIdentifier",
        "identifier",
        "status",
        "docStatus",
        "type",
        "category",
        "subject",
        "date",
        "author",
        "authenticator",
        "custodian",
        "relatesTo",
        "description",
        "securityLabel",
        "content",
        "context"
    })
    public static class R4 extends DocumentReference {
        private Identifier masterIdentifier;

        private Reference authenticator;

        private List<RelatesTo> relatesTo;

        private List<Content> content;

        private Context context;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "target"})
        public static class RelatesTo extends DocumentReference.RelatesTo {
            private String code;

            @Override
            public RelatesTo setTarget(Reference target) {
                super.setTarget(target);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"attachment", "format"})
        public static class Content extends DocumentReference.Content {
            private Coding format;

            @Override
            public Content setAttachment(Attachment attachment) {
                super.setAttachment(attachment);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Context extends BackboneElement {
            private List<Reference> encounter;

            private List<CodeableConcept> event;

            private Period period;

            private CodeableConcept facilityType;

            private CodeableConcept practiceSetting;

            private Reference sourcePatientInfo;

            private List<Reference> related;
        }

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
        public R4 setDocStatus(String docStatus) {
            super.setDocStatus(docStatus);
            return this;
        }

        @Override
        public R4 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R4 setAuthor(List<Reference> author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R4 setCustodian(Reference custodian) {
            super.setCustodian(custodian);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setSecurityLabel(List<CodeableConcept> securityLabel) {
            super.setSecurityLabel(securityLabel);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addIdentifier(Identifier i) {
            super.addIdentifier(i);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addCategory(CodeableConcept c) {
            super.addCategory(c);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addAuthor(Reference r) {
            super.addAuthor(r);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addSecurityLabel(CodeableConcept c) {
            super.addSecurityLabel(c);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DocumentReference", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "version",
        "basedOn",
        "status",
        "docStatus",
        "modality",
        "type",
        "category",
        "subject",
        "context",
        "event",
        "bodySite",
        "facilityType",
        "practiceSetting",
        "period",
        "date",
        "author",
        "attester",
        "custodian",
        "relatesTo",
        "description",
        "securityLabel",
        "content"
    })
    public static class R5 extends DocumentReference implements Validatable {

        private String version;

        private List<Reference> basedOn;

        /** Imaging modality used. */
        private List<CodeableConcept> modality;

        /** The {@code Appointment}, {@code Encounter} or {@code EpisodeOfCare} the document relates to. */
        private List<Reference> context;

        /** Main clinical acts documented. */
        private List<CodeableReference> event;

        private List<CodeableReference> bodySite;

        /** Kind of facility where the patient was seen; not with an Encounter context (docRef-1). */
        private CodeableConcept facilityType;

        /** Clinical specialty of the practice; not with an Encounter context (docRef-2). */
        private CodeableConcept practiceSetting;

        /** Time of service that is being documented. */
        private Period period;

        private List<Attester> attester;

        private List<RelatesTo> relatesTo;

        /** 1..*. */
        private List<Content> content;

        /** {@code DocumentReference.attester} — who attested the document, in what capacity, when. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Attester extends BackboneElement {
            /** A {@code composition-attestation-mode} code: personal | professional | legal | official (1..1). */
            private CodeableConcept mode;

            @JsonFormat(shape = JsonFormat.Shape.STRING)
            private OffsetDateTime time;

            private Reference party;
        }

        /** {@code DocumentReference.relatesTo} — how this document relates to another {@code DocumentReference}. */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "target"})
        public static class RelatesTo extends DocumentReference.RelatesTo {
            /** A {@code document-relationship-type} code: replaces | transforms | signs | appends | … (1..1). */
            private CodeableConcept code;

            @Override
            public RelatesTo setTarget(Reference target) {
                super.setTarget(target);
                return this;
            }
        }

        /** {@code DocumentReference.content} — the document in one format, with the profiles it conforms to. */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"attachment", "profile"})
        public static class Content extends DocumentReference.Content {

            private List<Profile> profile;

            /**
             * {@code DocumentReference.content.profile} — a format / content rule the document conforms
             * to; {@code value[x]} one field per slot.
             */
            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Profile extends BackboneElement implements Validatable {
                private Coding valueCoding;

                private String valueUri;

                private String valueCanonical;

                @Override
                public List<ValidationError> validate(TerminologyClient tc) {
                    List<ValidationError> errors = new ArrayList<>();
                    int values = 0;
                    if (valueCoding != null) {
                        values++;
                    }
                    if (valueUri != null) {
                        values++;
                    }
                    if (valueCanonical != null) {
                        values++;
                    }
                    if (values != 1) {
                        errors.add(
                                new ValidationError(
                                        "value",
                                        "value-choice",
                                        "DocumentReference.content.profile must carry exactly one of valueCoding, valueUri or valueCanonical"));
                    }
                    return errors;
                }
            }

            @Override
            public Content setAttachment(Attachment attachment) {
                super.setAttachment(attachment);
                return this;
            }

            public Content addProfile(Profile p) {
                this.profile = Lists.add(this.profile, p);
                return this;
            }
        }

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
        public R5 setDocStatus(String docStatus) {
            super.setDocStatus(docStatus);
            return this;
        }

        @Override
        public R5 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R5 setAuthor(List<Reference> author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R5 setCustodian(Reference custodian) {
            super.setCustodian(custodian);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setSecurityLabel(List<CodeableConcept> securityLabel) {
            super.setSecurityLabel(securityLabel);
            return this;
        }

        public R5 addAttester(Attester a) {
            this.attester = Lists.add(this.attester, a);
            return this;
        }

        public R5 addBasedOn(Reference r) {
            this.basedOn = Lists.add(this.basedOn, r);
            return this;
        }

        public R5 addModality(CodeableConcept c) {
            this.modality = Lists.add(this.modality, c);
            return this;
        }

        public R5 addContext(Reference r) {
            this.context = Lists.add(this.context, r);
            return this;
        }

        public R5 addEvent(CodeableReference e) {
            this.event = Lists.add(this.event, e);
            return this;
        }

        public R5 addBodySite(CodeableReference b) {
            this.bodySite = Lists.add(this.bodySite, b);
            return this;
        }

        public R5 addRelatesTo(RelatesTo r) {
            this.relatesTo = Lists.add(this.relatesTo, r);
            return this;
        }

        public R5 addContent(Content c) {
            this.content = Lists.add(this.content, c);
            return this;
        }

        @Override
        public List<ValidationError> validate(TerminologyClient tc) {
            List<ValidationError> errors = new ArrayList<>();
            boolean encounterContext = context != null && context.stream().anyMatch(DocumentReference::isEncounter);
            if (facilityType != null && encounterContext) {
                errors.add(new ValidationError(
                        "facilityType",
                        "docRef-1",
                        "facilityType SHALL only be present if context is not an encounter"));
            }
            if (practiceSetting != null && encounterContext) {
                errors.add(new ValidationError(
                        "practiceSetting",
                        "docRef-2",
                        "practiceSetting SHALL only be present if context is not an encounter"));
            }
            return errors;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addIdentifier(Identifier i) {
            super.addIdentifier(i);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addCategory(CodeableConcept c) {
            super.addCategory(c);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addAuthor(Reference r) {
            super.addAuthor(r);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addSecurityLabel(CodeableConcept c) {
            super.addSecurityLabel(c);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DocumentReference", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "version",
        "basedOn",
        "status",
        "docStatus",
        "modality",
        "type",
        "category",
        "subject",
        "context",
        "event",
        "related",
        "bodyStructure",
        "facilityType",
        "practiceSetting",
        "period",
        "date",
        "author",
        "attester",
        "custodian",
        "relatesTo",
        "description",
        "securityLabel",
        "content"
    })
    public static class R6 extends DocumentReference {
        private String version;

        private List<Reference> basedOn;

        private List<CodeableConcept> modality;

        private List<Reference> context;

        private List<CodeableReference> event;

        private List<Related> related;

        private List<CodeableReference> bodyStructure;

        private CodeableConcept facilityType;

        private CodeableConcept practiceSetting;

        private Period period;

        private List<Attester> attester;

        private List<RelatesTo> relatesTo;

        private List<Content> content;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Related extends BackboneElement {
            private CodeableConcept code;

            private Reference target;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Attester extends BackboneElement {
            private CodeableConcept mode;

            private OffsetDateTime time;

            private Reference party;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "target"})
        public static class RelatesTo extends DocumentReference.RelatesTo {
            private CodeableConcept code;

            @Override
            public RelatesTo setTarget(Reference target) {
                super.setTarget(target);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"attachment", "profile"})
        public static class Content extends DocumentReference.Content {
            private List<Profile> profile;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Profile extends BackboneElement {
                private Coding valueCoding;

                private String valueUri;

                private String valueCanonical;
            }

            @Override
            public Content setAttachment(Attachment attachment) {
                super.setAttachment(attachment);
                return this;
            }
        }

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
        public R6 setDocStatus(String docStatus) {
            super.setDocStatus(docStatus);
            return this;
        }

        @Override
        public R6 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R6 setAuthor(List<Reference> author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R6 setCustodian(Reference custodian) {
            super.setCustodian(custodian);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setSecurityLabel(List<CodeableConcept> securityLabel) {
            super.setSecurityLabel(securityLabel);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addIdentifier(Identifier i) {
            super.addIdentifier(i);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addCategory(CodeableConcept c) {
            super.addCategory(c);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addAuthor(Reference r) {
            super.addAuthor(r);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addSecurityLabel(CodeableConcept c) {
            super.addSecurityLabel(c);
            return this;
        }
    }
}
