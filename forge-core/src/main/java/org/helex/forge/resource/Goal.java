package org.helex.forge.resource;

import java.time.LocalDate;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Goal")
public abstract class Goal extends DomainResource {
    private List<Identifier> identifier;

    private String lifecycleStatus;

    private CodeableConcept achievementStatus;

    private List<CodeableConcept> category;

    private CodeableConcept priority;

    private CodeableConcept description;

    private Reference subject;

    private LocalDate startDate;

    private CodeableConcept startCodeableConcept;

    private List<Target> target;

    private List<Reference> addresses;

    private List<Annotation> note;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Target extends BackboneElement {
        private CodeableConcept measure;

        private Quantity detailQuantity;

        private Range detailRange;

        private CodeableConcept detailCodeableConcept;

        private String detailString;

        private Boolean detailBoolean;

        private Integer detailInteger;

        private Ratio detailRatio;

        private LocalDate dueDate;

        private Duration dueDuration;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Goal", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "lifecycleStatus",
        "achievementStatus",
        "category",
        "priority",
        "description",
        "subject",
        "startDate",
        "startCodeableConcept",
        "target",
        "statusDate",
        "statusReason",
        "expressedBy",
        "addresses",
        "note",
        "outcomeCode",
        "outcomeReference"
    })
    public static class R4 extends Goal {
        private LocalDate statusDate;

        private String statusReason;

        private Reference expressedBy;

        private List<CodeableConcept> outcomeCode;

        private List<Reference> outcomeReference;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setLifecycleStatus(String lifecycleStatus) {
            super.setLifecycleStatus(lifecycleStatus);
            return this;
        }

        @Override
        public R4 setAchievementStatus(CodeableConcept achievementStatus) {
            super.setAchievementStatus(achievementStatus);
            return this;
        }

        @Override
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R4 setDescription(CodeableConcept description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setStartDate(LocalDate startDate) {
            super.setStartDate(startDate);
            return this;
        }

        @Override
        public R4 setStartCodeableConcept(CodeableConcept startCodeableConcept) {
            super.setStartCodeableConcept(startCodeableConcept);
            return this;
        }

        @Override
        public R4 setTarget(List<Target> target) {
            super.setTarget(target);
            return this;
        }

        @Override
        public R4 setAddresses(List<Reference> addresses) {
            super.setAddresses(addresses);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Goal", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "lifecycleStatus",
        "achievementStatus",
        "category",
        "continuous",
        "priority",
        "description",
        "subject",
        "startDate",
        "startCodeableConcept",
        "target",
        "statusDate",
        "statusReason",
        "source",
        "addresses",
        "note",
        "outcome"
    })
    public static class R5 extends Goal {
        private Boolean continuous;

        private LocalDate statusDate;

        private String statusReason;

        private Reference source;

        private List<CodeableReference> outcome;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setLifecycleStatus(String lifecycleStatus) {
            super.setLifecycleStatus(lifecycleStatus);
            return this;
        }

        @Override
        public R5 setAchievementStatus(CodeableConcept achievementStatus) {
            super.setAchievementStatus(achievementStatus);
            return this;
        }

        @Override
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R5 setDescription(CodeableConcept description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setStartDate(LocalDate startDate) {
            super.setStartDate(startDate);
            return this;
        }

        @Override
        public R5 setStartCodeableConcept(CodeableConcept startCodeableConcept) {
            super.setStartCodeableConcept(startCodeableConcept);
            return this;
        }

        @Override
        public R5 setTarget(List<Target> target) {
            super.setTarget(target);
            return this;
        }

        @Override
        public R5 setAddresses(List<Reference> addresses) {
            super.setAddresses(addresses);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Goal", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "lifecycleStatus",
        "lifecycleStatusReason",
        "achievementStatus",
        "achievementStatusDate",
        "category",
        "continuous",
        "priority",
        "description",
        "subject",
        "startDate",
        "startCodeableConcept",
        "acceptance",
        "target",
        "recorder",
        "source",
        "addresses",
        "note"
    })
    public static class R6 extends Goal {
        private List<CodeableConcept> lifecycleStatusReason;

        private LocalDate achievementStatusDate;

        private Boolean continuous;

        private List<Acceptance> acceptance;

        private Reference recorder;

        private Reference source;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setLifecycleStatus(String lifecycleStatus) {
            super.setLifecycleStatus(lifecycleStatus);
            return this;
        }

        @Override
        public R6 setAchievementStatus(CodeableConcept achievementStatus) {
            super.setAchievementStatus(achievementStatus);
            return this;
        }

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R6 setDescription(CodeableConcept description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setStartDate(LocalDate startDate) {
            super.setStartDate(startDate);
            return this;
        }

        @Override
        public R6 setStartCodeableConcept(CodeableConcept startCodeableConcept) {
            super.setStartCodeableConcept(startCodeableConcept);
            return this;
        }

        @Override
        public R6 setTarget(List<Target> target) {
            super.setTarget(target);
            return this;
        }

        @Override
        public R6 setAddresses(List<Reference> addresses) {
            super.setAddresses(addresses);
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
        public static class Acceptance extends BackboneElement {
            private Reference participant;

            private String status;

            private CodeableConcept priority;
        }
    }
}
