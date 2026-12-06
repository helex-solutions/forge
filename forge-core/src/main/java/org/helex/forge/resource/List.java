package org.helex.forge.resource;

import java.time.OffsetDateTime;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/List")
public abstract class List extends DomainResource {
    private java.util.List<Identifier> identifier;

    private String status;

    private String mode;

    private String title;

    private CodeableConcept code;

    private Reference encounter;

    private OffsetDateTime date;

    private Reference source;

    private CodeableConcept orderedBy;

    private java.util.List<Annotation> note;

    private java.util.List<Entry> entry;

    private CodeableConcept emptyReason;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Entry extends BackboneElement {
        private CodeableConcept flag;

        private Boolean deleted;

        private OffsetDateTime date;

        private Reference item;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/List", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "mode",
        "title",
        "code",
        "subject",
        "encounter",
        "date",
        "source",
        "orderedBy",
        "note",
        "entry",
        "emptyReason"
    })
    public static class R4 extends List {
        private Reference subject;

        @Override
        public R4 setIdentifier(java.util.List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setMode(String mode) {
            super.setMode(mode);
            return this;
        }

        @Override
        public R4 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R4 setCode(CodeableConcept code) {
            super.setCode(code);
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
        public R4 setSource(Reference source) {
            super.setSource(source);
            return this;
        }

        @Override
        public R4 setOrderedBy(CodeableConcept orderedBy) {
            super.setOrderedBy(orderedBy);
            return this;
        }

        @Override
        public R4 setNote(java.util.List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setEntry(java.util.List<Entry> entry) {
            super.setEntry(entry);
            return this;
        }

        @Override
        public R4 setEmptyReason(CodeableConcept emptyReason) {
            super.setEmptyReason(emptyReason);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/List", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "mode",
        "title",
        "code",
        "subject",
        "encounter",
        "date",
        "source",
        "orderedBy",
        "note",
        "entry",
        "emptyReason"
    })
    public static class R5 extends List {
        private java.util.List<Reference> subject;

        @Override
        public R5 setIdentifier(java.util.List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setMode(String mode) {
            super.setMode(mode);
            return this;
        }

        @Override
        public R5 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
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
        public R5 setSource(Reference source) {
            super.setSource(source);
            return this;
        }

        @Override
        public R5 setOrderedBy(CodeableConcept orderedBy) {
            super.setOrderedBy(orderedBy);
            return this;
        }

        @Override
        public R5 setNote(java.util.List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setEntry(java.util.List<Entry> entry) {
            super.setEntry(entry);
            return this;
        }

        @Override
        public R5 setEmptyReason(CodeableConcept emptyReason) {
            super.setEmptyReason(emptyReason);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/List", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "mode",
        "title",
        "code",
        "subject",
        "encounter",
        "date",
        "source",
        "contributor",
        "orderedBy",
        "note",
        "entry",
        "emptyReason"
    })
    public static class R6 extends List {
        private java.util.List<Reference> subject;

        private java.util.List<Reference> contributor;

        @Override
        public R6 setIdentifier(java.util.List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setMode(String mode) {
            super.setMode(mode);
            return this;
        }

        @Override
        public R6 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R6 setCode(CodeableConcept code) {
            super.setCode(code);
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
        public R6 setSource(Reference source) {
            super.setSource(source);
            return this;
        }

        @Override
        public R6 setOrderedBy(CodeableConcept orderedBy) {
            super.setOrderedBy(orderedBy);
            return this;
        }

        @Override
        public R6 setNote(java.util.List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setEntry(java.util.List<Entry> entry) {
            super.setEntry(entry);
            return this;
        }

        @Override
        public R6 setEmptyReason(CodeableConcept emptyReason) {
            super.setEmptyReason(emptyReason);
            return this;
        }
    }
}
