package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR ArtifactAssessment — ratings, comments and classifiers <i>about</i> another artifact (a
 * {@code PlanDefinition}, an {@link Evidence}, a {@link Citation}, …), kept separate from it so the
 * artifact can be republished without its reviews.
 *
 * <p>Hand-written in FHIR <b>R5</b> (final) shape, one class, no R4 variant (the resource does not
 * exist in R4): {@code citeAs[x]} and {@code artifact[x]} one field per slot, the recursive {@link
 * Content} tree with {@code component}; the ballot-era {@code relatesTo} backbone is gone.
 *
 * <p>Validation ({@link Validatable}): the {@code citeAs[x]} and {@code artifact[x]} choices.
 *
 * <p>See https://hl7.org/fhir/R5/artifactassessment.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ArtifactAssessment")
public abstract class ArtifactAssessment extends DomainResource {

    private List<Identifier> identifier;

    private String title;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    private String copyright;

    private LocalDate approvalDate;

    private LocalDate lastReviewDate;

    /** {@code artifact[x]} (1..1): the resource on this server being assessed. */
    private Reference artifactReference;

    private String artifactCanonical;

    private String artifactUri;

    /**
     * submitted | triaged | waiting-for-input | resolved-no-change | resolved-change-required |
     * deferred | duplicate | applied | published | entered-in-error.
     */
    private String workflowStatus;

    /**
     * unresolved | not-persuasive | persuasive | persuasive-with-modification |
     * not-persuasive-with-modification.
     */
    private String disposition;

    public abstract List<? extends Content> getContent();

    /**
     * {@code ArtifactAssessment.content} — one comment, classifier, rating, container, response or
     * change request; recursive through {@link #component}.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Content extends BackboneElement {

        private String summary;

        private CodeableConcept type;

        private List<CodeableConcept> classifier;

        private Quantity quantity;

        /** Element paths within the artifact the content applies to. */
        private List<String> path;

        private Boolean freeToShare;

        public abstract List<? extends Content> getComponent();

        public Content addClassifier(CodeableConcept c) {
            this.classifier = Lists.add(this.classifier, c);
            return this;
        }

