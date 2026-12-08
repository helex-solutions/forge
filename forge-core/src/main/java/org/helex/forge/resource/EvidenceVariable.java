package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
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
import org.helex.forge.datatype.DataRequirement;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.RelativeTime;
import org.helex.forge.datatype.Timing;
import org.helex.forge.datatype.TriggerDefinition;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR EvidenceVariable — the definition of one variable of an {@link Evidence}: a population, an
 * exposure, an outcome — as a {@link R5.Characteristic} tree.
 *
 * <p>Hand-written in FHIR <b>R5</b> shape, one class, no R4 variant: {@code versionAlgorithm[x]},
 * {@code shortTitle}, {@code copyrightLabel}, {@code actual}, {@code handling}, typed {@link
 * R5.Category} and the recursive {@link R5.Characteristic} ({@code definition*} slots, {@link
 * R5.Characteristic.ByTypeAndValue}, {@link R5.Characteristic.ByCombination} with nested
 * characteristics, {@code instances[x]}, {@code duration[x]}, {@link
 * R5.Characteristic.TimeFromEvent}).
 * The R4-only {@code subtitle}, {@code jurisdiction} and {@code topic} are not in the R5 definition
 * and are gone. R4 wire output is an edge conversion in the consumer, not a second model.
 *
 * <p>Validation ({@link Validatable}): {@code cnl-0} name regex.
 *
 * <p>See https://hl7.org/fhir/R5/evidencevariable.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EvidenceVariable")
public abstract class EvidenceVariable extends DomainResource implements Validatable {

    private String url;

    private List<Identifier> identifier;

    private String version;

    private String name;

    private String title;

    private String shortTitle;

    /** draft | active | retired | unknown (1..1). */
    private String status;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    private String publisher;

    private List<ContactDetail> contact;

    private String description;

    private List<Annotation> note;

    private List<UsageContext> useContext;

    private String copyright;

    private LocalDate approvalDate;

    private LocalDate lastReviewDate;

    private Period effectivePeriod;

    private List<ContactDetail> author;

    private List<ContactDetail> editor;

    private List<ContactDetail> reviewer;

    private List<ContactDetail> endorser;

