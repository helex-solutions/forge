package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Narrative;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR Composition — the header of a document: who wrote it, about whom, when, who attested it,
 * and the tree of {@link Section}s that give the document its structure. The sections carry
 * narrative and {@code entry} references; the resources themselves travel in the document Bundle.
 *
 * <p>Hand-written in FHIR <b>R5</b> shape, one class, no R4 variant: {@code url}, {@code version}
 * and {@code versionAlgorithm[x]} (one field per slot), {@code name}, {@code useContext} and {@code
 * note} are new, {@code identifier} and {@code subject} became lists, {@code attester.mode} is a
 * {@link CodeableConcept}, {@code relatesTo} is a {@link RelatedArtifact}, {@code event.detail} is
 * a {@link CodeableReference} (the R4 {@code event.code} folded into it) and {@code confidentiality}
 * is gone. R4 wire output is an edge conversion in the consumer, not a second model.
 *
 * <p>Companion factory {@link Compositions} builds a document with nested sections — the shape a
 * guideline document (recommendations, evidence) is served in.
 *
 * <p>Validation ({@link Validatable}): the {@code versionAlgorithm[x]} choice on the resource;
 * {@code cmp-1} (a section has text, entries or sub-sections) and {@code cmp-2} ({@code emptyReason}
 * only on a section without entries) on every {@link Section}.
 *
 * <p>See https://hl7.org/fhir/R5/composition.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Composition")
public abstract class Composition extends DomainResource {

    /** registered | partial | preliminary | final | amended | corrected | appended | cancelled | entered-in-error | deprecated | unknown (1..1). */
    private String status;

    /** Kind of composition, e.g. a LOINC document type (1..1). */
    private CodeableConcept type;

    private List<CodeableConcept> category;

    private Reference encounter;

    /** Composition editing time (1..1). */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    /** 1..*. */
    private List<Reference> author;

    /** Human readable name/title (1..1). */
    private String title;

    /** The {@code Organization} which maintains the composition. */
    private Reference custodian;

    public abstract List<? extends Attester> getAttester();

    public abstract List<? extends Event> getEvent();

    public abstract List<? extends Section> getSection();

    /** {@code Composition.attester} — who attested the composition, in what capacity, when. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Attester extends BackboneElement {

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime time;

        private Reference party;
    }

    /** {@code Composition.event} — the clinical service(s) being documented. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Event extends BackboneElement {
        private Period period;
    }

    /**
     * {@code Composition.section} — one section of the document; recursive through {@link
     * #section}. Validation: {@code cmp-1} and {@code cmp-2}.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Section extends BackboneElement {
        private String title;

        private CodeableConcept code;

        private List<Reference> author;

        private Reference focus;

        private Narrative text;

        /** A {@code list-order} code. */
        private CodeableConcept orderedBy;

        private List<Reference> entry;

        /** A {@code list-empty-reason} code; only on a section without entries (cmp-2). */
        private CodeableConcept emptyReason;

        public abstract List<? extends Section> getSection();

        public Section addAuthor(Reference r) {
            this.author = Lists.add(this.author, r);
            return this;
        }

