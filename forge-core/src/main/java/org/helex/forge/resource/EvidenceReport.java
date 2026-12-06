package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Narrative;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EvidenceReport")
public abstract class EvidenceReport extends DomainResource {
    private String url;

    private String status;

    private List<UsageContext> useContext;

    private List<Identifier> identifier;

    private List<Identifier> relatedIdentifier;

    private Reference citeAsReference;

    private String citeAsMarkdown;

    private CodeableConcept type;

    private List<Annotation> note;

    private List<RelatedArtifact> relatedArtifact;

    private Subject subject;

    private String publisher;

    private List<ContactDetail> contact;

    private List<ContactDetail> author;

    private List<ContactDetail> editor;

    private List<ContactDetail> reviewer;

    private List<ContactDetail> endorser;

    private List<RelatesTo> relatesTo;

    private List<Section> section;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Subject extends BackboneElement {
        private List<Characteristic> characteristic;

        private List<Annotation> note;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Characteristic extends BackboneElement {
            private CodeableConcept code;

            private Reference valueReference;

            private CodeableConcept valueCodeableConcept;

            private Boolean valueBoolean;

            private Quantity valueQuantity;

            private Range valueRange;

            private Boolean exclude;

            private Period period;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class RelatesTo extends BackboneElement {
        private String code;

        private Target target;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Target extends BackboneElement {
            private String url;

            private Identifier identifier;

            private String display;

            private Reference resource;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Section extends BackboneElement {
        private String title;

        private CodeableConcept focus;

        private Reference focusReference;

        private List<Reference> author;

        private Narrative text;

        private String mode;

        private CodeableConcept orderedBy;

        private List<CodeableConcept> entryClassifier;

        private List<Reference> entryReference;

        private List<Quantity> entryQuantity;

        private CodeableConcept emptyReason;

        private List<Section> section;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EvidenceReport", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "status",
        "useContext",
        "identifier",
        "relatedIdentifier",
        "citeAsReference",
        "citeAsMarkdown",
        "type",
        "note",
        "relatedArtifact",
        "subject",
        "publisher",
        "contact",
        "author",
        "editor",
        "reviewer",
        "endorser",
        "relatesTo",
        "section"
    })
    public static class R5 extends EvidenceReport {
        @Override
        public R5 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setRelatedIdentifier(List<Identifier> relatedIdentifier) {
            super.setRelatedIdentifier(relatedIdentifier);
            return this;
        }

        @Override
        public R5 setCiteAsReference(Reference citeAsReference) {
            super.setCiteAsReference(citeAsReference);
            return this;
        }

        @Override
        public R5 setCiteAsMarkdown(String citeAsMarkdown) {
            super.setCiteAsMarkdown(citeAsMarkdown);
            return this;
        }

        @Override
        public R5 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setRelatedArtifact(List<RelatedArtifact> relatedArtifact) {
            super.setRelatedArtifact(relatedArtifact);
            return this;
        }

        @Override
        public R5 setSubject(Subject subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setPublisher(String publisher) {
            super.setPublisher(publisher);
            return this;
        }

        @Override
        public R5 setContact(List<ContactDetail> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R5 setAuthor(List<ContactDetail> author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R5 setEditor(List<ContactDetail> editor) {
            super.setEditor(editor);
            return this;
        }

        @Override
        public R5 setReviewer(List<ContactDetail> reviewer) {
            super.setReviewer(reviewer);
            return this;
        }

        @Override
        public R5 setEndorser(List<ContactDetail> endorser) {
            super.setEndorser(endorser);
            return this;
        }

        @Override
        public R5 setRelatesTo(List<RelatesTo> relatesTo) {
            super.setRelatesTo(relatesTo);
            return this;
        }

        @Override
        public R5 setSection(List<Section> section) {
            super.setSection(section);
            return this;
        }
    }
}
