package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Identifier;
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
 * FHIR Citation — the identification, location and attribution of a knowledge artifact: the
 * {@link CitedArtifact} with its identifiers (DOI, PMID), titles, abstracts, publication form, web
 * locations and contributorship, plus the citation record's own {@link Summary} renderings,
 * {@link Classification}s and {@link StatusDate}s.
 *
 * <p>Hand-written in FHIR <b>R5</b> shape, one class, no R4 variant (the resource does not exist in
 * R4): {@code versionAlgorithm[x]} one field per slot and every backbone typed. {@code
 * citedArtifact.abstract} is a Java keyword, so it is the field {@link CitedArtifact#abstractText}
 * bound to the wire name {@code abstract}.
 *
 * <p>Companion factory {@link Citations} builds the DOI / PMID citation a guideline projection
 * emits.
 *
 * <p>Validation ({@link Validatable}): {@code cnl-0} name regex.
 *
 * <p>See https://hl7.org/fhir/R5/citation.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Citation")
public abstract class Citation extends DomainResource implements Validatable {

    private String url;

    private List<Identifier> identifier;

    private String version;

    private String versionAlgorithmString;

    private Coding versionAlgorithmCoding;

    private String name;

    private String title;

    /** draft | active | retired | unknown (1..1). */
    private String status;

    private Boolean experimental;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    private String publisher;

    private List<ContactDetail> contact;

    private String description;

    private List<UsageContext> useContext;

    private List<CodeableConcept> jurisdiction;

    private String purpose;

    private String copyright;

    private String copyrightLabel;

    private LocalDate approvalDate;

    private LocalDate lastReviewDate;

    private Period effectivePeriod;

    private List<ContactDetail> author;

    private List<ContactDetail> editor;

    private List<ContactDetail> reviewer;

    private List<ContactDetail> endorser;

    private List<Summary> summary;

    private List<Classification> classification;

    private List<Annotation> note;

    private List<CodeableConcept> currentState;

    private List<StatusDate> statusDate;

    private List<RelatedArtifact> relatedArtifact;

    private CitedArtifact citedArtifact;

    /** {@code Citation.summary} — the citation rendered in one style (Vancouver, APA, …). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Summary extends BackboneElement {
        private CodeableConcept style;

        /** 1..1 (markdown). */
        private String text;
    }

    /** {@code Citation.classification} — a classifier of the citation record itself. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Classification extends BackboneElement {
        private CodeableConcept type;

        private List<CodeableConcept> classifier;

        public Classification addClassifier(CodeableConcept c) {
            this.classifier = Lists.add(this.classifier, c);
            return this;
        }
    }

    /** {@code Citation.statusDate} / {@code Citation.citedArtifact.statusDate} — when a state was entered. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class StatusDate extends BackboneElement {
        /** 1..1. */
        private CodeableConcept activity;

        private Boolean actual;

        /** 1..1. */
        private Period period;
    }

    /** {@code Citation.citedArtifact} — the article, dataset or other artifact being cited. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class CitedArtifact extends BackboneElement {
        /** DOI ({@code https://doi.org}), PMID ({@code https://www.ncbi.nlm.nih.gov/pubmed}), …. */
        private List<Identifier> identifier;

        private List<Identifier> relatedIdentifier;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime dateAccessed;

        private Version version;

        private List<CodeableConcept> currentState;

        private List<StatusDate> statusDate;

        private List<Title> title;

        /** The wire element {@code abstract}; the Java name avoids the keyword. */
        @JsonProperty("abstract")
        private List<Abstract> abstractText;

        private Part part;

        private List<RelatesTo> relatesTo;

        private List<PublicationForm> publicationForm;

        private List<WebLocation> webLocation;

        private List<CitedClassification> classification;

        private Contributorship contributorship;

        private List<Annotation> note;

        /** {@code Citation.citedArtifact.version} — the version of the cited artifact. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Version extends BackboneElement {
            /** 1..1. */
            private String value;

            /** A {@code Citation} of the base artifact. */
            private Reference baseCitation;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class StatusDate extends BackboneElement {
            private CodeableConcept activity;

            private Boolean actual;

            private Period period;
        }

        /** {@code Citation.citedArtifact.title} — one title, typed and in one language. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Title extends BackboneElement {
            private List<CodeableConcept> type;

            private CodeableConcept language;

            /** 1..1 (markdown). */
            private String text;

            public Title addType(CodeableConcept t) {
                this.type = Lists.add(this.type, t);
                return this;
            }
        }

        /** {@code Citation.citedArtifact.abstract} — one abstract, typed and in one language. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Abstract extends BackboneElement {
            private CodeableConcept type;

            private CodeableConcept language;

            /** 1..1 (markdown). */
            private String text;

            private String copyright;
        }

        /** {@code Citation.citedArtifact.part} — the component of a larger artifact this one is. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Part extends BackboneElement {
            private CodeableConcept type;

            private String value;

            /** A {@code Citation} of the whole. */
            private Reference baseCitation;
        }

        /** {@code Citation.citedArtifact.relatesTo} — another artifact this one relates to. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class RelatesTo extends BackboneElement {
            /**
             * documentation | justification | citation | predecessor | successor | derived-from |
             * depends-on | composed-of | part-of | amends | amended-with | appends | appended-with |
             * cites | cited-by | comments-on | comment-in | contains | contained-in | corrects |
             * correction-in | replaces | replaced-with | retracts | retracted-by | signs | similar-to
             * | supports | supported-with | transforms | transformed-into | transformed-with |
             * documents | specification-of | created-with | cite-as | reprint | reprint-of (1..1).
             */
            private String type;

            private List<CodeableConcept> classifier;

            private String label;

            private String display;

            /** A bibliographic citation of the related artifact (markdown). */
            private String citation;

            private Attachment document;

            /** Canonical URL of the related artifact. */
            private String resource;

            private Reference resourceReference;

            public RelatesTo addClassifier(CodeableConcept c) {
                this.classifier = Lists.add(this.classifier, c);
                return this;
            }
        }

        /** {@code Citation.citedArtifact.publicationForm} — where and how the artifact was published. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class PublicationForm extends BackboneElement {
            private PublishedIn publishedIn;

            private CodeableConcept citedMedium;

            private String volume;

            private String issue;

            @JsonFormat(shape = JsonFormat.Shape.STRING)
            private OffsetDateTime articleDate;

            private String publicationDateText;

            private String publicationDateSeason;

            @JsonFormat(shape = JsonFormat.Shape.STRING)
            private OffsetDateTime lastRevisionDate;

            private List<CodeableConcept> language;

            private String accessionNumber;

            private String pageString;

            private String firstPage;

            private String lastPage;

            private String pageCount;

            private String copyright;

            /** {@code Citation.citedArtifact.publicationForm.publishedIn} — the journal, book or database. */
            @Getter
            @Setter
            @Accessors(chain = true)
            public static class PublishedIn extends BackboneElement {
                private CodeableConcept type;

                private List<Identifier> identifier;

                private String title;

                /** An {@code Organization}. */
                private Reference publisher;

                private String publisherLocation;

                public PublishedIn addIdentifier(Identifier i) {
                    this.identifier = Lists.add(this.identifier, i);
                    return this;
                }
            }

            public PublicationForm addLanguage(CodeableConcept l) {
                this.language = Lists.add(this.language, l);
                return this;
            }
        }

        /** {@code Citation.citedArtifact.webLocation} — a URL the artifact is available at. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class WebLocation extends BackboneElement {
            private List<CodeableConcept> classifier;

            private String url;

            public WebLocation addClassifier(CodeableConcept c) {
                this.classifier = Lists.add(this.classifier, c);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Classification extends BackboneElement {
            private CodeableConcept type;

            private List<CodeableConcept> classifier;

            private List<Reference> artifactAssessment;
        }

        /** {@code Citation.citedArtifact.contributorship} — who contributed, and the author-list renderings. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Contributorship extends BackboneElement {
            private Boolean complete;

            private List<Entry> entry;

            private List<Summary> summary;

            /** {@code Citation.citedArtifact.contributorship.entry} — one contributor. */
            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Entry extends BackboneElement {
                /** 1..1 — a {@code Practitioner} or {@code Organization}, usually display-only. */
                private Reference contributor;

                private String forenameInitials;

                /** {@code Organization}s or {@code PractitionerRole}s. */
                private List<Reference> affiliation;

                private List<CodeableConcept> contributionType;

                private CodeableConcept role;

                private List<ContributionInstance> contributionInstance;

                private Boolean correspondingContact;

                private Integer rankingOrder;

                /** {@code …contributorship.entry.contributionInstance} — one act of contribution and when. */
                @Getter
                @Setter
                @Accessors(chain = true)
                public static class ContributionInstance extends BackboneElement {
                    /** 1..1. */
                    private CodeableConcept type;

                    @JsonFormat(shape = JsonFormat.Shape.STRING)
                    private OffsetDateTime time;
                }

                public Entry addAffiliation(Reference r) {
                    this.affiliation = Lists.add(this.affiliation, r);
                    return this;
                }

                public Entry addContributionType(CodeableConcept c) {
                    this.contributionType = Lists.add(this.contributionType, c);
                    return this;
                }

                public Entry addContributionInstance(ContributionInstance c) {
                    this.contributionInstance = Lists.add(this.contributionInstance, c);
                    return this;
                }
            }

            /** {@code Citation.citedArtifact.contributorship.summary} — the author list rendered in one style. */
            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Summary extends BackboneElement {
                private CodeableConcept type;

                private CodeableConcept style;

                private CodeableConcept source;

                /** 1..1 (markdown). */
                private String value;
            }

            public Contributorship addEntry(Entry e) {
                this.entry = Lists.add(this.entry, e);
                return this;
            }

            public Contributorship addSummary(Summary s) {
                this.summary = Lists.add(this.summary, s);
                return this;
            }
        }

        public CitedArtifact addIdentifier(Identifier i) {
            this.identifier = Lists.add(this.identifier, i);
            return this;
        }

        public CitedArtifact addRelatedIdentifier(Identifier i) {
            this.relatedIdentifier = Lists.add(this.relatedIdentifier, i);
            return this;
        }

        public CitedArtifact addCurrentState(CodeableConcept c) {
            this.currentState = Lists.add(this.currentState, c);
            return this;
        }

        public CitedArtifact addStatusDate(StatusDate s) {
            this.statusDate = Lists.add(this.statusDate, s);
            return this;
        }

        public CitedArtifact addTitle(Title t) {
            this.title = Lists.add(this.title, t);
            return this;
        }

        public CitedArtifact addAbstract(Abstract a) {
            this.abstractText = Lists.add(this.abstractText, a);
            return this;
        }

        public CitedArtifact addRelatesTo(RelatesTo r) {
            this.relatesTo = Lists.add(this.relatesTo, r);
            return this;
        }

        public CitedArtifact addPublicationForm(PublicationForm p) {
            this.publicationForm = Lists.add(this.publicationForm, p);
            return this;
        }

        public CitedArtifact addWebLocation(WebLocation w) {
            this.webLocation = Lists.add(this.webLocation, w);
            return this;
        }

        public CitedArtifact addClassification(CitedClassification c) {
            this.classification = Lists.add(this.classification, c);
            return this;
        }

        public CitedArtifact addNote(Annotation n) {
            this.note = Lists.add(this.note, n);
            return this;
        }

        /** {@code Citation.citedArtifact.classification} — a classifier of the cited artifact. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class CitedClassification extends BackboneElement {
            private CodeableConcept type;

            private List<CodeableConcept> classifier;

            /** {@code ArtifactAssessment}s the classification comes from. */
            private List<Reference> artifactAssessment;

            public CitedClassification addClassifier(CodeableConcept c) {
                this.classifier = Lists.add(this.classifier, c);
                return this;
            }

            public CitedClassification addArtifactAssessment(Reference r) {
                this.artifactAssessment = Lists.add(this.artifactAssessment, r);
                return this;
            }
        }
    }

    /** cnl-0: usable as a machine identifier (code generation). */
    private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Z]([A-Za-z0-9_]){1,254}$");

    public Citation addSummary(Summary s) {
        this.summary = Lists.add(this.summary, s);
        return this;
    }

    public Citation addClassification(Classification c) {
        this.classification = Lists.add(this.classification, c);
        return this;
    }

    public Citation addNote(Annotation n) {
        this.note = Lists.add(this.note, n);
        return this;
    }

    public Citation addCurrentState(CodeableConcept c) {
        this.currentState = Lists.add(this.currentState, c);
        return this;
    }

    public Citation addStatusDate(StatusDate s) {
        this.statusDate = Lists.add(this.statusDate, s);
        return this;
    }

    public Citation addRelatedArtifact(RelatedArtifact r) {
        this.relatedArtifact = Lists.add(this.relatedArtifact, r);
        return this;
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        if (name != null && !NAME_PATTERN.matcher(name).matches()) {
            errors.add(new ValidationError("name", "cnl-0", "Citation.name should match ^[A-Z]([A-Za-z0-9_]){1,254}$"));
        }
        return errors;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Citation", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "copyright",
        "copyrightLabel",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "author",
        "editor",
        "reviewer",
        "endorser",
        "summary",
        "classification",
        "note",
        "currentState",
        "statusDate",
        "relatedArtifact",
        "citedArtifact"
    })
    public static class R5 extends Citation {

        @Override
        public R5 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R5 setVersionAlgorithmString(String versionAlgorithmString) {
            super.setVersionAlgorithmString(versionAlgorithmString);
            return this;
        }

        @Override
        public R5 setVersionAlgorithmCoding(Coding versionAlgorithmCoding) {
            super.setVersionAlgorithmCoding(versionAlgorithmCoding);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setExperimental(Boolean experimental) {
            super.setExperimental(experimental);
            return this;
        }

        @Override
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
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
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R5 setJurisdiction(List<CodeableConcept> jurisdiction) {
            super.setJurisdiction(jurisdiction);
            return this;
        }

        @Override
        public R5 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R5 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R5 setCopyrightLabel(String copyrightLabel) {
            super.setCopyrightLabel(copyrightLabel);
            return this;
        }

        @Override
        public R5 setApprovalDate(LocalDate approvalDate) {
            super.setApprovalDate(approvalDate);
            return this;
        }

        @Override
        public R5 setLastReviewDate(LocalDate lastReviewDate) {
            super.setLastReviewDate(lastReviewDate);
            return this;
        }

        @Override
        public R5 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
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
        public R5 setSummary(List<Summary> summary) {
            super.setSummary(summary);
            return this;
        }

        @Override
        public R5 setClassification(List<Classification> classification) {
            super.setClassification(classification);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setCurrentState(List<CodeableConcept> currentState) {
            super.setCurrentState(currentState);
            return this;
        }

        @Override
        public R5 setStatusDate(List<StatusDate> statusDate) {
            super.setStatusDate(statusDate);
            return this;
        }

        @Override
        public R5 setRelatedArtifact(List<RelatedArtifact> relatedArtifact) {
            super.setRelatedArtifact(relatedArtifact);
            return this;
        }

        @Override
        public R5 setCitedArtifact(CitedArtifact citedArtifact) {
            super.setCitedArtifact(citedArtifact);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addSummary(Summary s) {
            super.addSummary(s);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addClassification(Classification c) {
            super.addClassification(c);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addNote(Annotation n) {
            super.addNote(n);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addCurrentState(CodeableConcept c) {
            super.addCurrentState(c);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addStatusDate(StatusDate s) {
            super.addStatusDate(s);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addRelatedArtifact(RelatedArtifact r) {
            super.addRelatedArtifact(r);
            return this;
        }
    }
}
