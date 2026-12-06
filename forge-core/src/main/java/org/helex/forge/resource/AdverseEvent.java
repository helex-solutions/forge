package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AdverseEvent")
public abstract class AdverseEvent extends DomainResource {
    private String actuality;

    private List<CodeableConcept> category;

    private Reference subject;

    private Reference encounter;

    private OffsetDateTime detected;

    private OffsetDateTime recordedDate;

    private Reference location;

    private CodeableConcept seriousness;

    private Reference recorder;

    private List<Reference> study;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AdverseEvent", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "actuality",
        "category",
        "event",
        "subject",
        "encounter",
        "date",
        "detected",
        "recordedDate",
        "resultingCondition",
        "location",
        "seriousness",
        "severity",
        "outcome",
        "recorder",
        "contributor",
        "suspectEntity",
        "subjectMedicalHistory",
        "referenceDocument",
        "study"
    })
    public static class R4 extends AdverseEvent {
        private Identifier identifier;

        private CodeableConcept event;

        private OffsetDateTime date;

        private List<Reference> resultingCondition;

        private CodeableConcept severity;

        private CodeableConcept outcome;

        private List<Reference> contributor;

        private List<SuspectEntity> suspectEntity;

        private List<Reference> subjectMedicalHistory;

        private List<Reference> referenceDocument;

        @Override
        public R4 setActuality(String actuality) {
            super.setActuality(actuality);
            return this;
        }

        @Override
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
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
        public R4 setDetected(OffsetDateTime detected) {
            super.setDetected(detected);
            return this;
        }

        @Override
        public R4 setRecordedDate(OffsetDateTime recordedDate) {
            super.setRecordedDate(recordedDate);
            return this;
        }

        @Override
        public R4 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R4 setSeriousness(CodeableConcept seriousness) {
            super.setSeriousness(seriousness);
            return this;
        }

        @Override
        public R4 setRecorder(Reference recorder) {
            super.setRecorder(recorder);
            return this;
        }

        @Override
        public R4 setStudy(List<Reference> study) {
            super.setStudy(study);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SuspectEntity extends BackboneElement {
            private Reference instance;

            private List<Causality> causality;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Causality extends BackboneElement {
                private CodeableConcept assessment;

                private String productRelatedness;

                private Reference author;

                private CodeableConcept method;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AdverseEvent", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "actuality",
        "category",
        "code",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "detected",
        "recordedDate",
        "resultingEffect",
        "location",
        "seriousness",
        "outcome",
        "recorder",
        "participant",
        "study",
        "expectedInResearchStudy",
        "suspectEntity",
        "contributingFactor",
        "preventiveAction",
        "mitigatingAction",
        "supportingInfo",
        "note"
    })
    public static class R5 extends AdverseEvent {
        private List<Identifier> identifier;

        private String status;

        private CodeableConcept code;

        private OffsetDateTime occurrenceDateTime;

        private Period occurrencePeriod;

        private Timing occurrenceTiming;

        private List<Reference> resultingEffect;

        private List<CodeableConcept> outcome;

        private List<Participant> participant;

        private Boolean expectedInResearchStudy;

        private List<SuspectEntity> suspectEntity;

        private List<ContributingFactor> contributingFactor;

        private List<PreventiveAction> preventiveAction;

        private List<MitigatingAction> mitigatingAction;

        private List<SupportingInfo> supportingInfo;

        private List<Annotation> note;

        @Override
        public R5 setActuality(String actuality) {
            super.setActuality(actuality);
            return this;
        }

        @Override
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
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
        public R5 setDetected(OffsetDateTime detected) {
            super.setDetected(detected);
            return this;
        }

        @Override
        public R5 setRecordedDate(OffsetDateTime recordedDate) {
            super.setRecordedDate(recordedDate);
            return this;
        }

        @Override
        public R5 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R5 setSeriousness(CodeableConcept seriousness) {
            super.setSeriousness(seriousness);
            return this;
        }

        @Override
        public R5 setRecorder(Reference recorder) {
            super.setRecorder(recorder);
            return this;
        }

        @Override
        public R5 setStudy(List<Reference> study) {
            super.setStudy(study);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Participant extends BackboneElement {
            private CodeableConcept function;

            private Reference actor;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SuspectEntity extends BackboneElement {
            private CodeableConcept instanceCodeableConcept;

            private Reference instanceReference;

            private Causality causality;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Causality extends BackboneElement {
                private CodeableConcept assessmentMethod;

                private CodeableConcept entityRelatedness;

                private Reference author;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ContributingFactor extends BackboneElement {
            private Reference itemReference;

            private CodeableConcept itemCodeableConcept;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class PreventiveAction extends BackboneElement {
            private Reference itemReference;

            private CodeableConcept itemCodeableConcept;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class MitigatingAction extends BackboneElement {
            private Reference itemReference;

            private CodeableConcept itemCodeableConcept;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SupportingInfo extends BackboneElement {
            private Reference itemReference;

            private CodeableConcept itemCodeableConcept;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AdverseEvent", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "actuality",
        "category",
        "code",
        "subject",
        "encounter",
        "effectDateTime",
        "effectPeriod",
        "detected",
        "recordedDate",
        "resultingEffect",
        "location",
        "seriousness",
        "outcome",
        "recorder",
        "participant",
        "study",
        "expectedInResearchStudy",
        "suspectEntity",
        "contributingFactor",
        "preventiveAction",
        "mitigatingAction",
        "supportingInfo",
        "note"
    })
    public static class R6 extends AdverseEvent {
        private List<Identifier> identifier;

        private String status;

        private CodeableConcept code;

        private OffsetDateTime effectDateTime;

        private Period effectPeriod;

        private List<CodeableReference> resultingEffect;

        private List<CodeableConcept> outcome;

        private List<Participant> participant;

        private Boolean expectedInResearchStudy;

        private List<SuspectEntity> suspectEntity;

        private List<CodeableReference> contributingFactor;

        private List<CodeableReference> preventiveAction;

        private List<CodeableReference> mitigatingAction;

        private List<CodeableReference> supportingInfo;

        private List<Annotation> note;

        @Override
        public R6 setActuality(String actuality) {
            super.setActuality(actuality);
            return this;
        }

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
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
        public R6 setDetected(OffsetDateTime detected) {
            super.setDetected(detected);
            return this;
        }

        @Override
        public R6 setRecordedDate(OffsetDateTime recordedDate) {
            super.setRecordedDate(recordedDate);
            return this;
        }

        @Override
        public R6 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R6 setSeriousness(CodeableConcept seriousness) {
            super.setSeriousness(seriousness);
            return this;
        }

        @Override
        public R6 setRecorder(Reference recorder) {
            super.setRecorder(recorder);
            return this;
        }

        @Override
        public R6 setStudy(List<Reference> study) {
            super.setStudy(study);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Participant extends BackboneElement {
            private CodeableConcept function;

            private Reference actor;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SuspectEntity extends BackboneElement {
            private CodeableReference instance;

            private Causality causality;

            private OffsetDateTime occurrenceDateTime;

            private Period occurrencePeriod;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Causality extends BackboneElement {
                private CodeableConcept assessmentMethod;

                private CodeableConcept entityRelatedness;

                private Reference author;
            }
        }
    }
}
