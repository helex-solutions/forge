package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Age;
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
import org.helex.forge.datatype.Ratio;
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
 * FHIR PlanDefinition — a pre-defined group of actions: an order set, a protocol, a clinical
 * practice guideline or one of its recommendations (CPG IG {@code StrategyDefinition} /
 * {@code PathwayDefinition} / {@code RecommendationDefinition}).
 *
 * <p>Hand-written in FHIR <b>R5</b> shape, one class, no R4 variant: {@code versionAlgorithm[x]},
 * {@code subject[x]}, {@code copyrightLabel}, {@code asNeeded[x]}, typed {@link R5.Actor}, {@link
 * Goal} (with {@link Goal.Target}) and the recursive {@link Action} tree ({@code trigger},
 * {@code condition}, {@code input}/{@code output}, {@code relatedAction}, {@code participant},
 * {@code definition[x]}, {@code dynamicValue}, nested {@code action}). R4 wire output is an edge
 * conversion in the consumer, not a second model.
 *
 * <p>Companion factory {@link PlanDefinitionActions} builds the common CPG shapes (a
 * recommendation action, an applicability condition, a related action).
 *
 * <p>Validation ({@link Validatable}): {@code cnl-0} name regex, {@code pld-3} every {@code
 * action.goalId} names a {@code goal.id}, {@code pld-4} every {@code relatedAction.targetId} names
 * an {@code action.id}. Per-element checks ({@code pld-0}/{@code pld-1} input/output, the
 * {@code definition[x]} choice) live on the nested classes and are reached by the validator's walk.
 *
 * <p>See https://hl7.org/fhir/R5/plandefinition.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PlanDefinition")
public abstract class PlanDefinition extends DomainResource {

    private String url;

    private List<Identifier> identifier;

    private String version;

    private String name;

    private String title;

    private String subtitle;

    private CodeableConcept type;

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

    /** Canonical URLs of the {@code Library} resources the plan's logic lives in. */
    private List<String> library;

    public abstract List<? extends Goal> getGoal();

    public abstract List<? extends Action> getAction();

    /** {@code PlanDefinition.goal} — what the plan is trying to accomplish. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Goal extends BackboneElement {
        private CodeableConcept category;

        /** 1..1. */
        private CodeableConcept description;

        private CodeableConcept priority;

        private CodeableConcept start;

        private List<CodeableConcept> addresses;

        public abstract List<? extends Target> getTarget();

        /** {@code PlanDefinition.goal.target} — a measurable target for the goal. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Target extends BackboneElement {
            private CodeableConcept measure;

            private Quantity detailQuantity;
            private Range detailRange;
            private CodeableConcept detailCodeableConcept;

            private Duration due;
        }
    }

    /**
     * {@code PlanDefinition.action} — one step of the plan; recursive through {@code action}.
     *
     * <p>The FHIR {@code definition[x]} choice is one field per slot ({@link #definitionCanonical},
     * {@link #definitionUri}); {@link #validate} rejects both populated at once.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Action extends BackboneElement implements Validatable {

        private String prefix;

        private String title;

        private String description;

        private String textEquivalent;

        /** routine | urgent | asap | stat. */
        private String priority;

        private List<CodeableConcept> reason;

        /** {@code goal.id} values this action supports (pld-3). */
        private List<String> goalId;

        private CodeableConcept subjectCodeableConcept;

        private Reference subjectReference;

        private List<TriggerDefinition> trigger;

        private List<Condition> condition;

        private Age timingAge;
        private Duration timingDuration;
        private Range timingRange;
        private Timing timingTiming;

        private CodeableConcept type;

        /** visual-group | logical-group | sentence-group. */
        private String groupingBehavior;

        /** any | all | all-or-none | exactly-one | at-most-one | one-or-more. */
        private String selectionBehavior;

        /** must | could | must-unless-documented. */
        private String requiredBehavior;

        /** yes | no. */
        private String precheckBehavior;

        /** single | multiple. */
        private String cardinalityBehavior;

        /**
         * Canonical URL of an {@code ActivityDefinition}, {@code PlanDefinition}, {@code
         * Questionnaire}, … — or a {@code #id} local reference into {@code contained}.
         */
        private String definitionCanonical;

        private String definitionUri;

        /** Canonical URL of a {@code StructureMap}. */
        private String transform;