        public Content addPath(String p) {
            this.path = Lists.add(this.path, p);
            return this;
        }
    }

    public ArtifactAssessment addIdentifier(Identifier i) {
        this.identifier = Lists.add(this.identifier, i);
        return this;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ArtifactAssessment", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "title",
        "citeAsReference",
        "citeAsMarkdown",
        "date",
        "copyright",
        "approvalDate",
        "lastReviewDate",
        "artifactReference",
        "artifactCanonical",
        "artifactUri",
        "content",
        "workflowStatus",
        "disposition"
    })
    public static class R5 extends ArtifactAssessment implements Validatable {

        /** A {@code Citation}. */
        private Reference citeAsReference;

        private String citeAsMarkdown;

        private List<Content> content;

        /**
         * {@code ArtifactAssessment.content} — one comment, classifier, rating, container, response or
         * change request; recursive through {@link #component}.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "informationType",
            "summary",
            "type",
            "classifier",
            "quantity",
            "author",
            "path",
            "relatedArtifact",
            "freeToShare",
            "component"
        })
        public static class Content extends ArtifactAssessment.Content {
            /** comment | classifier | rating | container | response | change-request. */
            private String informationType;

            /** A {@code Patient}, {@code Practitioner}, {@code PractitionerRole}, {@code Organization} or {@code Device}. */
            private Reference author;

            private List<RelatedArtifact> relatedArtifact;

            private List<Content> component;

            @Override
            public Content setSummary(String summary) {
                super.setSummary(summary);
                return this;
            }

            @Override
            public Content setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Content setClassifier(List<CodeableConcept> classifier) {
                super.setClassifier(classifier);
                return this;
            }

            @Override
            public Content setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Content setPath(List<String> path) {
                super.setPath(path);
                return this;
            }

            @Override
            public Content setFreeToShare(Boolean freeToShare) {
                super.setFreeToShare(freeToShare);
                return this;
            }

            public Content addRelatedArtifact(RelatedArtifact r) {
                this.relatedArtifact = Lists.add(this.relatedArtifact, r);
                return this;
            }

            public Content addComponent(Content c) {
                this.component = Lists.add(this.component, c);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Content addClassifier(CodeableConcept c) {
                super.addClassifier(c);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Content addPath(String p) {
                super.addPath(p);
                return this;
            }
        }

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R5 setCopyright(String copyright) {
            super.setCopyright(copyright);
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
        public R5 setArtifactReference(Reference artifactReference) {
            super.setArtifactReference(artifactReference);
            return this;
        }

        @Override
        public R5 setArtifactCanonical(String artifactCanonical) {
            super.setArtifactCanonical(artifactCanonical);
            return this;
        }

        @Override
        public R5 setArtifactUri(String artifactUri) {
            super.setArtifactUri(artifactUri);
            return this;
        }

        @Override
        public R5 setWorkflowStatus(String workflowStatus) {
            super.setWorkflowStatus(workflowStatus);
            return this;
        }

        @Override
        public R5 setDisposition(String disposition) {
            super.setDisposition(disposition);
            return this;
        }

        public R5 addContent(Content c) {
            this.content = Lists.add(this.content, c);
            return this;
        }

        @Override
        public List<ValidationError> validate(TerminologyClient tc) {
            List<ValidationError> errors = new ArrayList<>();
            if (citeAsReference != null && citeAsMarkdown != null) {
                errors.add(new ValidationError(
                        "citeAs",
                        "citeAs-choice",
                        "ArtifactAssessment may carry at most one of citeAsReference or citeAsMarkdown"));
            }
            int artifacts = 0;
            if (getArtifactReference() != null) {
                artifacts++;
            }
            if (getArtifactCanonical() != null) {
                artifacts++;
            }
            if (getArtifactUri() != null) {
                artifacts++;
            }
            if (artifacts > 1) {
                errors.add(
                        new ValidationError(
                                "artifact",
                                "artifact-choice",
                                "ArtifactAssessment may carry at most one of artifactReference, artifactCanonical or artifactUri"));
            }
            return errors;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addIdentifier(Identifier i) {
            super.addIdentifier(i);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ArtifactAssessment", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "title",
        "citeAs",
        "artifactReference",
        "artifactCanonical",
        "artifactUri",
        "relatesTo",
        "date",
        "copyright",
        "approvalDate",
        "lastReviewDate",
        "content",
        "workflowStatus",
        "disposition"
    })
    public static class R6 extends ArtifactAssessment {
        private String citeAs;

        private List<RelatesTo> relatesTo;

        private List<Content> content;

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
        @ElementOrder({
            "summary",
            "type",
            "classifier",
            "quantity",
            "author",
            "path",
            "relatesTo",
            "freeToShare",
            "component"
        })
        public static class Content extends ArtifactAssessment.Content {
            private List<Reference> author;

            private List<RelatesTo> relatesTo;

            private List<Content> component;

            @Override
            public Content setSummary(String summary) {
                super.setSummary(summary);
                return this;
            }

            @Override
            public Content setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Content setClassifier(List<CodeableConcept> classifier) {
                super.setClassifier(classifier);
                return this;
            }

            @Override
            public Content setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public Content setPath(List<String> path) {
                super.setPath(path);
                return this;
            }

            @Override
            public Content setFreeToShare(Boolean freeToShare) {
                super.setFreeToShare(freeToShare);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Content addClassifier(CodeableConcept c) {
                super.addClassifier(c);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Content addPath(String p) {
                super.addPath(p);
                return this;
            }
        }

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R6 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R6 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R6 setApprovalDate(LocalDate approvalDate) {
            super.setApprovalDate(approvalDate);
            return this;
        }

        @Override
        public R6 setLastReviewDate(LocalDate lastReviewDate) {
            super.setLastReviewDate(lastReviewDate);
            return this;
        }

        @Override
        public R6 setArtifactReference(Reference artifactReference) {
            super.setArtifactReference(artifactReference);
            return this;
        }

        @Override
        public R6 setArtifactCanonical(String artifactCanonical) {
            super.setArtifactCanonical(artifactCanonical);
            return this;
        }

        @Override
        public R6 setArtifactUri(String artifactUri) {
            super.setArtifactUri(artifactUri);
            return this;
        }

        @Override
        public R6 setWorkflowStatus(String workflowStatus) {
            super.setWorkflowStatus(workflowStatus);
            return this;
        }

        @Override
        public R6 setDisposition(String disposition) {
            super.setDisposition(disposition);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addIdentifier(Identifier i) {
            super.addIdentifier(i);
            return this;
        }
    }
}
