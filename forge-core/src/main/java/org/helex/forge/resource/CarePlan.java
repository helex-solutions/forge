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
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CarePlan")
public abstract class CarePlan extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private List<Reference> replaces;

    private List<Reference> partOf;

    private String status;

    private String intent;

    private List<CodeableConcept> category;

    private String title;

    private String description;

    private Reference subject;

    private Reference encounter;

    private Period period;

    private OffsetDateTime created;

    private List<Reference> contributor;

    private List<Reference> careTeam;

    private List<Reference> supportingInfo;

    private List<Reference> goal;

    private List<Annotation> note;

    public abstract List<? extends Activity> getActivity();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Activity extends BackboneElement {
        private List<Annotation> progress;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CarePlan", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "replaces",
        "partOf",
        "status",
        "intent",
        "category",
        "title",
        "description",
        "subject",
        "encounter",
        "period",
        "created",
        "author",
        "contributor",
        "careTeam",
        "addresses",
        "supportingInfo",
        "goal",
        "activity",
        "note"
    })
    public static class R4 extends CarePlan {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private Reference author;

        private List<Reference> addresses;

        private List<Activity> activity;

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
        public R4 setReplaces(List<Reference> replaces) {
            super.setReplaces(replaces);
            return this;
        }

        @Override
        public R4 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setIntent(String intent) {
            super.setIntent(intent);
            return this;
        }

        @Override
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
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
        public R4 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R4 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R4 setContributor(List<Reference> contributor) {
            super.setContributor(contributor);
            return this;
        }

        @Override
        public R4 setCareTeam(List<Reference> careTeam) {
            super.setCareTeam(careTeam);
            return this;
        }

        @Override
        public R4 setSupportingInfo(List<Reference> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
            return this;
        }

        @Override
        public R4 setGoal(List<Reference> goal) {
            super.setGoal(goal);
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
        @ElementOrder({"outcomeCodeableConcept", "outcomeReference", "progress", "reference", "detail"})
        public static class Activity extends CarePlan.Activity {
            private List<CodeableConcept> outcomeCodeableConcept;

            private List<Reference> outcomeReference;

            private Reference reference;

            private Detail detail;

            @Override
            public Activity setProgress(List<Annotation> progress) {
                super.setProgress(progress);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Detail extends BackboneElement {
                private String kind;

                private List<String> instantiatesCanonical;

                private List<String> instantiatesUri;

                private CodeableConcept code;

                private List<CodeableConcept> reasonCode;

                private List<Reference> reasonReference;

                private List<Reference> goal;

                private String status;

                private CodeableConcept statusReason;

                private Boolean doNotPerform;

                private Timing scheduledTiming;

                private Period scheduledPeriod;

                private String scheduledString;

                private Reference location;

                private List<Reference> performer;

                private CodeableConcept productCodeableConcept;

                private Reference productReference;

                private Quantity dailyAmount;

                private Quantity quantity;

                private String description;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CarePlan", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "replaces",
        "partOf",
        "status",
        "intent",
        "category",
        "title",
        "description",
        "subject",
        "encounter",
        "period",
        "created",
        "custodian",
        "contributor",
        "careTeam",
        "addresses",
        "supportingInfo",
        "goal",
        "activity",
        "note"
    })
    public static class R5 extends CarePlan {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private Reference custodian;

        private List<CodeableReference> addresses;

        private List<Activity> activity;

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
        public R5 setReplaces(List<Reference> replaces) {
            super.setReplaces(replaces);
            return this;
        }

        @Override
        public R5 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setIntent(String intent) {
            super.setIntent(intent);
            return this;
        }

        @Override
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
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
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R5 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R5 setContributor(List<Reference> contributor) {
            super.setContributor(contributor);
            return this;
        }

        @Override
        public R5 setCareTeam(List<Reference> careTeam) {
            super.setCareTeam(careTeam);
            return this;
        }

        @Override
        public R5 setSupportingInfo(List<Reference> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
            return this;
        }

        @Override
        public R5 setGoal(List<Reference> goal) {
            super.setGoal(goal);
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
        @ElementOrder({"performedActivity", "progress", "plannedActivityReference"})
        public static class Activity extends CarePlan.Activity {
            private List<CodeableReference> performedActivity;

            private Reference plannedActivityReference;

            @Override
            public Activity setProgress(List<Annotation> progress) {
                super.setProgress(progress);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CarePlan", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "replaces",
        "partOf",
        "status",
        "intent",
        "category",
        "title",
        "description",
        "subject",
        "encounter",
        "period",
        "created",
        "custodian",
        "contributor",
        "careTeam",
        "addresses",
        "supportingInfo",
        "goal",
        "activity",
        "note"
    })
    public static class R6 extends CarePlan {
        private Reference custodian;

        private List<CodeableReference> addresses;

        private List<Activity> activity;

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
        public R6 setReplaces(List<Reference> replaces) {
            super.setReplaces(replaces);
            return this;
        }

        @Override
        public R6 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setIntent(String intent) {
            super.setIntent(intent);
            return this;
        }

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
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
        public R6 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R6 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R6 setContributor(List<Reference> contributor) {
            super.setContributor(contributor);
            return this;
        }

        @Override
        public R6 setCareTeam(List<Reference> careTeam) {
            super.setCareTeam(careTeam);
            return this;
        }

        @Override
        public R6 setSupportingInfo(List<Reference> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
            return this;
        }

        @Override
        public R6 setGoal(List<Reference> goal) {
            super.setGoal(goal);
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
        @ElementOrder({"performedActivity", "progress", "plannedActivityReference"})
        public static class Activity extends CarePlan.Activity {
            private List<CodeableReference> performedActivity;

            private Reference plannedActivityReference;

            @Override
            public Activity setProgress(List<Annotation> progress) {
                super.setProgress(progress);
                return this;
            }
        }
    }
}
