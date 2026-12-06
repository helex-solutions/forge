package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Age;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Dosage;
import org.helex.forge.datatype.DosageDetails;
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
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR ActivityDefinition — the definition of a single activity a {@code PlanDefinition.action}
 * can point at through {@code definitionCanonical}: a request to perform (the CPG IG's
 * {@code CPG*Activity} profiles select the {@code kind}).
 *
 * <p>Hand-written in FHIR <b>R5</b> shape, one class, no R4 variant: {@code versionAlgorithm[x]},
 * {@code subject[x]}, {@code copyrightLabel}, {@code timing[x]} (Timing / Age / Range / Duration),
 * {@code asNeeded[x]}, {@code location} as a {@link CodeableReference}, typed {@link Participant}
 * and {@link DynamicValue}, {@code product[x]}, and the three {@code *Requirement} lists as
 * canonical URLs (R4 carried {@code Reference}s there).
 *
 * <p>See https://hl7.org/fhir/R5/activitydefinition.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ActivityDefinition")
public abstract class ActivityDefinition extends DomainResource {
    private String url;

    private List<Identifier> identifier;

    private String version;

    private String name;

    private String title;

    private String subtitle;

    /** draft | active | retired | unknown. */
    private String status;

    private Boolean experimental;

    private CodeableConcept subjectCodeableConcept;

    private Reference subjectReference;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    private String publisher;

    private List<ContactDetail> contact;

    private String description;

    private List<UsageContext> useContext;

    private List<CodeableConcept> jurisdiction;

    private String purpose;

    private String usage;

    private String copyright;

    private LocalDate approvalDate;

    private LocalDate lastReviewDate;

    private Period effectivePeriod;

    private List<CodeableConcept> topic;

    private List<ContactDetail> author;

    private List<ContactDetail> editor;

    private List<ContactDetail> reviewer;

    private List<ContactDetail> endorser;

    /** Canonical URLs of the {@code Library} resources the definition's logic lives in. */
    private List<String> library;

    /** The request resource type this definition produces (e.g. {@code MedicationRequest}). */
    private String kind;

    /** Canonical URL of the {@code StructureDefinition} the produced resource conforms to. */
    private String profile;

    private CodeableConcept code;

    /** proposal | plan | directive | order | original-order | … */
    private String intent;

    /** routine | urgent | asap | stat. */
    private String priority;

    private Boolean doNotPerform;

    private Timing timingTiming;
    private Age timingAge;
    private Range timingRange;
    private Duration timingDuration;

    private Reference productReference;

    private CodeableConcept productCodeableConcept;

    private Quantity quantity;

    private List<CodeableConcept> bodySite;

    /** Canonical URL of a {@code StructureMap}. */
    private String transform;

    private List<DynamicValue> dynamicValue;

    public abstract List<? extends Participant> getParticipant();

    /**
     * {@code ActivityDefinition.dynamicValue} — a computed element of the produced resource;
     * {@code path} and {@code expression} are both 1..1 in R5.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class DynamicValue extends BackboneElement {
        private String path;

        private Expression expression;
    }

    /** {@code ActivityDefinition.participant} — who should perform the activity. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Participant extends BackboneElement {
        /**
         * careteam | device | group | healthcareservice | location | organization | patient |
         * practitioner | practitionerrole | relatedperson.
         */
        private String type;