        private List<DynamicValue> dynamicValue;

        public abstract List<? extends RelatedAction> getRelatedAction();

        public abstract List<? extends Participant> getParticipant();

        public abstract List<? extends Action> getAction();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Condition extends BackboneElement {
            private String kind;

            private Expression expression;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class DynamicValue extends BackboneElement {
            private String path;

            private Expression expression;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class RelatedAction extends BackboneElement {
            private String relationship;

            private Duration offsetDuration;

            private Range offsetRange;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Participant extends BackboneElement {
            private String type;

            private CodeableConcept role;
        }

        public Action addTrigger(TriggerDefinition t) {
            this.trigger = Lists.add(this.trigger, t);
            return this;
        }

        public Action addCondition(Condition c) {
            this.condition = Lists.add(this.condition, c);
            return this;
        }

        public Action addDynamicValue(DynamicValue d) {
            this.dynamicValue = Lists.add(this.dynamicValue, d);
            return this;
        }

        public Action addGoalId(String id) {
            this.goalId = Lists.add(this.goalId, id);
            return this;
        }

        @Override
        public List<ValidationError> validate(TerminologyClient tc) {
            List<ValidationError> errors = new ArrayList<>();
            if (definitionCanonical != null && definitionUri != null) {
                errors.add(new ValidationError(
                        "definition",
                        "definition-choice",
                        "PlanDefinition.action may carry at most one of definitionCanonical or definitionUri"));
            }
            return errors;
        }
    }

    /** cnl-0: usable as a machine identifier (code generation). */
    private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Z]([A-Za-z0-9_]){1,254}$");

    public PlanDefinition addLibrary(String canonical) {
        this.library = Lists.add(this.library, canonical);
        return this;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PlanDefinition", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "name",
        "title",
        "subtitle",
        "type",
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
        "goal",
        "action"
    })
    public static class R4 extends PlanDefinition {
        private List<RelatedArtifact.R4> relatedArtifact;

        private List<Goal> goal;

