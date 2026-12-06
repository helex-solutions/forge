package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.DataRequirement;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.ParameterDefinition;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Library — a container for knowledge assets: CQL logic, model definitions, asset
 * collections. A {@code PlanDefinition.library} canonical points at one of these.
 *
 * <p>Hand-written in FHIR <b>R5</b> shape, one class, no R4 variant: {@code versionAlgorithm[x]},
 * {@code subject[x]}, {@code copyrightLabel}; {@code parameter}, {@code dataRequirement} and
 * {@code content} keep their typed datatypes. Companion {@link Libraries} builds a
 * {@code text/cql} logic library from CQL source.
 *
 * <p>See https://hl7.org/fhir/R5/library.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Library")
public abstract class Library extends DomainResource {
    private String url;

    private List<Identifier> identifier;

    private String version;

    private String name;

    private String title;

    private String subtitle;

    /** draft | active | retired | unknown (1..1). */
    private String status;

    private Boolean experimental;

    /** logic-library | model-definition | asset-collection | module-definition (1..1). */
    private CodeableConcept type;

    private CodeableConcept subjectCodeableConcept;

    /** A {@code Group}. */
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

    private List<ParameterDefinition> parameter;

    private List<DataRequirement> dataRequirement;

    private List<Attachment> content;

    public Library addParameter(ParameterDefinition p) {
        this.parameter = Lists.add(this.parameter, p);
        return this;
    }

    public Library addDataRequirement(DataRequirement d) {
        this.dataRequirement = Lists.add(this.dataRequirement, d);
        return this;
    }

    public Library addContent(Attachment a) {
        this.content = Lists.add(this.content, a);
        return this;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Library", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "name",
        "title",
        "subtitle",
        "status",
        "experimental",
        "type",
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
        "parameter",
        "dataRequirement",
        "content"
    })
    public static class R4 extends Library {
        private List<RelatedArtifact.R4> relatedArtifact;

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
        public R4 setType(CodeableConcept type) {
            super.setType(type);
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
        public R4 setParameter(List<ParameterDefinition> parameter) {
            super.setParameter(parameter);
            return this;
        }

        @Override
        public R4 setDataRequirement(List<DataRequirement> dataRequirement) {
            super.setDataRequirement(dataRequirement);
            return this;
        }

        @Override
        public R4 setContent(List<Attachment> content) {
            super.setContent(content);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addParameter(ParameterDefinition p) {
            super.addParameter(p);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addDataRequirement(DataRequirement d) {
            super.addDataRequirement(d);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addContent(Attachment a) {
            super.addContent(a);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Library", fhirVersion = "5.0.0")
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
        "type",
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
        "parameter",
        "dataRequirement",
        "content"
    })
    public static class R5 extends Library {

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String copyrightLabel;

        private List<RelatedArtifact> relatedArtifact;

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
        public R5 setType(CodeableConcept type) {
            super.setType(type);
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
        public R5 setParameter(List<ParameterDefinition> parameter) {
            super.setParameter(parameter);
            return this;
        }

        @Override
        public R5 setDataRequirement(List<DataRequirement> dataRequirement) {
            super.setDataRequirement(dataRequirement);
            return this;
        }

        @Override
        public R5 setContent(List<Attachment> content) {
            super.setContent(content);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addParameter(ParameterDefinition p) {
            super.addParameter(p);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addDataRequirement(DataRequirement d) {
            super.addDataRequirement(d);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R5 addContent(Attachment a) {
            super.addContent(a);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Library", fhirVersion = "6.0.0-snapshot1")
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
        "type",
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
        "parameter",
        "dataRequirement",
        "content"
    })
    public static class R6 extends Library {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String copyrightLabel;

        private List<RelatedArtifact> relatedArtifact;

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
        public R6 setType(CodeableConcept type) {
            super.setType(type);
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
        public R6 setParameter(List<ParameterDefinition> parameter) {
            super.setParameter(parameter);
            return this;
        }

        @Override
        public R6 setDataRequirement(List<DataRequirement> dataRequirement) {
            super.setDataRequirement(dataRequirement);
            return this;
        }

        @Override
        public R6 setContent(List<Attachment> content) {
            super.setContent(content);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addParameter(ParameterDefinition p) {
            super.addParameter(p);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addDataRequirement(DataRequirement d) {
            super.addDataRequirement(d);
            return this;
        }

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addContent(Attachment a) {
            super.addContent(a);
            return this;
        }
    }
}
