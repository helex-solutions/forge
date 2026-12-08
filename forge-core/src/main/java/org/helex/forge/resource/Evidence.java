package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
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
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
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
 * FHIR Evidence — one finding of the R5 <i>Evidence and Statistics</i> model: which variables play
 * which role ({@link R5.VariableDefinition}), how the study was designed, the estimate with its
 * sample size and attribute estimates ({@link R5.Statistic}) and the GRADE-style {@link
 * R5.Certainty} rating.
 *
 * <p>Hand-written in FHIR <b>R5</b> shape, one class, no R4 variant: the flat R4 {@code
 * exposureBackground} / {@code exposureVariant} / {@code outcome} triple is gone, replaced by
 * {@code variableDefinition}, {@code synthesisType}, {@code studyDesign}, {@code statistic} and
 * {@code certainty}; {@code versionAlgorithm[x]} and {@code citeAs[x]} are one field per slot. R4
 * wire output is an edge conversion in the consumer, not a second model.
 *
 * <p>Companion factory {@link Evidences} builds the PICO variable definitions and the GRADE
 * certainty entries a guideline projection emits.
 *
 * <p>Validation ({@link Validatable}): {@code cnl-0} name regex and the {@code citeAs[x]} choice.
 *
 * <p>See https://hl7.org/fhir/R5/evidence.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Evidence")
public abstract class Evidence extends DomainResource {

    private String url;

    private List<Identifier> identifier;

    private String version;

    private String name;

    private String title;

    /** draft | active | retired | unknown (1..1). */
    private String status;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    private LocalDate approvalDate;

    private LocalDate lastReviewDate;

    private String publisher;

    private List<ContactDetail> contact;

    private List<ContactDetail> author;

    private List<ContactDetail> editor;

    private List<ContactDetail> reviewer;

    private List<ContactDetail> endorser;

    private List<UsageContext> useContext;

    private String copyright;

    private String description;

    private List<Annotation> note;