        private List<Action> action;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"category", "description", "priority", "start", "addresses", "documentation", "target"})
        public static class Goal extends PlanDefinition.Goal {
            private List<RelatedArtifact.R4> documentation;

            private List<Target> target;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"measure", "detailQuantity", "detailRange", "detailCodeableConcept", "due"})
            public static class Target extends PlanDefinition.Goal.Target {

                @Override
                public Target setMeasure(CodeableConcept measure) {
                    super.setMeasure(measure);
                    return this;
                }

                @Override
                public Target setDetailQuantity(Quantity detailQuantity) {
                    super.setDetailQuantity(detailQuantity);
                    return this;
                }

                @Override
                public Target setDetailRange(Range detailRange) {
                    super.setDetailRange(detailRange);
                    return this;
                }

                @Override
                public Target setDetailCodeableConcept(CodeableConcept detailCodeableConcept) {
                    super.setDetailCodeableConcept(detailCodeableConcept);
                    return this;
                }

                @Override
                public Target setDue(Duration due) {
                    super.setDue(due);
                    return this;
                }
            }

            @Override
            public Goal setCategory(CodeableConcept category) {
                super.setCategory(category);
                return this;
            }

            @Override
            public Goal setDescription(CodeableConcept description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Goal setPriority(CodeableConcept priority) {
                super.setPriority(priority);
                return this;
            }

            @Override
            public Goal setStart(CodeableConcept start) {
                super.setStart(start);
                return this;
            }

            @Override
            public Goal setAddresses(List<CodeableConcept> addresses) {
                super.setAddresses(addresses);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "prefix",
            "title",
            "description",
            "textEquivalent",
            "priority",
            "code",
            "reason",
            "documentation",
            "goalId",
            "subjectCodeableConcept",
            "subjectReference",
            "trigger",
            "condition",
            "input",
            "output",
            "relatedAction",
            "timingDateTime",
            "timingAge",
            "timingPeriod",
            "timingDuration",
            "timingRange",
            "timingTiming",
            "participant",
            "type",
            "groupingBehavior",
            "selectionBehavior",
            "requiredBehavior",
            "precheckBehavior",
            "cardinalityBehavior",
            "definitionCanonical",
            "definitionUri",
            "transform",
            "dynamicValue",
            "action"
        })
        public static class Action extends PlanDefinition.Action {
            private List<CodeableConcept> code;

            private List<RelatedArtifact.R4> documentation;

            private List<DataRequirement> input;

            private List<DataRequirement> output;

            private List<RelatedAction> relatedAction;

            private OffsetDateTime timingDateTime;

            private Period timingPeriod;

            private List<Participant> participant;

            private List<Action> action;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"actionId", "relationship", "offsetDuration", "offsetRange"})
            public static class RelatedAction extends PlanDefinition.Action.RelatedAction {
                private String actionId;

                @Override
                public RelatedAction setRelationship(String relationship) {
                    super.setRelationship(relationship);
                    return this;
                }

                @Override
                public RelatedAction setOffsetDuration(Duration offsetDuration) {
                    super.setOffsetDuration(offsetDuration);
                    return this;
                }

                @Override
                public RelatedAction setOffsetRange(Range offsetRange) {
                    super.setOffsetRange(offsetRange);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"type", "role"})
            public static class Participant extends PlanDefinition.Action.Participant {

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
            public Action setPrefix(String prefix) {
                super.setPrefix(prefix);
                return this;
            }

            @Override
            public Action setTitle(String title) {
                super.setTitle(title);
                return this;
            }

            @Override
            public Action setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Action setTextEquivalent(String textEquivalent) {
                super.setTextEquivalent(textEquivalent);
                return this;
            }

            @Override
            public Action setPriority(String priority) {
                super.setPriority(priority);
                return this;
            }

            @Override
            public Action setReason(List<CodeableConcept> reason) {
                super.setReason(reason);
                return this;
            }

            @Override
            public Action setGoalId(List<String> goalId) {
                super.setGoalId(goalId);
                return this;
            }

            @Override
            public Action setSubjectCodeableConcept(CodeableConcept subjectCodeableConcept) {
                super.setSubjectCodeableConcept(subjectCodeableConcept);
                return this;
            }

            @Override
            public Action setSubjectReference(Reference subjectReference) {
                super.setSubjectReference(subjectReference);
                return this;
            }

            @Override
            public Action setTrigger(List<TriggerDefinition> trigger) {
                super.setTrigger(trigger);
                return this;
            }

            @Override
            public Action setCondition(List<Condition> condition) {
                super.setCondition(condition);
                return this;
            }

            @Override
            public Action setTimingAge(Age timingAge) {
                super.setTimingAge(timingAge);
                return this;
            }

            @Override
            public Action setTimingDuration(Duration timingDuration) {
                super.setTimingDuration(timingDuration);
                return this;
            }

            @Override
            public Action setTimingRange(Range timingRange) {
                super.setTimingRange(timingRange);
                return this;
            }

            @Override
            public Action setTimingTiming(Timing timingTiming) {
                super.setTimingTiming(timingTiming);
                return this;
            }

            @Override
            public Action setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Action setGroupingBehavior(String groupingBehavior) {
                super.setGroupingBehavior(groupingBehavior);
                return this;
            }

            @Override
            public Action setSelectionBehavior(String selectionBehavior) {
                super.setSelectionBehavior(selectionBehavior);
                return this;
            }

            @Override
            public Action setRequiredBehavior(String requiredBehavior) {
                super.setRequiredBehavior(requiredBehavior);
                return this;
            }

            @Override
            public Action setPrecheckBehavior(String precheckBehavior) {
                super.setPrecheckBehavior(precheckBehavior);
                return this;
            }

            @Override
            public Action setCardinalityBehavior(String cardinalityBehavior) {
                super.setCardinalityBehavior(cardinalityBehavior);
                return this;
            }

            @Override
            public Action setDefinitionCanonical(String definitionCanonical) {
                super.setDefinitionCanonical(definitionCanonical);
                return this;
            }

            @Override
            public Action setDefinitionUri(String definitionUri) {
                super.setDefinitionUri(definitionUri);
                return this;
            }

            @Override
            public Action setTransform(String transform) {
                super.setTransform(transform);
                return this;
            }

            @Override
            public Action setDynamicValue(List<DynamicValue> dynamicValue) {
                super.setDynamicValue(dynamicValue);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Action addTrigger(TriggerDefinition t) {
                super.addTrigger(t);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Action addCondition(Condition c) {
                super.addCondition(c);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Action addDynamicValue(DynamicValue d) {
                super.addDynamicValue(d);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Action addGoalId(String id) {
                super.addGoalId(id);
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
        public R4 setType(CodeableConcept type) {
            super.setType(type);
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

        @Override // re-declared from the abstract class, returning this release's class
        public R4 addLibrary(String canonical) {
            super.addLibrary(canonical);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PlanDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "subtitle",
        "type",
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
        "goal",
        "actor",
        "action",
        "asNeededBoolean",
        "asNeededCodeableConcept"
    })
    public static class R5 extends PlanDefinition implements Validatable {

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        /** Canonical URL of an {@code EvidenceVariable}. */
        private String subjectCanonical;

        private String copyrightLabel;

        private List<RelatedArtifact> relatedArtifact;

        private List<Goal> goal;

        private List<Actor> actor;

        private List<Action> action;

        private Boolean asNeededBoolean;

        private CodeableConcept asNeededCodeableConcept;

        /** {@code PlanDefinition.goal} — what the plan is trying to accomplish. */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"category", "description", "priority", "start", "addresses", "documentation", "target"})
        public static class Goal extends PlanDefinition.Goal {

            private List<RelatedArtifact> documentation;

            private List<Target> target;

            /** {@code PlanDefinition.goal.target} — a measurable target for the goal. */
            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "measure",
                "detailQuantity",
                "detailRange",
                "detailCodeableConcept",
                "detailString",
                "detailBoolean",
                "detailInteger",
                "detailRatio",
                "due"
            })
            public static class Target extends PlanDefinition.Goal.Target {
                private String detailString;
                private Boolean detailBoolean;
                private Integer detailInteger;
                private Ratio detailRatio;

                @Override
                public Target setMeasure(CodeableConcept measure) {
                    super.setMeasure(measure);
                    return this;
                }

                @Override
                public Target setDetailQuantity(Quantity detailQuantity) {
                    super.setDetailQuantity(detailQuantity);
                    return this;
                }

                @Override
                public Target setDetailRange(Range detailRange) {
                    super.setDetailRange(detailRange);
                    return this;
                }

                @Override
                public Target setDetailCodeableConcept(CodeableConcept detailCodeableConcept) {
                    super.setDetailCodeableConcept(detailCodeableConcept);
                    return this;
                }

                @Override
                public Target setDue(Duration due) {
                    super.setDue(due);
                    return this;
                }
            }

            @Override
            public Goal setCategory(CodeableConcept category) {
                super.setCategory(category);
                return this;
            }

            @Override
            public Goal setDescription(CodeableConcept description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Goal setPriority(CodeableConcept priority) {
                super.setPriority(priority);
                return this;
            }

            @Override
            public Goal setStart(CodeableConcept start) {
                super.setStart(start);
                return this;
            }

            @Override
            public Goal setAddresses(List<CodeableConcept> addresses) {
                super.setAddresses(addresses);
                return this;
            }

            public Goal addTarget(Target t) {
                this.target = Lists.add(this.target, t);
                return this;
            }
        }

        /** {@code PlanDefinition.actor} — a role the plan's actions refer to by {@code actorId}. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Actor extends BackboneElement {
            private String title;

            private String description;

            /** 1..*. */
            private List<Option> option;

            /** {@code PlanDefinition.actor.option} — who or what can fill the actor role. */
            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Option extends BackboneElement {
                /**
                 * careteam | device | group | healthcareservice | location | organization | patient |
                 * practitioner | practitionerrole | relatedperson.
                 */
                private String type;

                /** Canonical URL of a {@code CapabilityStatement}. */
                private String typeCanonical;

                private Reference typeReference;

                private CodeableConcept role;
            }

            public Actor addOption(Option o) {
                this.option = Lists.add(this.option, o);
                return this;
            }
        }

        /**
         * {@code PlanDefinition.action} — one step of the plan; recursive through {@code action}.
         *
         * <p>The FHIR {@code definition[x]} choice is one field per slot ({@link #definitionCanonical},
         * {@link #definitionUri}); {@link #validate} rejects both populated at once.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "linkId",
            "prefix",
            "title",
            "description",
            "textEquivalent",
            "priority",
            "code",
            "reason",
            "documentation",
            "goalId",
            "subjectCodeableConcept",
            "subjectReference",
            "subjectCanonical",
            "trigger",
            "condition",
            "input",
            "output",
            "relatedAction",
            "timingAge",
            "timingDuration",
            "timingRange",
            "timingTiming",
            "location",
            "participant",
            "type",
            "groupingBehavior",
            "selectionBehavior",
            "requiredBehavior",
            "precheckBehavior",
            "cardinalityBehavior",
            "definitionCanonical",
            "definitionUri",
            "transform",
            "dynamicValue",
            "action"
        })
        public static class Action extends PlanDefinition.Action implements Validatable {
            private String linkId;

            private CodeableConcept code;

            private List<RelatedArtifact> documentation;

            private String subjectCanonical;

            private List<Input> input;

            private List<Output> output;

            private List<RelatedAction> relatedAction;

            /** A {@code Location}. */
            private CodeableReference location;

            private List<Participant> participant;

            private List<Action> action;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Input extends BackboneElement implements Validatable {
                private String title;

                private DataRequirement requirement;

                private String relatedData;

                @Override
                public List<ValidationError> validate(TerminologyClient tc) {
                    List<ValidationError> errors = new ArrayList<>();
                    if ((requirement == null) == (relatedData == null)) {
                        errors.add(new ValidationError(
                                "requirement",
                                "pld-0",
                                "Input data elements must have a requirement or a relatedData, but not both"));
                    }
                    return errors;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Output extends BackboneElement implements Validatable {
                private String title;

                private DataRequirement requirement;

                private String relatedData;

                @Override
                public List<ValidationError> validate(TerminologyClient tc) {
                    List<ValidationError> errors = new ArrayList<>();
                    if ((requirement == null) == (relatedData == null)) {
                        errors.add(new ValidationError(
                                "requirement",
                                "pld-1",
                                "Output data element must have a requirement or a relatedData, but not both"));
                    }
                    return errors;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"targetId", "relationship", "endRelationship", "offsetDuration", "offsetRange"})
            public static class RelatedAction extends PlanDefinition.Action.RelatedAction {
                private String targetId;

                private String endRelationship;

                @Override
                public RelatedAction setRelationship(String relationship) {
                    super.setRelationship(relationship);
                    return this;
                }

                @Override
                public RelatedAction setOffsetDuration(Duration offsetDuration) {
                    super.setOffsetDuration(offsetDuration);
                    return this;
                }

                @Override
                public RelatedAction setOffsetRange(Range offsetRange) {
                    super.setOffsetRange(offsetRange);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"actorId", "type", "typeCanonical", "typeReference", "role", "function"})
            public static class Participant extends PlanDefinition.Action.Participant {
                private String actorId;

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
            public Action setPrefix(String prefix) {
                super.setPrefix(prefix);
                return this;
            }

            @Override
            public Action setTitle(String title) {
                super.setTitle(title);
                return this;
            }

            @Override
            public Action setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Action setTextEquivalent(String textEquivalent) {
                super.setTextEquivalent(textEquivalent);
                return this;
            }

            @Override
            public Action setPriority(String priority) {
                super.setPriority(priority);
                return this;
            }

            @Override
            public Action setReason(List<CodeableConcept> reason) {
                super.setReason(reason);
                return this;
            }

            @Override
            public Action setGoalId(List<String> goalId) {
                super.setGoalId(goalId);
                return this;
            }

            @Override
            public Action setSubjectCodeableConcept(CodeableConcept subjectCodeableConcept) {
                super.setSubjectCodeableConcept(subjectCodeableConcept);
                return this;
            }

            @Override
            public Action setSubjectReference(Reference subjectReference) {
                super.setSubjectReference(subjectReference);
                return this;
            }

            @Override
            public Action setTrigger(List<TriggerDefinition> trigger) {
                super.setTrigger(trigger);
                return this;
            }

            @Override
            public Action setCondition(List<Condition> condition) {
                super.setCondition(condition);
                return this;
            }

            @Override
            public Action setTimingAge(Age timingAge) {
                super.setTimingAge(timingAge);
                return this;
            }

            @Override
            public Action setTimingDuration(Duration timingDuration) {
                super.setTimingDuration(timingDuration);
                return this;
            }

            @Override
            public Action setTimingRange(Range timingRange) {
                super.setTimingRange(timingRange);
                return this;
            }

            @Override
            public Action setTimingTiming(Timing timingTiming) {
                super.setTimingTiming(timingTiming);
                return this;
            }

            @Override
            public Action setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Action setGroupingBehavior(String groupingBehavior) {
                super.setGroupingBehavior(groupingBehavior);
                return this;
            }

            @Override
            public Action setSelectionBehavior(String selectionBehavior) {
                super.setSelectionBehavior(selectionBehavior);
                return this;
            }

            @Override
            public Action setRequiredBehavior(String requiredBehavior) {
                super.setRequiredBehavior(requiredBehavior);
                return this;
            }

            @Override
            public Action setPrecheckBehavior(String precheckBehavior) {
                super.setPrecheckBehavior(precheckBehavior);
                return this;
            }

            @Override
            public Action setCardinalityBehavior(String cardinalityBehavior) {
                super.setCardinalityBehavior(cardinalityBehavior);
                return this;
            }

            @Override
            public Action setDefinitionCanonical(String definitionCanonical) {
                super.setDefinitionCanonical(definitionCanonical);
                return this;
            }

            @Override
            public Action setDefinitionUri(String definitionUri) {
                super.setDefinitionUri(definitionUri);
                return this;
            }

            @Override
            public Action setTransform(String transform) {
                super.setTransform(transform);
                return this;
            }

            @Override
            public Action setDynamicValue(List<DynamicValue> dynamicValue) {
                super.setDynamicValue(dynamicValue);
                return this;
            }

            public Action addInput(Input i) {
                this.input = Lists.add(this.input, i);
                return this;
            }

            public Action addOutput(Output o) {
                this.output = Lists.add(this.output, o);
                return this;
            }

            public Action addRelatedAction(RelatedAction r) {
                this.relatedAction = Lists.add(this.relatedAction, r);
                return this;
            }

            public Action addParticipant(Participant p) {
                this.participant = Lists.add(this.participant, p);
                return this;
            }

            public Action addAction(Action a) {
                this.action = Lists.add(this.action, a);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Action addTrigger(TriggerDefinition t) {
                super.addTrigger(t);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Action addCondition(Condition c) {
                super.addCondition(c);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Action addDynamicValue(DynamicValue d) {
                super.addDynamicValue(d);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Action addGoalId(String id) {
                super.addGoalId(id);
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
        public R5 setType(CodeableConcept type) {
            super.setType(type);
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

        public R5 addActor(Actor a) {
            this.actor = Lists.add(this.actor, a);
            return this;
        }

        public R5 addGoal(Goal g) {
            this.goal = Lists.add(this.goal, g);
            return this;
        }

        public R5 addAction(Action a) {
            this.action = Lists.add(this.action, a);
            return this;
        }

        /** Every action in the tree, depth-first, parents before children. */
        public List<Action> allActions() {
            List<Action> out = new ArrayList<>();
            collect(action, out);
            return out;
        }

        private static void collect(List<Action> actions, List<Action> out) {
            if (actions == null) {
                return;
            }
            for (Action a : actions) {
                if (a == null) {
                    continue;
                }
                out.add(a);
                collect(a.getAction(), out);
            }
        }

        @Override
        public List<ValidationError> validate(TerminologyClient tc) {
            List<ValidationError> errors = new ArrayList<>();
            if (getName() != null && !NAME_PATTERN.matcher(getName()).matches()) {
                errors.add(new ValidationError(
                        "name", "cnl-0", "PlanDefinition.name should match ^[A-Z]([A-Za-z0-9_]){1,254}$"));
            }
            Set<String> goalIds = new HashSet<>();
            if (goal != null) {
                for (Goal g : goal) {
                    if (g != null && g.getId() != null) {
                        goalIds.add(g.getId());
                    }
                }
            }
            List<Action> actions = allActions();
            Set<String> actionIds = new HashSet<>();
            for (Action a : actions) {
                if (a.getId() != null) {
                    actionIds.add(a.getId());
                }
            }
            for (Action a : actions) {
                if (a.getGoalId() != null) {
                    for (String gid : a.getGoalId()) {
                        if (gid != null && !goalIds.contains(gid)) {
                            errors.add(new ValidationError(
                                    "action", "pld-3", "action.goalId '" + gid + "' does not reference a goal.id"));
                        }
                    }
                }
                if (a.getRelatedAction() != null) {
                    for (var ra : a.getRelatedAction()) {
                        if (ra != null && ra.getTargetId() != null && !actionIds.contains(ra.getTargetId())) {
                            errors.add(new ValidationError(
                                    "action",
                                    "pld-4",
                                    "relatedAction.targetId '" + ra.getTargetId()
                                            + "' does not reference an action.id"));
                        }
                    }
                }
            }
            return errors;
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PlanDefinition", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "subtitle",
        "type",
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
        "goal",
        "actor",
        "action",
        "asNeededBoolean",
        "asNeededCodeableConcept"
    })
    public static class R6 extends PlanDefinition {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String subjectCanonical;

        private String copyrightLabel;

        private List<RelatedArtifact> relatedArtifact;

        private List<Goal> goal;

        private List<Actor> actor;

        private List<Action> action;

        private Boolean asNeededBoolean;

        private CodeableConcept asNeededCodeableConcept;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"category", "description", "priority", "start", "addresses", "documentation", "target"})
        public static class Goal extends PlanDefinition.Goal {
            private List<RelatedArtifact> documentation;

            private List<Target> target;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "measure",
                "detailQuantity",
                "detailRange",
                "detailCodeableConcept",
                "detailString",
                "detailBoolean",
                "detailInteger",
                "detailRatio",
                "due"
            })
            public static class Target extends PlanDefinition.Goal.Target {
                private String detailString;

                private Boolean detailBoolean;

                private Integer detailInteger;

                private Ratio detailRatio;

                @Override
                public Target setMeasure(CodeableConcept measure) {
                    super.setMeasure(measure);
                    return this;
                }

                @Override
                public Target setDetailQuantity(Quantity detailQuantity) {
                    super.setDetailQuantity(detailQuantity);
                    return this;
                }

                @Override
                public Target setDetailRange(Range detailRange) {
                    super.setDetailRange(detailRange);
                    return this;
                }

                @Override
                public Target setDetailCodeableConcept(CodeableConcept detailCodeableConcept) {
                    super.setDetailCodeableConcept(detailCodeableConcept);
                    return this;
                }

                @Override
                public Target setDue(Duration due) {
                    super.setDue(due);
                    return this;
                }
            }

            @Override
            public Goal setCategory(CodeableConcept category) {
                super.setCategory(category);
                return this;
            }

            @Override
            public Goal setDescription(CodeableConcept description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Goal setPriority(CodeableConcept priority) {
                super.setPriority(priority);
                return this;
            }

            @Override
            public Goal setStart(CodeableConcept start) {
                super.setStart(start);
                return this;
            }

            @Override
            public Goal setAddresses(List<CodeableConcept> addresses) {
                super.setAddresses(addresses);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Actor extends BackboneElement {
            private String title;

            private String description;

            private List<Option> option;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Option extends BackboneElement {
                private String type;

                private String typeCanonical;

                private Reference typeReference;

                private CodeableConcept role;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "linkId",
            "prefix",
            "title",
            "description",
            "textEquivalent",
            "priority",
            "code",
            "reason",
            "documentation",
            "goalId",
            "subjectCodeableConcept",
            "subjectReference",
            "subjectCanonical",
            "trigger",
            "condition",
            "input",
            "output",
            "relatedAction",
            "timingAge",
            "timingDuration",
            "timingRange",
            "timingTiming",
            "timingRelativeTime",
            "location",
            "participant",
            "type",
            "applicabilityBehavior",
            "groupingBehavior",
            "selectionBehavior",
            "requiredBehavior",
            "precheckBehavior",
            "cardinalityBehavior",
            "definitionCanonical",
            "definitionUri",
            "transform",
            "dynamicValue",
            "action"
        })
        public static class Action extends PlanDefinition.Action {
            private String linkId;

            private CodeableConcept code;

            private List<RelatedArtifact> documentation;

            private String subjectCanonical;

            private List<Input> input;

            private List<Output> output;

            private List<RelatedAction> relatedAction;

            private RelativeTime timingRelativeTime;

            private CodeableReference location;

            private List<Participant> participant;

            private String applicabilityBehavior;

            private List<Action> action;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Input extends BackboneElement {
                private String title;

                private DataRequirement requirement;

                private String relatedData;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Output extends BackboneElement {
                private String title;

                private DataRequirement requirement;

                private String relatedData;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"targetId", "relationship", "endRelationship", "offsetDuration", "offsetRange"})
            public static class RelatedAction extends PlanDefinition.Action.RelatedAction {
                private String targetId;

                private String endRelationship;

                @Override
                public RelatedAction setRelationship(String relationship) {
                    super.setRelationship(relationship);
                    return this;
                }

                @Override
                public RelatedAction setOffsetDuration(Duration offsetDuration) {
                    super.setOffsetDuration(offsetDuration);
                    return this;
                }

                @Override
                public RelatedAction setOffsetRange(Range offsetRange) {
                    super.setOffsetRange(offsetRange);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"actorId", "type", "typeCanonical", "typeReference", "role", "function"})
            public static class Participant extends PlanDefinition.Action.Participant {
                private String actorId;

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
            public Action setPrefix(String prefix) {
                super.setPrefix(prefix);
                return this;
            }

            @Override
            public Action setTitle(String title) {
                super.setTitle(title);
                return this;
            }

            @Override
            public Action setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Action setTextEquivalent(String textEquivalent) {
                super.setTextEquivalent(textEquivalent);
                return this;
            }

            @Override
            public Action setPriority(String priority) {
                super.setPriority(priority);
                return this;
            }

            @Override
            public Action setReason(List<CodeableConcept> reason) {
                super.setReason(reason);
                return this;
            }

            @Override
            public Action setGoalId(List<String> goalId) {
                super.setGoalId(goalId);
                return this;
            }

            @Override
            public Action setSubjectCodeableConcept(CodeableConcept subjectCodeableConcept) {
                super.setSubjectCodeableConcept(subjectCodeableConcept);
                return this;
            }

            @Override
            public Action setSubjectReference(Reference subjectReference) {
                super.setSubjectReference(subjectReference);
                return this;
            }

            @Override
            public Action setTrigger(List<TriggerDefinition> trigger) {
                super.setTrigger(trigger);
                return this;
            }

            @Override
            public Action setCondition(List<Condition> condition) {
                super.setCondition(condition);
                return this;
            }

            @Override
            public Action setTimingAge(Age timingAge) {
                super.setTimingAge(timingAge);
                return this;
            }

            @Override
            public Action setTimingDuration(Duration timingDuration) {
                super.setTimingDuration(timingDuration);
                return this;
            }

            @Override
            public Action setTimingRange(Range timingRange) {
                super.setTimingRange(timingRange);
                return this;
            }

            @Override
            public Action setTimingTiming(Timing timingTiming) {
                super.setTimingTiming(timingTiming);
                return this;
            }

            @Override
            public Action setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Action setGroupingBehavior(String groupingBehavior) {
                super.setGroupingBehavior(groupingBehavior);
                return this;
            }

            @Override
            public Action setSelectionBehavior(String selectionBehavior) {
                super.setSelectionBehavior(selectionBehavior);
                return this;
            }

            @Override
            public Action setRequiredBehavior(String requiredBehavior) {
                super.setRequiredBehavior(requiredBehavior);
                return this;
            }

            @Override
            public Action setPrecheckBehavior(String precheckBehavior) {
                super.setPrecheckBehavior(precheckBehavior);
                return this;
            }

            @Override
            public Action setCardinalityBehavior(String cardinalityBehavior) {
                super.setCardinalityBehavior(cardinalityBehavior);
                return this;
            }

            @Override
            public Action setDefinitionCanonical(String definitionCanonical) {
                super.setDefinitionCanonical(definitionCanonical);
                return this;
            }

            @Override
            public Action setDefinitionUri(String definitionUri) {
                super.setDefinitionUri(definitionUri);
                return this;
            }

            @Override
            public Action setTransform(String transform) {
                super.setTransform(transform);
                return this;
            }

            @Override
            public Action setDynamicValue(List<DynamicValue> dynamicValue) {
                super.setDynamicValue(dynamicValue);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Action addTrigger(TriggerDefinition t) {
                super.addTrigger(t);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Action addCondition(Condition c) {
                super.addCondition(c);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Action addDynamicValue(DynamicValue d) {
                super.addDynamicValue(d);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Action addGoalId(String id) {
                super.addGoalId(id);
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
        public R6 setType(CodeableConcept type) {
            super.setType(type);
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

        @Override // re-declared from the abstract class, returning this release's class
        public R6 addLibrary(String canonical) {
            super.addLibrary(canonical);
            return this;
        }
    }
}
