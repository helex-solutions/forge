package org.helex.forge.resource;

import java.time.LocalDate;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/FamilyMemberHistory")
public abstract class FamilyMemberHistory extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private CodeableConcept dataAbsentReason;

    private Reference patient;

    private OffsetDateTime date;

    private String name;

    private CodeableConcept relationship;

    private CodeableConcept sex;

    private Period bornPeriod;

    private LocalDate bornDate;

    private String bornString;

    private Age ageAge;

    private Range ageRange;

    private String ageString;

    private Boolean deceasedBoolean;

    private Age deceasedAge;

    private Range deceasedRange;

    private LocalDate deceasedDate;

    private String deceasedString;

    private List<Annotation> note;

    private List<Condition> condition;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Condition extends BackboneElement {
        private CodeableConcept code;

        private CodeableConcept outcome;

        private Boolean contributedToDeath;

        private Age onsetAge;

        private Range onsetRange;

        private Period onsetPeriod;

        private String onsetString;

        private List<Annotation> note;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/FamilyMemberHistory", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "status",
        "dataAbsentReason",
        "patient",
        "date",
        "name",
        "relationship",
        "sex",
        "bornPeriod",
        "bornDate",
        "bornString",
        "ageAge",
        "ageRange",
        "ageString",
        "estimatedAge",
        "deceasedBoolean",
        "deceasedAge",
        "deceasedRange",
        "deceasedDate",
        "deceasedString",
        "reasonCode",
        "reasonReference",
        "note",
        "condition"
    })
    public static class R4 extends FamilyMemberHistory {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private Boolean estimatedAge;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setDataAbsentReason(CodeableConcept dataAbsentReason) {
            super.setDataAbsentReason(dataAbsentReason);
            return this;
        }

        @Override
        public R4 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R4 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setRelationship(CodeableConcept relationship) {
            super.setRelationship(relationship);
            return this;
        }

        @Override
        public R4 setSex(CodeableConcept sex) {
            super.setSex(sex);
            return this;
        }

        @Override
        public R4 setBornPeriod(Period bornPeriod) {
            super.setBornPeriod(bornPeriod);
            return this;
        }

        @Override
        public R4 setBornDate(LocalDate bornDate) {
            super.setBornDate(bornDate);
            return this;
        }

        @Override
        public R4 setBornString(String bornString) {
            super.setBornString(bornString);
            return this;
        }

        @Override
        public R4 setAgeAge(Age ageAge) {
            super.setAgeAge(ageAge);
            return this;
        }

        @Override
        public R4 setAgeRange(Range ageRange) {
            super.setAgeRange(ageRange);
            return this;
        }

        @Override
        public R4 setAgeString(String ageString) {
            super.setAgeString(ageString);
            return this;
        }

        @Override
        public R4 setDeceasedBoolean(Boolean deceasedBoolean) {
            super.setDeceasedBoolean(deceasedBoolean);
            return this;
        }

        @Override
        public R4 setDeceasedAge(Age deceasedAge) {
            super.setDeceasedAge(deceasedAge);
            return this;
        }

        @Override
        public R4 setDeceasedRange(Range deceasedRange) {
            super.setDeceasedRange(deceasedRange);
            return this;
        }

        @Override
        public R4 setDeceasedDate(LocalDate deceasedDate) {
            super.setDeceasedDate(deceasedDate);
            return this;
        }

        @Override
        public R4 setDeceasedString(String deceasedString) {
            super.setDeceasedString(deceasedString);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setCondition(List<Condition> condition) {
            super.setCondition(condition);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/FamilyMemberHistory", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "status",
        "dataAbsentReason",
        "patient",
        "date",
        "participant",
        "name",
        "relationship",
        "sex",
        "bornPeriod",
        "bornDate",
        "bornString",
        "ageAge",
        "ageRange",
        "ageString",
        "estimatedAge",
        "deceasedBoolean",
        "deceasedAge",
        "deceasedRange",
        "deceasedDate",
        "deceasedString",
        "reason",
        "note",
        "condition",
        "procedure"
    })
    public static class R5 extends FamilyMemberHistory {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private List<Participant> participant;

        private Boolean estimatedAge;

        private List<CodeableReference> reason;

        private List<Procedure> procedure;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setDataAbsentReason(CodeableConcept dataAbsentReason) {
            super.setDataAbsentReason(dataAbsentReason);
            return this;
        }

        @Override
        public R5 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setRelationship(CodeableConcept relationship) {
            super.setRelationship(relationship);
            return this;
        }

        @Override
        public R5 setSex(CodeableConcept sex) {
            super.setSex(sex);
            return this;
        }

        @Override
        public R5 setBornPeriod(Period bornPeriod) {
            super.setBornPeriod(bornPeriod);
            return this;
        }

        @Override
        public R5 setBornDate(LocalDate bornDate) {
            super.setBornDate(bornDate);
            return this;
        }

        @Override
        public R5 setBornString(String bornString) {
            super.setBornString(bornString);
            return this;
        }

        @Override
        public R5 setAgeAge(Age ageAge) {
            super.setAgeAge(ageAge);
            return this;
        }

        @Override
        public R5 setAgeRange(Range ageRange) {
            super.setAgeRange(ageRange);
            return this;
        }

        @Override
        public R5 setAgeString(String ageString) {
            super.setAgeString(ageString);
            return this;
        }

        @Override
        public R5 setDeceasedBoolean(Boolean deceasedBoolean) {
            super.setDeceasedBoolean(deceasedBoolean);
            return this;
        }

        @Override
        public R5 setDeceasedAge(Age deceasedAge) {
            super.setDeceasedAge(deceasedAge);
            return this;
        }

        @Override
        public R5 setDeceasedRange(Range deceasedRange) {
            super.setDeceasedRange(deceasedRange);
            return this;
        }

        @Override
        public R5 setDeceasedDate(LocalDate deceasedDate) {
            super.setDeceasedDate(deceasedDate);
            return this;
        }

        @Override
        public R5 setDeceasedString(String deceasedString) {
            super.setDeceasedString(deceasedString);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setCondition(List<Condition> condition) {
            super.setCondition(condition);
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
        public static class Procedure extends BackboneElement {
            private CodeableConcept code;

            private CodeableConcept outcome;

            private Boolean contributedToDeath;

            private Age performedAge;

            private Range performedRange;

            private Period performedPeriod;

            private String performedString;

            private OffsetDateTime performedDateTime;

            private List<Annotation> note;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/FamilyMemberHistory", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "dataAbsentReason",
        "patient",
        "date",
        "recorder",
        "asserter",
        "name",
        "relationship",
        "sex",
        "bornPeriod",
        "bornDate",
        "bornString",
        "ageAge",
        "ageRange",
        "ageString",
        "deceasedBoolean",
        "deceasedAge",
        "deceasedRange",
        "deceasedDate",
        "deceasedString",
        "reason",
        "note",
        "condition",
        "procedure"
    })
    public static class R6 extends FamilyMemberHistory {
        private Reference recorder;

        private Reference asserter;

        private List<CodeableReference> reason;

        private List<Procedure> procedure;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setDataAbsentReason(CodeableConcept dataAbsentReason) {
            super.setDataAbsentReason(dataAbsentReason);
            return this;
        }

        @Override
        public R6 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R6 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setRelationship(CodeableConcept relationship) {
            super.setRelationship(relationship);
            return this;
        }

        @Override
        public R6 setSex(CodeableConcept sex) {
            super.setSex(sex);
            return this;
        }

        @Override
        public R6 setBornPeriod(Period bornPeriod) {
            super.setBornPeriod(bornPeriod);
            return this;
        }

        @Override
        public R6 setBornDate(LocalDate bornDate) {
            super.setBornDate(bornDate);
            return this;
        }

        @Override
        public R6 setBornString(String bornString) {
            super.setBornString(bornString);
            return this;
        }

        @Override
        public R6 setAgeAge(Age ageAge) {
            super.setAgeAge(ageAge);
            return this;
        }

        @Override
        public R6 setAgeRange(Range ageRange) {
            super.setAgeRange(ageRange);
            return this;
        }

        @Override
        public R6 setAgeString(String ageString) {
            super.setAgeString(ageString);
            return this;
        }

        @Override
        public R6 setDeceasedBoolean(Boolean deceasedBoolean) {
            super.setDeceasedBoolean(deceasedBoolean);
            return this;
        }

        @Override
        public R6 setDeceasedAge(Age deceasedAge) {
            super.setDeceasedAge(deceasedAge);
            return this;
        }

        @Override
        public R6 setDeceasedRange(Range deceasedRange) {
            super.setDeceasedRange(deceasedRange);
            return this;
        }

        @Override
        public R6 setDeceasedDate(LocalDate deceasedDate) {
            super.setDeceasedDate(deceasedDate);
            return this;
        }

        @Override
        public R6 setDeceasedString(String deceasedString) {
            super.setDeceasedString(deceasedString);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setCondition(List<Condition> condition) {
            super.setCondition(condition);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Procedure extends BackboneElement {
            private CodeableConcept code;

            private CodeableConcept outcome;

            private Boolean contributedToDeath;

            private Age performedAge;

            private Range performedRange;

            private Period performedPeriod;

            private String performedString;

            private OffsetDateTime performedDateTime;

            private List<Annotation> note;
        }
    }
}