    /** cnl-0: usable as a machine identifier (code generation). */
    private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Z]([A-Za-z0-9_]){1,254}$");

    public Evidence addNote(Annotation n) {
        this.note = Lists.add(this.note, n);
        return this;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Evidence", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "name",
        "title",
        "shortTitle",
        "subtitle",
        "status",
        "date",
        "publisher",
        "contact",
        "description",
        "note",
        "useContext",
        "jurisdiction",
        "copyright",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "topic",
        "author",
        "editor",
        "reviewer",
        "endorser",
        "relatedArtifact",
        "exposureBackground",
        "exposureVariant",
        "outcome"
    })
    public static class R4 extends Evidence {
        private String shortTitle;

        private String subtitle;

        private List<CodeableConcept> jurisdiction;

        private Period effectivePeriod;

        private List<CodeableConcept> topic;

        private List<RelatedArtifact.R4> relatedArtifact;

        private Reference exposureBackground;

        private List<Reference> exposureVariant;

        private List<Reference> outcome;

        @Override
        public R4 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R4 setApprovalDate(LocalDate approvalDate) {
            super.setApprovalDate(approvalDate);
            return this;
        }

        @Override
        public R4 setLastReviewDate(LocalDate lastReviewDate) {
            super.setLastReviewDate(lastReviewDate);
            return this;
        }

        @Override
        public R4 setPublisher(String publisher) {
            super.setPublisher(publisher);
            return this;
        }

        @Override
        public R4 setContact(List<ContactDetail> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R4 setAuthor(List<ContactDetail> author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R4 setEditor(List<ContactDetail> editor) {
            super.setEditor(editor);
            return this;
        }

        @Override
        public R4 setReviewer(List<ContactDetail> reviewer) {
            super.setReviewer(reviewer);
            return this;
        }

        @Override
        public R4 setEndorser(List<ContactDetail> endorser) {
            super.setEndorser(endorser);
            return this;
        }

        @Override
        public R4 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R4 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addNote(Annotation n) {
            super.addNote(n);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Evidence", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "citeAsReference",
        "citeAsMarkdown",
        "status",
        "experimental",
        "date",
        "approvalDate",
        "lastReviewDate",
        "publisher",
        "contact",
        "author",
        "editor",
        "reviewer",
        "endorser",
        "useContext",
        "purpose",
        "copyright",
        "copyrightLabel",
        "relatedArtifact",
        "description",
        "assertion",
        "note",
        "variableDefinition",
        "synthesisType",
        "studyDesign",
        "statistic",
        "certainty"
    })
    public static class R5 extends Evidence implements Validatable {

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        /** A {@code Citation}. */
        private Reference citeAsReference;

        private String citeAsMarkdown;

        private Boolean experimental;

        private String purpose;

        private String copyrightLabel;

        private List<RelatedArtifact> relatedArtifact;

        /** The finding in one sentence (markdown). */
        private String assertion;

        /** 1..*. */
        private List<VariableDefinition> variableDefinition;

        private CodeableConcept synthesisType;

        private List<CodeableConcept> studyDesign;

        private List<Statistic> statistic;

        private List<Certainty> certainty;

        /**
         * {@code Evidence.variableDefinition} — which variable plays which role (population, exposure,
         * reference exposure, measured variable, …) and how closely the observed one matches the intended.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class VariableDefinition extends BackboneElement {
            private String description;

            private List<Annotation> note;

            /** 1..1 — a {@code variable-role} code. */
            private CodeableConcept variableRole;

            /** A {@code Group} or {@code EvidenceVariable}. */
            private Reference observed;

            /** A {@code Group} or {@code EvidenceVariable}. */
            private Reference intended;

            /** low | moderate | high | exact. */
            private CodeableConcept directnessMatch;

            public VariableDefinition addNote(Annotation n) {
                this.note = Lists.add(this.note, n);
                return this;
            }
        }

        /** {@code Evidence.statistic} — one estimate with its sample size, attribute estimates and model. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Statistic extends BackboneElement {
            private String description;

            private List<Annotation> note;

            private CodeableConcept statisticType;

            private CodeableConcept category;

            private Quantity quantity;

            private Integer numberOfEvents;

            private Integer numberAffected;

            private SampleSize sampleSize;

            private List<AttributeEstimate> attributeEstimate;

            private List<ModelCharacteristic> modelCharacteristic;

            /** {@code Evidence.statistic.sampleSize} — how many studies, participants and data points. */
            @Getter
            @Setter
            @Accessors(chain = true)
            public static class SampleSize extends BackboneElement {
                private String description;

                private List<Annotation> note;

                private Integer numberOfStudies;

                private Integer numberOfParticipants;

                private Integer knownDataCount;

                public SampleSize addNote(Annotation n) {
                    this.note = Lists.add(this.note, n);
                    return this;
                }
            }

            /**
             * {@code Evidence.statistic.attributeEstimate} — a confidence interval, p-value, heterogeneity
             * measure, …; recursive through {@link #attributeEstimate}.
             */
            @Getter
            @Setter
            @Accessors(chain = true)
            public static class AttributeEstimate extends BackboneElement {
                private String description;

                private List<Annotation> note;

                private CodeableConcept type;

                private Quantity quantity;

                /** The confidence level of an interval, e.g. {@code 0.95}. */
                private BigDecimal level;

                private Range range;

                private List<AttributeEstimate> attributeEstimate;

                public AttributeEstimate addNote(Annotation n) {
                    this.note = Lists.add(this.note, n);
                    return this;
                }

                public AttributeEstimate addAttributeEstimate(AttributeEstimate a) {
                    this.attributeEstimate = Lists.add(this.attributeEstimate, a);
                    return this;
                }
            }

            /** {@code Evidence.statistic.modelCharacteristic} — a feature of the statistical model. */
            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ModelCharacteristic extends BackboneElement {
                /** 1..1. */
                private CodeableConcept code;

                private Quantity value;

                private List<Variable> variable;

                private List<AttributeEstimate> attributeEstimate;

                /** {@code Evidence.statistic.modelCharacteristic.variable} — a variable adjusted for in the model. */
                @Getter
                @Setter
                @Accessors(chain = true)
                public static class Variable extends BackboneElement {
                    /** 1..1 — a {@code Group} or {@code EvidenceVariable}. */
                    private Reference variableDefinition;

                    /** continuous | dichotomous | ordinal | polychotomous. */
                    private String handling;

                    private List<CodeableConcept> valueCategory;

                    private List<Quantity> valueQuantity;

                    private List<Range> valueRange;

                    public Variable addValueCategory(CodeableConcept c) {
                        this.valueCategory = Lists.add(this.valueCategory, c);
                        return this;
                    }

                    public Variable addValueQuantity(Quantity q) {
                        this.valueQuantity = Lists.add(this.valueQuantity, q);
                        return this;
                    }

                    public Variable addValueRange(Range r) {
                        this.valueRange = Lists.add(this.valueRange, r);
                        return this;
                    }
                }

                public ModelCharacteristic addVariable(Variable v) {
                    this.variable = Lists.add(this.variable, v);
                    return this;
                }

                public ModelCharacteristic addAttributeEstimate(AttributeEstimate a) {
                    this.attributeEstimate = Lists.add(this.attributeEstimate, a);
                    return this;
                }
            }

            public Statistic addNote(Annotation n) {
                this.note = Lists.add(this.note, n);
                return this;
            }

            public Statistic addAttributeEstimate(AttributeEstimate a) {
                this.attributeEstimate = Lists.add(this.attributeEstimate, a);
                return this;
            }

            public Statistic addModelCharacteristic(ModelCharacteristic m) {
                this.modelCharacteristic = Lists.add(this.modelCharacteristic, m);
                return this;
            }
        }

        /**
         * {@code Evidence.certainty} — a GRADE-style rating; the overall entry carries the domain
         * ratings as {@link #subcomponent}s.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Certainty extends BackboneElement {
            private String description;

            private List<Annotation> note;

            /** A {@code certainty-type} code: Overall, RiskOfBias, Inconsistency, Indirectness, …. */
            private CodeableConcept type;

            /** A {@code certainty-rating} code: high … very-low, no-concern … extremely-serious-concern. */
            private CodeableConcept rating;

            private String rater;

            private List<Certainty> subcomponent;

            public Certainty addNote(Annotation n) {
                this.note = Lists.add(this.note, n);
                return this;
            }

            public Certainty addSubcomponent(Certainty c) {
                this.subcomponent = Lists.add(this.subcomponent, c);
                return this;
            }
        }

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
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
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
        public R5 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R5 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        public R5 addVariableDefinition(VariableDefinition v) {
            this.variableDefinition = Lists.add(this.variableDefinition, v);
            return this;
        }

        public R5 addStatistic(Statistic s) {
            this.statistic = Lists.add(this.statistic, s);
            return this;
        }

        public R5 addCertainty(Certainty c) {
            this.certainty = Lists.add(this.certainty, c);
            return this;
        }

        public R5 addStudyDesign(CodeableConcept c) {
            this.studyDesign = Lists.add(this.studyDesign, c);
            return this;
        }

        public R5 addRelatedArtifact(RelatedArtifact r) {
            this.relatedArtifact = Lists.add(this.relatedArtifact, r);
            return this;
        }

        @Override
        public List<ValidationError> validate(TerminologyClient tc) {
            List<ValidationError> errors = new ArrayList<>();
            if (getName() != null && !NAME_PATTERN.matcher(getName()).matches()) {
                errors.add(new ValidationError(
                        "name", "cnl-0", "Evidence.name should match ^[A-Z]([A-Za-z0-9_]){1,254}$"));
            }
            if (citeAsReference != null && citeAsMarkdown != null) {
                errors.add(new ValidationError(
                        "citeAs",
                        "citeAs-choice",
                        "Evidence may carry at most one of citeAsReference or citeAsMarkdown"));
            }
            return errors;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addNote(Annotation n) {
            super.addNote(n);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Evidence", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "citeAs",
        "status",
        "experimental",
        "date",
        "approvalDate",
        "lastReviewDate",
        "author",
        "publisher",
        "contact",
        "recorder",
        "editor",
        "reviewer",
        "endorser",
        "useContext",
        "purpose",
        "copyright",
        "copyrightLabel",
        "relatesTo",
        "description",
        "assertion",
        "note",
        "classification",
        "variableDefinition",
        "synthesisType",
        "studyDesign",
        "statistic",
        "certainty"
    })
    public static class R6 extends Evidence {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String citeAs;

        private Boolean experimental;

        private List<ContactDetail> recorder;

        private String purpose;

        private String copyrightLabel;

        private List<RelatesTo> relatesTo;

        private String assertion;

        private List<Classification> classification;

        private List<VariableDefinition> variableDefinition;

        private List<CodeableConcept> synthesisType;

        private List<CodeableConcept> studyDesign;

        private List<Statistic> statistic;

        private List<Certainty> certainty;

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
        public static class Classification extends BackboneElement {
            private CodeableConcept type;

            private List<CodeableReference> classifier;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class VariableDefinition extends BackboneElement {
            private String description;

            private List<Annotation> note;

            private String variableRole;

            private CodeableConcept roleSubtype;

            private String comparatorCategory;

            private Reference observed;

            private Reference intended;

            private CodeableConcept directnessMatch;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Statistic extends BackboneElement {
            private String description;

            private List<Annotation> note;

            private CodeableConcept statisticType;

            private CodeableConcept category;

            private Quantity quantity;

            private Integer numberOfEvents;

            private Integer numberAffected;

            private SampleSize sampleSize;

            private List<AttributeEstimate> attributeEstimate;

            private List<ModelCharacteristic> modelCharacteristic;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class SampleSize extends BackboneElement {
                private String description;

                private List<Annotation> note;

                private Integer numberOfStudies;

                private Integer numberOfParticipants;

                private Integer knownDataCount;

                private Integer numberAnalyzed;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class AttributeEstimate extends BackboneElement {
                private String description;

                private List<Annotation> note;

                private CodeableConcept type;

                private Quantity quantity;

                private BigDecimal level;

                private Range range;

                private List<AttributeEstimate> attributeEstimate;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ModelCharacteristic extends BackboneElement {
                private CodeableConcept code;

                private Quantity valueQuantity;

                private Range valueRange;

                private CodeableConcept valueCodeableConcept;

                private Boolean intended;

                private Boolean applied;

                private List<Variable> variable;

                private List<AttributeEstimate> attribute;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class Variable extends BackboneElement {
                    private Reference variableDefinition;

                    private CodeableConcept handling;

                    private List<CodeableConcept> valueCategory;

                    private List<Quantity> valueQuantity;

                    private List<Range> valueRange;
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Certainty extends BackboneElement {
            private String description;

            private List<Annotation> note;

            private CodeableConcept type;

            private CodeableConcept rating;

            private List<String> rater;

            private List<Certainty> subcomponent;
        }

        @Override
        public R6 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setDate(OffsetDateTime date) {
            super.setDate(date);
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
        public R6 setPublisher(String publisher) {
            super.setPublisher(publisher);
            return this;
        }

        @Override
        public R6 setContact(List<ContactDetail> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R6 setAuthor(List<ContactDetail> author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R6 setEditor(List<ContactDetail> editor) {
            super.setEditor(editor);
            return this;
        }

        @Override
        public R6 setReviewer(List<ContactDetail> reviewer) {
            super.setReviewer(reviewer);
            return this;
        }

        @Override
        public R6 setEndorser(List<ContactDetail> endorser) {
            super.setEndorser(endorser);
            return this;
        }

        @Override
        public R6 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R6 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addNote(Annotation n) {
            super.addNote(n);
            return this;
        }
    }
}