        private CodeableConcept role;
    }

    public ActivityDefinition addDynamicValue(DynamicValue d) {
        this.dynamicValue = Lists.add(this.dynamicValue, d);
        return this;
    }

    public ActivityDefinition addLibrary(String canonical) {
        this.library = Lists.add(this.library, canonical);
        return this;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ActivityDefinition", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "name",
        "title",
        "subtitle",
        "status",
        "experimental",
        "subjectCodeableConcept",
        "subjectReference",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "usage",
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
        "library",
        "kind",
        "profile",
        "code",
        "intent",
        "priority",
        "doNotPerform",
        "timingTiming",
        "timingDateTime",
        "timingAge",
        "timingPeriod",
        "timingRange",
        "timingDuration",
        "location",
        "participant",
        "productReference",
        "productCodeableConcept",
        "quantity",
        "dosage",
        "bodySite",
        "specimenRequirement",
        "observationRequirement",
        "observationResultRequirement",
        "transform",
        "dynamicValue"
    })
    public static class R4 extends ActivityDefinition {
        private List<RelatedArtifact.R4> relatedArtifact;

        private OffsetDateTime timingDateTime;

        private Period timingPeriod;

        private Reference location;

        private List<Participant> participant;

        private List<Dosage.R4> dosage;

        private List<Reference> specimenRequirement;

        private List<Reference> observationRequirement;

        private List<Reference> observationResultRequirement;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "role"})
        public static class Participant extends ActivityDefinition.Participant {

            @Override
            public Participant setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public Participant setRole(CodeableConcept role) {
                super.setRole(role);
                return this;
            }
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
        public R4 setSubtitle(String subtitle) {
            super.setSubtitle(subtitle);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setExperimental(Boolean experimental) {
            super.setExperimental(experimental);
            return this;
        }

        @Override
        public R4 setSubjectCodeableConcept(CodeableConcept subjectCodeableConcept) {
            super.setSubjectCodeableConcept(subjectCodeableConcept);
            return this;
        }

        @Override
        public R4 setSubjectReference(Reference subjectReference) {
            super.setSubjectReference(subjectReference);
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
        public R4 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R4 setJurisdiction(List<CodeableConcept> jurisdiction) {
            super.setJurisdiction(jurisdiction);
            return this;
        }

        @Override
        public R4 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R4 setUsage(String usage) {
            super.setUsage(usage);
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
        public R4 setTopic(List<CodeableConcept> topic) {
            super.setTopic(topic);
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
        public R4 setLibrary(List<String> library) {
            super.setLibrary(library);
            return this;
        }

        @Override
        public R4 setKind(String kind) {
            super.setKind(kind);
            return this;
        }

        @Override
        public R4 setProfile(String profile) {
            super.setProfile(profile);
            return this;
        }

        @Override
        public R4 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setIntent(String intent) {
            super.setIntent(intent);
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
        public R4 setTimingTiming(Timing timingTiming) {
            super.setTimingTiming(timingTiming);
            return this;
        }

        @Override
        public R4 setTimingAge(Age timingAge) {
            super.setTimingAge(timingAge);
            return this;
        }

        @Override
        public R4 setTimingRange(Range timingRange) {
            super.setTimingRange(timingRange);
            return this;
        }

        @Override
        public R4 setTimingDuration(Duration timingDuration) {
            super.setTimingDuration(timingDuration);
            return this;
        }

        @Override
        public R4 setProductReference(Reference productReference) {
            super.setProductReference(productReference);
            return this;
        }

        @Override
        public R4 setProductCodeableConcept(CodeableConcept productCodeableConcept) {
            super.setProductCodeableConcept(productCodeableConcept);
            return this;
        }

        @Override
        public R4 setQuantity(Quantity quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R4 setBodySite(List<CodeableConcept> bodySite) {
            super.setBodySite(bodySite);
            return this;
        }

        @Override
        public R4 setTransform(String transform) {
            super.setTransform(transform);
            return this;
        }

        @Override
        public R4 setDynamicValue(List<DynamicValue> dynamicValue) {
            super.setDynamicValue(dynamicValue);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addDynamicValue(DynamicValue d) {
            super.addDynamicValue(d);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addLibrary(String canonical) {
            super.addLibrary(canonical);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ActivityDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "subtitle",
        "status",
        "experimental",
        "subjectCodeableConcept",
        "subjectReference",
        "subjectCanonical",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "usage",
        "copyright",
        "copyrightLabel",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "topic",
        "author",
        "editor",
        "reviewer",
        "endorser",
        "relatedArtifact",
        "library",
        "kind",
        "profile",
        "code",
        "intent",
        "priority",
        "doNotPerform",
        "timingTiming",
        "timingAge",
        "timingRange",
        "timingDuration",
        "asNeededBoolean",
        "asNeededCodeableConcept",
        "location",
        "participant",
        "productReference",
        "productCodeableConcept",
        "quantity",
        "dosage",
        "bodySite",
        "specimenRequirement",
        "observationRequirement",
        "observationResultRequirement",
        "transform",
        "dynamicValue"
    })
    public static class R5 extends ActivityDefinition {

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        /** Canonical URL of an {@code EvidenceVariable}. */
        private String subjectCanonical;

        private String copyrightLabel;

        private List<RelatedArtifact> relatedArtifact;

        private Boolean asNeededBoolean;

        private CodeableConcept asNeededCodeableConcept;

        /** A {@code Location}. */
        private CodeableReference location;

        private List<Participant> participant;

        private List<Dosage> dosage;

        /** Canonical URLs of {@code SpecimenDefinition}s. */
        private List<String> specimenRequirement;

        /** Canonical URLs of {@code ObservationDefinition}s. */
        private List<String> observationRequirement;

        /** Canonical URLs of {@code ObservationDefinition}s. */
        private List<String> observationResultRequirement;

        /** {@code ActivityDefinition.participant} — who should perform the activity. */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "typeCanonical", "typeReference", "role", "function"})
        public static class Participant extends ActivityDefinition.Participant {

            /** Canonical URL of a {@code CapabilityStatement}. */
            private String typeCanonical;

            private Reference typeReference;

            private CodeableConcept function;

            @Override
            public Participant setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public Participant setRole(CodeableConcept role) {
                super.setRole(role);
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
        public R5 setSubtitle(String subtitle) {
            super.setSubtitle(subtitle);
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
        public R5 setSubjectCodeableConcept(CodeableConcept subjectCodeableConcept) {
            super.setSubjectCodeableConcept(subjectCodeableConcept);
            return this;
        }

        @Override
        public R5 setSubjectReference(Reference subjectReference) {
            super.setSubjectReference(subjectReference);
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
        public R5 setUsage(String usage) {
            super.setUsage(usage);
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
        public R5 setTopic(List<CodeableConcept> topic) {
            super.setTopic(topic);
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
        public R5 setLibrary(List<String> library) {
            super.setLibrary(library);
            return this;
        }

        @Override
        public R5 setKind(String kind) {
            super.setKind(kind);
            return this;
        }

        @Override
        public R5 setProfile(String profile) {
            super.setProfile(profile);
            return this;
        }

        @Override
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setIntent(String intent) {
            super.setIntent(intent);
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
        public R5 setTimingTiming(Timing timingTiming) {
            super.setTimingTiming(timingTiming);
            return this;
        }

        @Override
        public R5 setTimingAge(Age timingAge) {
            super.setTimingAge(timingAge);
            return this;
        }

        @Override
        public R5 setTimingRange(Range timingRange) {
            super.setTimingRange(timingRange);
            return this;
        }

        @Override
        public R5 setTimingDuration(Duration timingDuration) {
            super.setTimingDuration(timingDuration);
            return this;
        }

        @Override
        public R5 setProductReference(Reference productReference) {
            super.setProductReference(productReference);
            return this;
        }

        @Override
        public R5 setProductCodeableConcept(CodeableConcept productCodeableConcept) {
            super.setProductCodeableConcept(productCodeableConcept);
            return this;
        }

        @Override
        public R5 setQuantity(Quantity quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R5 setBodySite(List<CodeableConcept> bodySite) {
            super.setBodySite(bodySite);
            return this;
        }

        @Override
        public R5 setTransform(String transform) {
            super.setTransform(transform);
            return this;
        }

        @Override
        public R5 setDynamicValue(List<DynamicValue> dynamicValue) {
            super.setDynamicValue(dynamicValue);
            return this;
        }

        public R5 addParticipant(Participant p) {
            this.participant = Lists.add(this.participant, p);
            return this;
        }

        public R5 addDosage(Dosage d) {
            this.dosage = Lists.add(this.dosage, d);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addDynamicValue(DynamicValue d) {
            super.addDynamicValue(d);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addLibrary(String canonical) {
            super.addLibrary(canonical);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ActivityDefinition", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "subtitle",
        "status",
        "experimental",
        "subjectCodeableConcept",
        "subjectReference",
        "subjectCanonical",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "usage",
        "copyright",
        "copyrightLabel",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "topic",
        "author",
        "editor",
        "reviewer",
        "endorser",
        "relatedArtifact",
        "library",
        "kind",
        "profile",
        "code",
        "intent",
        "priority",
        "doNotPerform",
        "timingTiming",
        "timingAge",
        "timingRange",
        "timingDuration",
        "timingRelativeTime",
        "asNeededBoolean",
        "asNeededCodeableConcept",
        "location",
        "participant",
        "productReference",
        "productCodeableConcept",
        "quantity",
        "dosageInstruction",
        "bodySite",
        "specimenRequirement",
        "observationRequirement",
        "observationResultRequirement",
        "transform",
        "dynamicValue"
    })
    public static class R6 extends ActivityDefinition {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String subjectCanonical;

        private String copyrightLabel;

        private List<RelatedArtifact> relatedArtifact;

        private RelativeTime timingRelativeTime;

        private Boolean asNeededBoolean;

        private CodeableConcept asNeededCodeableConcept;

        private CodeableReference location;

        private List<Participant> participant;

        private DosageDetails dosageInstruction;

        private List<String> specimenRequirement;

        private List<String> observationRequirement;

        private List<String> observationResultRequirement;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "typeCanonical", "typeReference", "role", "function"})
        public static class Participant extends ActivityDefinition.Participant {
            private String typeCanonical;

            private Reference typeReference;

            private CodeableConcept function;

            @Override
            public Participant setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public Participant setRole(CodeableConcept role) {
                super.setRole(role);
                return this;
            }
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
        public R6 setSubtitle(String subtitle) {
            super.setSubtitle(subtitle);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setExperimental(Boolean experimental) {
            super.setExperimental(experimental);
            return this;
        }

        @Override
        public R6 setSubjectCodeableConcept(CodeableConcept subjectCodeableConcept) {
            super.setSubjectCodeableConcept(subjectCodeableConcept);
            return this;
        }

        @Override
        public R6 setSubjectReference(Reference subjectReference) {
            super.setSubjectReference(subjectReference);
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
        public R6 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R6 setJurisdiction(List<CodeableConcept> jurisdiction) {
            super.setJurisdiction(jurisdiction);
            return this;
        }

        @Override
        public R6 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R6 setUsage(String usage) {
            super.setUsage(usage);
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
        public R6 setTopic(List<CodeableConcept> topic) {
            super.setTopic(topic);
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
        public R6 setLibrary(List<String> library) {
            super.setLibrary(library);
            return this;
        }

        @Override
        public R6 setKind(String kind) {
            super.setKind(kind);
            return this;
        }

        @Override
        public R6 setProfile(String profile) {
            super.setProfile(profile);
            return this;
        }

        @Override
        public R6 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setIntent(String intent) {
            super.setIntent(intent);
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
        public R6 setTimingTiming(Timing timingTiming) {
            super.setTimingTiming(timingTiming);
            return this;
        }

        @Override
        public R6 setTimingAge(Age timingAge) {
            super.setTimingAge(timingAge);
            return this;
        }

        @Override
        public R6 setTimingRange(Range timingRange) {
            super.setTimingRange(timingRange);
            return this;
        }

        @Override
        public R6 setTimingDuration(Duration timingDuration) {
            super.setTimingDuration(timingDuration);
            return this;
        }

        @Override
        public R6 setProductReference(Reference productReference) {
            super.setProductReference(productReference);
            return this;
        }

        @Override
        public R6 setProductCodeableConcept(CodeableConcept productCodeableConcept) {
            super.setProductCodeableConcept(productCodeableConcept);
            return this;
        }

        @Override
        public R6 setQuantity(Quantity quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R6 setBodySite(List<CodeableConcept> bodySite) {
            super.setBodySite(bodySite);
            return this;
        }

        @Override
        public R6 setTransform(String transform) {
            super.setTransform(transform);
            return this;
        }

        @Override
        public R6 setDynamicValue(List<DynamicValue> dynamicValue) {
            super.setDynamicValue(dynamicValue);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addDynamicValue(DynamicValue d) {
            super.addDynamicValue(d);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addLibrary(String canonical) {
            super.addLibrary(canonical);
            return this;
        }
    }
}
