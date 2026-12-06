package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Age;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.FhirDateTime;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Condition")
public abstract class Condition extends DomainResource {
    private List<Identifier> identifier;

    private CodeableConcept clinicalStatus;

    private CodeableConcept verificationStatus;

    private List<CodeableConcept> category;

    private CodeableConcept severity;

    private CodeableConcept code;

    private Reference subject;

    private Reference encounter;

    private FhirDateTime onsetDateTime;

    private Age onsetAge;

    private Period onsetPeriod;

    private Range onsetRange;

    private String onsetString;

    private OffsetDateTime abatementDateTime;

    private Age abatementAge;

    private Period abatementPeriod;

    private Range abatementRange;

    private String abatementString;

    private OffsetDateTime recordedDate;

    private List<Stage> stage;

    private List<Annotation> note;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Stage extends BackboneElement {
        private CodeableConcept summary;

        private List<Reference> assessment;

        private CodeableConcept type;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Condition", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "clinicalStatus",
        "verificationStatus",
        "category",
        "severity",
        "code",
        "bodySite",
        "subject",
        "encounter",
        "onsetDateTime",
        "onsetAge",
        "onsetPeriod",
        "onsetRange",
        "onsetString",
        "abatementDateTime",
        "abatementAge",
        "abatementPeriod",
        "abatementRange",
        "abatementString",
        "recordedDate",
        "recorder",
        "asserter",
        "stage",
        "evidence",
        "note"
    })
    public static class R4 extends Condition {
        private List<CodeableConcept> bodySite;

        private Reference recorder;

        private Reference asserter;

        private List<Evidence> evidence;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setClinicalStatus(CodeableConcept clinicalStatus) {
            super.setClinicalStatus(clinicalStatus);
            return this;
        }

        @Override
        public R4 setVerificationStatus(CodeableConcept verificationStatus) {
            super.setVerificationStatus(verificationStatus);
            return this;
        }

        @Override
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setSeverity(CodeableConcept severity) {
            super.setSeverity(severity);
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
        public R4 setOnsetDateTime(FhirDateTime onsetDateTime) {
            super.setOnsetDateTime(onsetDateTime);
            return this;
        }

        @Override
        public R4 setOnsetAge(Age onsetAge) {
            super.setOnsetAge(onsetAge);
            return this;
        }

        @Override
        public R4 setOnsetPeriod(Period onsetPeriod) {
            super.setOnsetPeriod(onsetPeriod);
            return this;
        }

        @Override
        public R4 setOnsetRange(Range onsetRange) {
            super.setOnsetRange(onsetRange);
            return this;
        }

        @Override
        public R4 setOnsetString(String onsetString) {
            super.setOnsetString(onsetString);
            return this;
        }

        @Override
        public R4 setAbatementDateTime(OffsetDateTime abatementDateTime) {
            super.setAbatementDateTime(abatementDateTime);
            return this;
        }

        @Override
        public R4 setAbatementAge(Age abatementAge) {
            super.setAbatementAge(abatementAge);
            return this;
        }

        @Override
        public R4 setAbatementPeriod(Period abatementPeriod) {
            super.setAbatementPeriod(abatementPeriod);
            return this;
        }

        @Override
        public R4 setAbatementRange(Range abatementRange) {
            super.setAbatementRange(abatementRange);
            return this;
        }

        @Override
        public R4 setAbatementString(String abatementString) {
            super.setAbatementString(abatementString);
            return this;
        }

        @Override
        public R4 setRecordedDate(OffsetDateTime recordedDate) {
            super.setRecordedDate(recordedDate);
            return this;
        }

        @Override
        public R4 setStage(List<Stage> stage) {
            super.setStage(stage);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Evidence extends BackboneElement {
            private List<CodeableConcept> code;

            private List<Reference> detail;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Condition", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "clinicalStatus",
        "verificationStatus",
        "category",
        "severity",
        "code",
        "bodySite",
        "subject",
        "encounter",
        "onsetDateTime",
        "onsetAge",
        "onsetPeriod",
        "onsetRange",
        "onsetString",
        "abatementDateTime",
        "abatementAge",
        "abatementPeriod",
        "abatementRange",
        "abatementString",
        "recordedDate",
        "participant",
        "stage",
        "evidence",
        "note"
    })
    public static class R5 extends Condition {
        private List<CodeableConcept> bodySite;

        private List<Participant> participant;

        private List<CodeableReference> evidence;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setClinicalStatus(CodeableConcept clinicalStatus) {
            super.setClinicalStatus(clinicalStatus);
            return this;
        }

        @Override
        public R5 setVerificationStatus(CodeableConcept verificationStatus) {
            super.setVerificationStatus(verificationStatus);
            return this;
        }

        @Override
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setSeverity(CodeableConcept severity) {
            super.setSeverity(severity);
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
        public R5 setOnsetDateTime(FhirDateTime onsetDateTime) {
            super.setOnsetDateTime(onsetDateTime);
            return this;
        }

        @Override
        public R5 setOnsetAge(Age onsetAge) {
            super.setOnsetAge(onsetAge);
            return this;
        }

        @Override
        public R5 setOnsetPeriod(Period onsetPeriod) {
            super.setOnsetPeriod(onsetPeriod);
            return this;
        }

        @Override
        public R5 setOnsetRange(Range onsetRange) {
            super.setOnsetRange(onsetRange);
            return this;
        }

        @Override
        public R5 setOnsetString(String onsetString) {
            super.setOnsetString(onsetString);
            return this;
        }

        @Override
        public R5 setAbatementDateTime(OffsetDateTime abatementDateTime) {
            super.setAbatementDateTime(abatementDateTime);
            return this;
        }

        @Override
        public R5 setAbatementAge(Age abatementAge) {
            super.setAbatementAge(abatementAge);
            return this;
        }

        @Override
        public R5 setAbatementPeriod(Period abatementPeriod) {
            super.setAbatementPeriod(abatementPeriod);
            return this;
        }

        @Override
        public R5 setAbatementRange(Range abatementRange) {
            super.setAbatementRange(abatementRange);
            return this;
        }

        @Override
        public R5 setAbatementString(String abatementString) {
            super.setAbatementString(abatementString);
            return this;
        }

        @Override
        public R5 setRecordedDate(OffsetDateTime recordedDate) {
            super.setRecordedDate(recordedDate);
            return this;
        }

        @Override
        public R5 setStage(List<Stage> stage) {
            super.setStage(stage);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Participant extends BackboneElement {
            private CodeableConcept function;

            private Reference actor;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Condition", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "clinicalStatus",
        "verificationStatus",
        "category",
        "severity",
        "code",
        "bodyStructure",
        "subject",
        "encounter",
        "onsetDateTime",
        "onsetAge",
        "onsetPeriod",
        "onsetRange",
        "onsetString",
        "abatementDateTime",
        "abatementAge",
        "abatementPeriod",
        "abatementRange",
        "abatementString",
        "recordedDate",
        "recorder",
        "asserter",
        "stage",
        "evidence",
        "note"
    })
    public static class R6 extends Condition {
        private List<CodeableReference> bodyStructure;

        private Reference recorder;

        private Reference asserter;

        private List<CodeableReference> evidence;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setClinicalStatus(CodeableConcept clinicalStatus) {
            super.setClinicalStatus(clinicalStatus);
            return this;
        }

        @Override
        public R6 setVerificationStatus(CodeableConcept verificationStatus) {
            super.setVerificationStatus(verificationStatus);
            return this;
        }

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setSeverity(CodeableConcept severity) {
            super.setSeverity(severity);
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
        public R6 setOnsetDateTime(FhirDateTime onsetDateTime) {
            super.setOnsetDateTime(onsetDateTime);
            return this;
        }

        @Override
        public R6 setOnsetAge(Age onsetAge) {
            super.setOnsetAge(onsetAge);
            return this;
        }

        @Override
        public R6 setOnsetPeriod(Period onsetPeriod) {
            super.setOnsetPeriod(onsetPeriod);
            return this;
        }

        @Override
        public R6 setOnsetRange(Range onsetRange) {
            super.setOnsetRange(onsetRange);
            return this;
        }

        @Override
        public R6 setOnsetString(String onsetString) {
            super.setOnsetString(onsetString);
            return this;
        }

        @Override
        public R6 setAbatementDateTime(OffsetDateTime abatementDateTime) {
            super.setAbatementDateTime(abatementDateTime);
            return this;
        }

        @Override
        public R6 setAbatementAge(Age abatementAge) {
            super.setAbatementAge(abatementAge);
            return this;
        }

        @Override
        public R6 setAbatementPeriod(Period abatementPeriod) {
            super.setAbatementPeriod(abatementPeriod);
            return this;
        }

        @Override
        public R6 setAbatementRange(Range abatementRange) {
            super.setAbatementRange(abatementRange);
            return this;
        }

        @Override
        public R6 setAbatementString(String abatementString) {
            super.setAbatementString(abatementString);
            return this;
        }

        @Override
        public R6 setRecordedDate(OffsetDateTime recordedDate) {
            super.setRecordedDate(recordedDate);
            return this;
        }

        @Override
        public R6 setStage(List<Stage> stage) {
            super.setStage(stage);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }
    }
}
