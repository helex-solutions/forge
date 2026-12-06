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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AllergyIntolerance")
public abstract class AllergyIntolerance extends DomainResource {
    private List<Identifier> identifier;

    private CodeableConcept clinicalStatus;

    private CodeableConcept verificationStatus;

    private String criticality;

    private CodeableConcept code;

    private Reference patient;

    private Reference encounter;

    private OffsetDateTime onsetDateTime;

    private Age onsetAge;

    private Period onsetPeriod;

    private Range onsetRange;

    private String onsetString;

    private OffsetDateTime recordedDate;

    private OffsetDateTime lastOccurrence;

    private List<Annotation> note;

    public abstract List<? extends Reaction> getReaction();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Reaction extends BackboneElement {
        private CodeableConcept substance;

        private String description;

        private OffsetDateTime onset;

        private String severity;

        private CodeableConcept exposureRoute;

        private List<Annotation> note;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AllergyIntolerance", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "clinicalStatus",
        "verificationStatus",
        "type",
        "category",
        "criticality",
        "code",
        "patient",
        "encounter",
        "onsetDateTime",
        "onsetAge",
        "onsetPeriod",
        "onsetRange",
        "onsetString",
        "recordedDate",
        "recorder",
        "asserter",
        "lastOccurrence",
        "note",
        "reaction"
    })
    public static class R4 extends AllergyIntolerance {
        private String type;

        private List<String> category;

        private Reference recorder;

        private Reference asserter;

        private List<Reaction> reaction;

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
        public R4 setCriticality(String criticality) {
            super.setCriticality(criticality);
            return this;
        }

        @Override
        public R4 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R4 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R4 setOnsetDateTime(OffsetDateTime onsetDateTime) {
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
        public R4 setRecordedDate(OffsetDateTime recordedDate) {
            super.setRecordedDate(recordedDate);
            return this;
        }

        @Override
        public R4 setLastOccurrence(OffsetDateTime lastOccurrence) {
            super.setLastOccurrence(lastOccurrence);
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
        @ElementOrder({"substance", "manifestation", "description", "onset", "severity", "exposureRoute", "note"})
        public static class Reaction extends AllergyIntolerance.Reaction {
            private List<CodeableConcept> manifestation;

            @Override
            public Reaction setSubstance(CodeableConcept substance) {
                super.setSubstance(substance);
                return this;
            }

            @Override
            public Reaction setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Reaction setOnset(OffsetDateTime onset) {
                super.setOnset(onset);
                return this;
            }

            @Override
            public Reaction setSeverity(String severity) {
                super.setSeverity(severity);
                return this;
            }

            @Override
            public Reaction setExposureRoute(CodeableConcept exposureRoute) {
                super.setExposureRoute(exposureRoute);
                return this;
            }

            @Override
            public Reaction setNote(List<Annotation> note) {
                super.setNote(note);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AllergyIntolerance", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "clinicalStatus",
        "verificationStatus",
        "type",
        "category",
        "criticality",
        "code",
        "patient",
        "encounter",
        "onsetDateTime",
        "onsetAge",
        "onsetPeriod",
        "onsetRange",
        "onsetString",
        "recordedDate",
        "participant",
        "lastOccurrence",
        "note",
        "reaction"
    })
    public static class R5 extends AllergyIntolerance {
        private CodeableConcept type;

        private List<String> category;

        private List<Participant> participant;

        private List<Reaction> reaction;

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
        public R5 setCriticality(String criticality) {
            super.setCriticality(criticality);
            return this;
        }

        @Override
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R5 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R5 setOnsetDateTime(OffsetDateTime onsetDateTime) {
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
        public R5 setRecordedDate(OffsetDateTime recordedDate) {
            super.setRecordedDate(recordedDate);
            return this;
        }

        @Override
        public R5 setLastOccurrence(OffsetDateTime lastOccurrence) {
            super.setLastOccurrence(lastOccurrence);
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

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"substance", "manifestation", "description", "onset", "severity", "exposureRoute", "note"})
        public static class Reaction extends AllergyIntolerance.Reaction {
            private List<CodeableReference> manifestation;

            @Override
            public Reaction setSubstance(CodeableConcept substance) {
                super.setSubstance(substance);
                return this;
            }

            @Override
            public Reaction setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Reaction setOnset(OffsetDateTime onset) {
                super.setOnset(onset);
                return this;
            }

            @Override
            public Reaction setSeverity(String severity) {
                super.setSeverity(severity);
                return this;
            }

            @Override
            public Reaction setExposureRoute(CodeableConcept exposureRoute) {
                super.setExposureRoute(exposureRoute);
                return this;
            }

            @Override
            public Reaction setNote(List<Annotation> note) {
                super.setNote(note);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AllergyIntolerance", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "clinicalStatus",
        "verificationStatus",
        "type",
        "category",
        "criticality",
        "code",
        "patient",
        "encounter",
        "onsetDateTime",
        "onsetAge",
        "onsetPeriod",
        "onsetRange",
        "onsetString",
        "recordedDate",
        "recorder",
        "asserter",
        "lastOccurrence",
        "note",
        "reaction"
    })
    public static class R6 extends AllergyIntolerance {
        private CodeableConcept type;

        private List<CodeableConcept> category;

        private Reference recorder;

        private Reference asserter;

        private List<Reaction> reaction;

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
        public R6 setCriticality(String criticality) {
            super.setCriticality(criticality);
            return this;
        }

        @Override
        public R6 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R6 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R6 setOnsetDateTime(OffsetDateTime onsetDateTime) {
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
        public R6 setRecordedDate(OffsetDateTime recordedDate) {
            super.setRecordedDate(recordedDate);
            return this;
        }

        @Override
        public R6 setLastOccurrence(OffsetDateTime lastOccurrence) {
            super.setLastOccurrence(lastOccurrence);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"substance", "manifestation", "description", "onset", "severity", "exposureRoute", "note"})
        public static class Reaction extends AllergyIntolerance.Reaction {
            private List<CodeableReference> manifestation;

            @Override
            public Reaction setSubstance(CodeableConcept substance) {
                super.setSubstance(substance);
                return this;
            }

            @Override
            public Reaction setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Reaction setOnset(OffsetDateTime onset) {
                super.setOnset(onset);
                return this;
            }

            @Override
            public Reaction setSeverity(String severity) {
                super.setSeverity(severity);
                return this;
            }

            @Override
            public Reaction setExposureRoute(CodeableConcept exposureRoute) {
                super.setExposureRoute(exposureRoute);
                return this;
            }

            @Override
            public Reaction setNote(List<Annotation> note) {
                super.setNote(note);
                return this;
            }
        }
    }
}