        public Section addEntry(Reference r) {
            this.entry = Lists.add(this.entry, r);
            return this;
        }
    }

    public Composition addCategory(CodeableConcept c) {
        this.category = Lists.add(this.category, c);
        return this;
    }

    public Composition addAuthor(Reference r) {
        this.author = Lists.add(this.author, r);
        return this;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Composition", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "type",
        "category",
        "subject",
        "encounter",
        "date",
        "author",
        "title",
        "confidentiality",
        "attester",
        "custodian",
        "relatesTo",
        "event",
        "section"
    })
    public static class R4 extends Composition {
        private Identifier identifier;

        private Reference subject;

        private String confidentiality;

        private List<Attester> attester;

        private List<RelatesTo> relatesTo;

        private List<Event> event;

        private List<Section> section;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"mode", "time", "party"})
        public static class Attester extends Composition.Attester {
            private String mode;

            @Override
            public Attester setTime(OffsetDateTime time) {
                super.setTime(time);
                return this;
            }

            @Override
            public Attester setParty(Reference party) {
                super.setParty(party);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class RelatesTo extends BackboneElement {
            private String code;

            private Identifier targetIdentifier;

            private Reference targetReference;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "period", "detail"})
        public static class Event extends Composition.Event {
            private List<CodeableConcept> code;

            private List<Reference> detail;

            @Override
            public Event setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "title",
            "code",
            "author",
            "focus",
            "text",
            "mode",
            "orderedBy",
            "entry",
            "emptyReason",
            "section"
        })
        public static class Section extends Composition.Section {
            private String mode;

            private List<Section> section;

            @Override
            public Section setTitle(String title) {
                super.setTitle(title);
                return this;
            }

            @Override
            public Section setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Section setAuthor(List<Reference> author) {
                super.setAuthor(author);
                return this;
            }

            @Override
            public Section setFocus(Reference focus) {
                super.setFocus(focus);
                return this;
            }

            @Override
            public Section setText(Narrative text) {
                super.setText(text);
                return this;
            }

            @Override
            public Section setOrderedBy(CodeableConcept orderedBy) {
                super.setOrderedBy(orderedBy);
                return this;
            }

            @Override
            public Section setEntry(List<Reference> entry) {
                super.setEntry(entry);
                return this;
            }

            @Override
            public Section setEmptyReason(CodeableConcept emptyReason) {
                super.setEmptyReason(emptyReason);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Section addAuthor(Reference r) {
                super.addAuthor(r);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Section addEntry(Reference r) {
                super.addEntry(r);
                return this;
            }
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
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
        public R4 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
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
        public R4 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R4 setCustodian(Reference custodian) {
            super.setCustodian(custodian);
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
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Composition", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "status",
        "type",
        "category",
        "subject",
        "encounter",
        "date",
        "useContext",
        "author",
        "name",
        "title",
        "note",
        "attester",
        "custodian",
        "relatesTo",
        "event",
        "section"
    })
    public static class R5 extends Composition {

        private String url;

        private List<Identifier> identifier;

        private String version;

        /** Who and/or what the composition is about (0..*). */
        private List<Reference> subject;

        private List<UsageContext> useContext;

        private String name;

        private List<Annotation> note;

        private List<Attester> attester;

        private List<RelatedArtifact> relatesTo;

        private List<Event> event;

        private List<Section> section;

        /** {@code Composition.attester} — who attested the composition, in what capacity, when. */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"mode", "time", "party"})
        public static class Attester extends Composition.Attester {
            /** A {@code composition-attestation-mode} code: personal | professional | legal | official (1..1). */
            private CodeableConcept mode;

            @Override
            public Attester setTime(OffsetDateTime time) {
                super.setTime(time);
                return this;
            }

            @Override
            public Attester setParty(Reference party) {
                super.setParty(party);
                return this;
            }
        }

        /** {@code Composition.event} — the clinical service(s) being documented. */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"period", "detail"})
        public static class Event extends Composition.Event {

            private List<CodeableReference> detail;

            @Override
            public Event setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }

            public Event addDetail(CodeableReference d) {
                this.detail = Lists.add(this.detail, d);
                return this;
            }
        }

        /**
         * {@code Composition.section} — one section of the document; recursive through {@link
         * #section}. Validation: {@code cmp-1} and {@code cmp-2}.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"title", "code", "author", "focus", "text", "orderedBy", "entry", "emptyReason", "section"})
        public static class Section extends Composition.Section implements Validatable {

            private List<Section> section;

            @Override
            public Section setTitle(String title) {
                super.setTitle(title);
                return this;
            }

            @Override
            public Section setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Section setAuthor(List<Reference> author) {
                super.setAuthor(author);
                return this;
            }

            @Override
            public Section setFocus(Reference focus) {
                super.setFocus(focus);
                return this;
            }

            @Override
            public Section setText(Narrative text) {
                super.setText(text);
                return this;
            }

            @Override
            public Section setOrderedBy(CodeableConcept orderedBy) {
                super.setOrderedBy(orderedBy);
                return this;
            }

            @Override
            public Section setEntry(List<Reference> entry) {
                super.setEntry(entry);
                return this;
            }

            @Override
            public Section setEmptyReason(CodeableConcept emptyReason) {
                super.setEmptyReason(emptyReason);
                return this;
            }

            public Section addSection(Section s) {
                this.section = Lists.add(this.section, s);
                return this;
            }

            @Override
            public List<ValidationError> validate(TerminologyClient tc) {
                List<ValidationError> errors = new ArrayList<>();
                boolean hasEntries = getEntry() != null && !getEntry().isEmpty();
                boolean hasSections = section != null && !section.isEmpty();
                if (getText() == null && !hasEntries && !hasSections) {
                    errors.add(new ValidationError(
                            "", "cmp-1", "A section must contain at least one of text, entries, or sub-sections"));
                }
                if (getEmptyReason() != null && hasEntries) {
                    errors.add(new ValidationError(
                            "emptyReason", "cmp-2", "A section can only have an emptyReason if it is empty"));
                }
                return errors;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Section addAuthor(Reference r) {
                super.addAuthor(r);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Section addEntry(Reference r) {
                super.addEntry(r);
                return this;
            }
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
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
        public R5 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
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
        public R5 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R5 setCustodian(Reference custodian) {
            super.setCustodian(custodian);
            return this;
        }

        public R5 addIdentifier(Identifier i) {
            this.identifier = Lists.add(this.identifier, i);
            return this;
        }

        public R5 addSubject(Reference r) {
            this.subject = Lists.add(this.subject, r);
            return this;
        }

        public R5 addUseContext(UsageContext u) {
            this.useContext = Lists.add(this.useContext, u);
            return this;
        }

        public R5 addNote(Annotation n) {
            this.note = Lists.add(this.note, n);
            return this;
        }

        public R5 addAttester(Attester a) {
            this.attester = Lists.add(this.attester, a);
            return this;
        }

        public R5 addRelatesTo(RelatedArtifact r) {
            this.relatesTo = Lists.add(this.relatesTo, r);
            return this;
        }

        public R5 addEvent(Event e) {
            this.event = Lists.add(this.event, e);
            return this;
        }

        public R5 addSection(Section s) {
            this.section = Lists.add(this.section, s);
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
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Composition", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "consent",
        "basedOn",
        "status",
        "type",
        "category",
        "subject",
        "encounter",
        "date",
        "useContext",
        "author",
        "participant",
        "name",
        "title",
        "note",
        "classification",
        "attester",
        "custodian",
        "relatesTo",
        "event",
        "section"
    })
    public static class R6 extends Composition {
        private String url;

        private List<Identifier> identifier;

        private String version;

        private List<Reference> consent;

        private List<Reference> basedOn;

        private List<Reference> subject;

        private List<UsageContext> useContext;

        private List<Participant> participant;

        private String name;

        private List<Annotation> note;

        private List<Classification> classification;

        private List<Attester> attester;

        private List<RelatesTo> relatesTo;

        private List<Event> event;

        private List<Section> section;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Participant extends BackboneElement {
            private List<CodeableConcept> type;

            private List<CodeableConcept> function;

            private Period time;

            private Reference party;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Classification extends BackboneElement {
            private CodeableConcept type;

            private List<CodeableReference> classifier;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"mode", "time", "party"})
        public static class Attester extends Composition.Attester {
            private CodeableConcept mode;

            @Override
            public Attester setTime(OffsetDateTime time) {
                super.setTime(time);
                return this;
            }

            @Override
            public Attester setParty(Reference party) {
                super.setParty(party);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class RelatesTo extends BackboneElement {
            private CodeableConcept type;

            private String targetUri;

            private Attachment targetAttachment;

            private String targetCanonical;

            private Reference targetReference;

            private String targetMarkdown;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"period", "detail"})
        public static class Event extends Composition.Event {
            private List<CodeableReference> detail;

            @Override
            public Event setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "title",
            "code",
            "author",
            "focus",
            "text",
            "note",
            "orderedBy",
            "entry",
            "emptyReason",
            "section"
        })
        public static class Section extends Composition.Section {
            private List<Annotation> note;

            private List<Section> section;

            @Override
            public Section setTitle(String title) {
                super.setTitle(title);
                return this;
            }

            @Override
            public Section setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Section setAuthor(List<Reference> author) {
                super.setAuthor(author);
                return this;
            }

            @Override
            public Section setFocus(Reference focus) {
                super.setFocus(focus);
                return this;
            }

            @Override
            public Section setText(Narrative text) {
                super.setText(text);
                return this;
            }

            @Override
            public Section setOrderedBy(CodeableConcept orderedBy) {
                super.setOrderedBy(orderedBy);
                return this;
            }

            @Override
            public Section setEntry(List<Reference> entry) {
                super.setEntry(entry);
                return this;
            }

            @Override
            public Section setEmptyReason(CodeableConcept emptyReason) {
                super.setEmptyReason(emptyReason);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Section addAuthor(Reference r) {
                super.addAuthor(r);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Section addEntry(Reference r) {
                super.addEntry(r);
                return this;
            }
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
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
        public R6 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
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
        public R6 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R6 setCustodian(Reference custodian) {
            super.setCustodian(custodian);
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
    }
}
