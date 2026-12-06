package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DiagnosticReport")
public abstract class DiagnosticReport extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private String status;

    private List<CodeableConcept> category;

    private CodeableConcept code;

    private Reference subject;

    private Reference encounter;

    private OffsetDateTime effectiveDateTime;

    private Period effectivePeriod;

    private OffsetDateTime issued;

    private List<Reference> performer;

    private List<Reference> resultsInterpreter;

    private List<Reference> specimen;

    private List<Reference> result;

    private List<Media> media;

    private String conclusion;

    private List<Attachment> presentedForm;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Media extends BackboneElement {
        private String comment;

        private Reference link;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DiagnosticReport", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "status",
        "category",
        "code",
        "subject",
        "encounter",
        "effectiveDateTime",
        "effectivePeriod",
        "issued",
        "performer",
        "resultsInterpreter",
        "specimen",
        "result",
        "imagingStudy",
        "media",
        "conclusion",
        "conclusionCode",
        "presentedForm"
    })
    public static class R4 extends DiagnosticReport {
        private List<Reference> imagingStudy;

        private List<CodeableConcept> conclusionCode;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R4 setEffectiveDateTime(OffsetDateTime effectiveDateTime) {
            super.setEffectiveDateTime(effectiveDateTime);
            return this;
        }

        @Override
        public R4 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Override
        public R4 setIssued(OffsetDateTime issued) {
            super.setIssued(issued);
            return this;
        }

        @Override
        public R4 setPerformer(List<Reference> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R4 setResultsInterpreter(List<Reference> resultsInterpreter) {
            super.setResultsInterpreter(resultsInterpreter);
            return this;
        }

        @Override
        public R4 setSpecimen(List<Reference> specimen) {
            super.setSpecimen(specimen);
            return this;
        }

        @Override
        public R4 setResult(List<Reference> result) {
            super.setResult(result);
            return this;
        }

        @Override
        public R4 setMedia(List<Media> media) {
            super.setMedia(media);
            return this;
        }

        @Override
        public R4 setConclusion(String conclusion) {
            super.setConclusion(conclusion);
            return this;
        }

        @Override
        public R4 setPresentedForm(List<Attachment> presentedForm) {
            super.setPresentedForm(presentedForm);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DiagnosticReport", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "basedOn",
        "status",
        "category",
        "code",
        "subject",
        "encounter",
        "effectiveDateTime",
        "effectivePeriod",
        "issued",
        "performer",
        "resultsInterpreter",
        "specimen",
        "result",
        "note",
        "study",
        "supportingInfo",
        "media",
        "composition",
        "conclusion",
        "conclusionCode",
        "presentedForm"
    })
    public static class R5 extends DiagnosticReport {
        private List<Annotation> note;

        private List<Reference> study;

        private List<SupportingInfo> supportingInfo;

        private Reference composition;

        private List<CodeableConcept> conclusionCode;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R5 setEffectiveDateTime(OffsetDateTime effectiveDateTime) {
            super.setEffectiveDateTime(effectiveDateTime);
            return this;
        }

        @Override
        public R5 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Override
        public R5 setIssued(OffsetDateTime issued) {
            super.setIssued(issued);
            return this;
        }

        @Override
        public R5 setPerformer(List<Reference> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R5 setResultsInterpreter(List<Reference> resultsInterpreter) {
            super.setResultsInterpreter(resultsInterpreter);
            return this;
        }

        @Override
        public R5 setSpecimen(List<Reference> specimen) {
            super.setSpecimen(specimen);
            return this;
        }

        @Override
        public R5 setResult(List<Reference> result) {
            super.setResult(result);
            return this;
        }

        @Override
        public R5 setMedia(List<Media> media) {
            super.setMedia(media);
            return this;
        }

        @Override
        public R5 setConclusion(String conclusion) {
            super.setConclusion(conclusion);
            return this;
        }

        @Override
        public R5 setPresentedForm(List<Attachment> presentedForm) {
            super.setPresentedForm(presentedForm);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SupportingInfo extends BackboneElement {
            private CodeableConcept type;

            private Reference reference;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DiagnosticReport", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "status",
        "statusReason",
        "category",
        "code",
        "subject",
        "relatesTo",
        "encounter",
        "effectiveDateTime",
        "effectivePeriod",
        "issued",
        "procedure",
        "performer",
        "resultsInterpreter",
        "specimen",
        "result",
        "note",
        "study",
        "supportingInfo",
        "media",
        "composition",
        "conclusion",
        "conclusionCode",
        "recommendation",
        "presentedForm",
        "communication",
        "comparison"
    })
    public static class R6 extends DiagnosticReport {
        private CodeableConcept statusReason;

        private List<RelatedArtifact> relatesTo;

        private List<Reference> procedure;

        private List<Annotation> note;

        private List<Reference> study;

        private List<SupportingInfo> supportingInfo;

        private Reference composition;

        private List<CodeableReference> conclusionCode;

        private List<CodeableReference> recommendation;

        private List<Reference> communication;

        private Reference comparison;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R6 setEffectiveDateTime(OffsetDateTime effectiveDateTime) {
            super.setEffectiveDateTime(effectiveDateTime);
            return this;
        }

        @Override
        public R6 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Override
        public R6 setIssued(OffsetDateTime issued) {
            super.setIssued(issued);
            return this;
        }

        @Override
        public R6 setPerformer(List<Reference> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R6 setResultsInterpreter(List<Reference> resultsInterpreter) {
            super.setResultsInterpreter(resultsInterpreter);
            return this;
        }

        @Override
        public R6 setSpecimen(List<Reference> specimen) {
            super.setSpecimen(specimen);
            return this;
        }

        @Override
        public R6 setResult(List<Reference> result) {
            super.setResult(result);
            return this;
        }

        @Override
        public R6 setMedia(List<Media> media) {
            super.setMedia(media);
            return this;
        }

        @Override
        public R6 setConclusion(String conclusion) {
            super.setConclusion(conclusion);
            return this;
        }

        @Override
        public R6 setPresentedForm(List<Attachment> presentedForm) {
            super.setPresentedForm(presentedForm);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SupportingInfo extends BackboneElement {
            private CodeableConcept type;

            private Reference reference;
        }
    }
}