    /** cnl-0: usable as a machine identifier (code generation). */
    private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Z]([A-Za-z0-9_]){1,254}$");

    public EvidenceVariable addNote(Annotation n) {
        this.note = Lists.add(this.note, n);
        return this;
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        if (name != null && !NAME_PATTERN.matcher(name).matches()) {
            errors.add(new ValidationError(
                    "name", "cnl-0", "EvidenceVariable.name should match ^[A-Z]([A-Za-z0-9_]){1,254}$"));
        }
        return errors;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EvidenceVariable", fhirVersion = "4.0.1")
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
        "type",
        "characteristic"
    })
    public static class R4 extends EvidenceVariable {
        private String subtitle;

        private List<CodeableConcept> jurisdiction;

        private List<CodeableConcept> topic;

        private List<RelatedArtifact.R4> relatedArtifact;

        private String type;

        private List<Characteristic> characteristic;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Characteristic extends BackboneElement {
            private String description;

            private Reference definitionReference;

            private String definitionCanonical;

            private CodeableConcept definitionCodeableConcept;

            private Expression definitionExpression;

            private DataRequirement definitionDataRequirement;

            private TriggerDefinition definitionTriggerDefinition;

            private List<UsageContext> usageContext;

            private Boolean exclude;

            private OffsetDateTime participantEffectiveDateTime;

            private Period participantEffectivePeriod;

            private Duration participantEffectiveDuration;

            private Timing participantEffectiveTiming;

            private Duration timeFromStart;

            private String groupMeasure;
        }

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
        public R4 setShortTitle(String shortTitle) {
            super.setShortTitle(shortTitle);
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
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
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
        public R4 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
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

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addNote(Annotation n) {
            super.addNote(n);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EvidenceVariable", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "shortTitle",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "note",
        "useContext",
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
        "relatedArtifact",
        "actual",
        "characteristic",
        "handling",
        "category"
    })
    public static class R5 extends EvidenceVariable {

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private Boolean experimental;

        private String purpose;

        private String copyrightLabel;

        private List<RelatedArtifact> relatedArtifact;

        /** Actual (observed) or conceptual (intended) variable. */
        private Boolean actual;

        private List<Characteristic> characteristic;

        /** continuous | dichotomous | ordinal | polychotomous. */
        private String handling;

        private List<Category> category;

        /**
         * {@code EvidenceVariable.characteristic} — one criterion of the variable; recursive through
         * {@link ByCombination#characteristic}. The definition is one of the {@code definition*} slots.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Characteristic extends BackboneElement {
            private String linkId;

            private String description;

            private List<Annotation> note;

            private Boolean exclude;

            /** An {@code EvidenceVariable}, {@code Group} or {@code Evidence}. */
            private Reference definitionReference;

            /** Canonical URL of an {@code EvidenceVariable} or {@code Evidence}. */
            private String definitionCanonical;

            private CodeableConcept definitionCodeableConcept;

            private Expression definitionExpression;

            private String definitionId;

            private ByTypeAndValue definitionByTypeAndValue;

            private ByCombination definitionByCombination;

            private Quantity instancesQuantity;
            private Range instancesRange;

            private Quantity durationQuantity;
            private Range durationRange;

            private List<TimeFromEvent> timeFromEvent;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class DefinitionByTypeAndValue extends BackboneElement {
                private CodeableConcept type;

                private List<CodeableConcept> method;

                private Reference device;

                private CodeableConcept valueCodeableConcept;

                private Boolean valueBoolean;

                private Quantity valueQuantity;

                private Range valueRange;

                private Reference valueReference;

                private String valueId;

                private CodeableConcept offset;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class DefinitionByCombination extends BackboneElement {
                private String code;

                private Integer threshold;

                private List<Characteristic> characteristic;
            }

            /** {@code EvidenceVariable.characteristic.timeFromEvent} — when the criterion holds relative to an event. */
            @Getter
            @Setter
            @Accessors(chain = true)
            public static class TimeFromEvent extends BackboneElement {
                private String description;

                private List<Annotation> note;

                private CodeableConcept eventCodeableConcept;
                private Reference eventReference;

                @JsonFormat(shape = JsonFormat.Shape.STRING)
                private OffsetDateTime eventDateTime;

                private String eventId;

                private Quantity quantity;

                private Range range;

                public TimeFromEvent addNote(Annotation n) {
                    this.note = Lists.add(this.note, n);
                    return this;
                }
            }

            public Characteristic addNote(Annotation n) {
                this.note = Lists.add(this.note, n);
                return this;
            }

            public Characteristic addTimeFromEvent(TimeFromEvent t) {
                this.timeFromEvent = Lists.add(this.timeFromEvent, t);
                return this;
            }

            /**
             * {@code EvidenceVariable.characteristic.definitionByTypeAndValue} — a type (what is
             * measured) and its {@code value[x]}, one field per slot.
             */
            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ByTypeAndValue extends BackboneElement {
                /** 1..1. */
                private CodeableConcept type;

                private List<CodeableConcept> method;

                /** A {@code Device} or {@code DeviceMetric}. */
                private Reference device;

                private CodeableConcept valueCodeableConcept;
                private Boolean valueBoolean;
                private Quantity valueQuantity;
                private Range valueRange;
                private Reference valueReference;
                private String valueId;

                private CodeableConcept offset;

                public ByTypeAndValue addMethod(CodeableConcept m) {
                    this.method = Lists.add(this.method, m);
                    return this;
                }
            }

            /**
             * {@code EvidenceVariable.characteristic.definitionByCombination} — all-of | any-of |
             * at-least | at-most | except-subset | statistical | net-effect | dataset over nested
             * characteristics.
             */
            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ByCombination extends BackboneElement {
                /** 1..1. */
                private String code;

                private Integer threshold;

                /** 1..*. */
                private List<Characteristic> characteristic;

                public ByCombination addCharacteristic(Characteristic c) {
                    this.characteristic = Lists.add(this.characteristic, c);
                    return this;
                }
            }
        }

        /** {@code EvidenceVariable.category} — a grouping of a categorical variable's values. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Category extends BackboneElement {
            private String name;

            private CodeableConcept valueCodeableConcept;
            private Quantity valueQuantity;
            private Range valueRange;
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
        public R5 setShortTitle(String shortTitle) {
            super.setShortTitle(shortTitle);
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
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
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

        public R5 addCharacteristic(Characteristic c) {
            this.characteristic = Lists.add(this.characteristic, c);
            return this;
        }

        public R5 addCategory(Category c) {
            this.category = Lists.add(this.category, c);
            return this;
        }

        public R5 addRelatedArtifact(RelatedArtifact r) {
            this.relatedArtifact = Lists.add(this.relatedArtifact, r);
            return this;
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EvidenceVariable", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "shortTitle",
        "citeAs",
        "status",
        "experimental",
        "date",
        "author",
        "publisher",
        "contact",
        "recorder",
        "editor",
        "reviewer",
        "endorser",
        "description",
        "note",
        "useContext",
        "purpose",
        "copyright",
        "copyrightLabel",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "relatesTo",
        "actual",
        "definition",
        "definitionModifier",
        "handling",
        "category",
        "conditional",
        "classifier",
        "dataStorage",
        "timing",
        "period",
        "constraint",
        "missingDataMeaning",
        "unacceptableDataHandling"
    })
    public static class R6 extends EvidenceVariable {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String citeAs;

        private Boolean experimental;

        private List<ContactDetail> recorder;

        private String purpose;

        private String copyrightLabel;

        private List<RelatesTo> relatesTo;

        private Boolean actual;

        private CodeableReference definition;

        private List<DefinitionModifier> definitionModifier;

        private CodeableConcept handling;

        private List<Category> category;

        private Expression conditional;

        private List<CodeableConcept> classifier;

        private List<DataStorage> dataStorage;

        private RelativeTime timing;

        private Period period;

        private List<Constraint> constraint;

        private List<CodeableConcept> missingDataMeaning;

        private List<CodeableConcept> unacceptableDataHandling;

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
        public static class DefinitionModifier extends BackboneElement {
            private CodeableConcept code;

            private CodeableConcept valueCodeableConcept;

            private Boolean valueBoolean;

            private Quantity valueQuantity;

            private Range valueRange;

            private Period valuePeriod;

            private RelativeTime valueRelativeTime;

            private Reference valueReference;

            private Expression valueExpression;

            private String valueUri;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Category extends BackboneElement {
            private String name;

            private CodeableConcept valueCodeableConcept;

            private Quantity valueQuantity;

            private Range valueRange;

            private Reference valueReference;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class DataStorage extends BackboneElement {
            private CodeableConcept datatype;

            private String path;

            private String delimiter;

            private List<DataStorage> component;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Constraint extends BackboneElement {
            private CodeableConcept conditional;

            private Quantity minimumQuantity;

            private Quantity maximumQuantity;

            private OffsetDateTime earliestDateTime;

            private OffsetDateTime latestDateTime;

            private Integer minimumStringLength;

            private Integer maximumStringLength;

            private CodeableConcept code;

            private Expression expression;

            private Reference expectedValueSet;

            private Reference expectedUnitsValueSet;

            private Boolean anyValueAllowed;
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
        public R6 setShortTitle(String shortTitle) {
            super.setShortTitle(shortTitle);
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
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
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
        public R6 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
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

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addNote(Annotation n) {
            super.addNote(n);
            return this;
        }
    }
}
