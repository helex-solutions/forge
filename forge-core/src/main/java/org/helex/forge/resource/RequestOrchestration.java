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
import org.helex.forge.datatype.DataRequirement;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.RelativeTime;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RequestOrchestration")
public abstract class RequestOrchestration extends DomainResource {
    private List<Identifier> identifier;

    private List<String> instantiatesCanonical;

    private List<String> instantiatesUri;

    private List<Reference> basedOn;

    private List<Reference> replaces;

    private Identifier groupIdentifier;

    private String status;

    private String intent;

    private String priority;

    private CodeableConcept code;

    private Reference subject;

    private Reference encounter;

    private OffsetDateTime authoredOn;

    private Reference author;

    private List<Annotation> note;

    public abstract List<? extends Action> getAction();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Action extends BackboneElement {
        private String prefix;

        private String title;

        private String description;

        private String textEquivalent;

        private String priority;

        private List<CodeableConcept> code;

        private List<Condition> condition;

        private OffsetDateTime timingDateTime;

        private Age timingAge;

        private Period timingPeriod;

        private Duration timingDuration;

        private Range timingRange;

        private Timing timingTiming;

        private CodeableConcept type;

        private String groupingBehavior;

        private String selectionBehavior;

        private String requiredBehavior;

        private String precheckBehavior;

        private String cardinalityBehavior;

        private Reference resource;

        public abstract List<? extends RelatedAction> getRelatedAction();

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
        public abstract static class RelatedAction extends BackboneElement {
            private String relationship;

            private Duration offsetDuration;

            private Range offsetRange;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RequestGroup", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "replaces",
        "groupIdentifier",
        "status",
        "intent",
        "priority",
        "code",
        "subject",
        "encounter",
        "authoredOn",
        "author",
        "reasonCode",
        "reasonReference",
        "note",
        "action"
    })
    public static class R4 extends RequestOrchestration {
        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private List<Action> action;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setInstantiatesCanonical(List<String> instantiatesCanonical) {
            super.setInstantiatesCanonical(instantiatesCanonical);
            return this;
        }

        @Override
        public R4 setInstantiatesUri(List<String> instantiatesUri) {
            super.setInstantiatesUri(instantiatesUri);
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
        public R4 setGroupIdentifier(Identifier groupIdentifier) {
            super.setGroupIdentifier(groupIdentifier);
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
        public R4 setPriority(String priority) {
            super.setPriority(priority);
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
        public R4 setAuthoredOn(OffsetDateTime authoredOn) {
            super.setAuthoredOn(authoredOn);
            return this;
        }

        @Override
        public R4 setAuthor(Reference author) {
            super.setAuthor(author);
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
        @ElementOrder({
            "prefix",
            "title",
            "description",
            "textEquivalent",
            "priority",
            "code",
            "documentation",
            "condition",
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
            "resource",
            "action"
        })
        public static class Action extends RequestOrchestration.Action {
            private List<RelatedArtifact.R4> documentation;

            private List<RelatedAction> relatedAction;

            private List<Reference> participant;

            private List<Action> action;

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
            public Action setCode(List<CodeableConcept> code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Action setCondition(List<RequestOrchestration.Action.Condition> condition) {
                super.setCondition(condition);
                return this;
            }

            @Override
            public Action setTimingDateTime(OffsetDateTime timingDateTime) {
                super.setTimingDateTime(timingDateTime);
                return this;
            }

            @Override
            public Action setTimingAge(Age timingAge) {
                super.setTimingAge(timingAge);
                return this;
            }

            @Override
            public Action setTimingPeriod(Period timingPeriod) {
                super.setTimingPeriod(timingPeriod);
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
            public Action setResource(Reference resource) {
                super.setResource(resource);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"actionId", "relationship", "offsetDuration", "offsetRange"})
            public static class RelatedAction extends RequestOrchestration.Action.RelatedAction {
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
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RequestOrchestration", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "replaces",
        "groupIdentifier",
        "status",
        "intent",
        "priority",
        "code",
        "subject",
        "encounter",
        "authoredOn",
        "author",
        "reason",
        "goal",
        "note",
        "action"
    })
    public static class R5 extends RequestOrchestration {
        private List<CodeableReference> reason;

        private List<Reference> goal;

        private List<Action> action;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setInstantiatesCanonical(List<String> instantiatesCanonical) {
            super.setInstantiatesCanonical(instantiatesCanonical);
            return this;
        }

        @Override
        public R5 setInstantiatesUri(List<String> instantiatesUri) {
            super.setInstantiatesUri(instantiatesUri);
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
        public R5 setGroupIdentifier(Identifier groupIdentifier) {
            super.setGroupIdentifier(groupIdentifier);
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
        public R5 setPriority(String priority) {
            super.setPriority(priority);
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
        public R5 setAuthoredOn(OffsetDateTime authoredOn) {
            super.setAuthoredOn(authoredOn);
            return this;
        }

        @Override
        public R5 setAuthor(Reference author) {
            super.setAuthor(author);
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
        @ElementOrder({
            "linkId",
            "prefix",
            "title",
            "description",
            "textEquivalent",
            "priority",
            "code",
            "documentation",
            "goal",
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
            "location",
            "participant",
            "type",
            "groupingBehavior",
            "selectionBehavior",
            "requiredBehavior",
            "precheckBehavior",
            "cardinalityBehavior",
            "resource",
            "definitionCanonical",
            "definitionUri",
            "transform",
            "dynamicValue",
            "action"
        })
        public static class Action extends RequestOrchestration.Action {
            private String linkId;

            private List<RelatedArtifact> documentation;

            private List<Reference> goal;

            private List<Input> input;

            private List<Output> output;

            private List<RelatedAction> relatedAction;

            private CodeableReference location;

            private List<Participant> participant;

            private String definitionCanonical;

            private String definitionUri;

            private String transform;

            private List<DynamicValue> dynamicValue;

            private List<Action> action;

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
            public Action setCode(List<CodeableConcept> code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Action setCondition(List<RequestOrchestration.Action.Condition> condition) {
                super.setCondition(condition);
                return this;
            }

            @Override
            public Action setTimingDateTime(OffsetDateTime timingDateTime) {
                super.setTimingDateTime(timingDateTime);
                return this;
            }

            @Override
            public Action setTimingAge(Age timingAge) {
                super.setTimingAge(timingAge);
                return this;
            }

            @Override
            public Action setTimingPeriod(Period timingPeriod) {
                super.setTimingPeriod(timingPeriod);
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
            public Action setResource(Reference resource) {
                super.setResource(resource);
                return this;
            }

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
            public static class RelatedAction extends RequestOrchestration.Action.RelatedAction {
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
            public static class Participant extends BackboneElement {
                private String type;

                private String typeCanonical;

                private Reference typeReference;

                private CodeableConcept role;

                private CodeableConcept function;

                private String actorCanonical;

                private Reference actorReference;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class DynamicValue extends BackboneElement {
                private String path;

                private Expression expression;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RequestOrchestration", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "replaces",
        "groupIdentifier",
        "status",
        "intent",
        "priority",
        "code",
        "subject",
        "encounter",
        "authoredOn",
        "author",
        "reason",
        "goal",
        "note",
        "action"
    })
    public static class R6 extends RequestOrchestration {
        private List<CodeableReference> reason;

        private List<Reference> goal;

        private List<Action> action;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setInstantiatesCanonical(List<String> instantiatesCanonical) {
            super.setInstantiatesCanonical(instantiatesCanonical);
            return this;
        }

        @Override
        public R6 setInstantiatesUri(List<String> instantiatesUri) {
            super.setInstantiatesUri(instantiatesUri);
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
        public R6 setGroupIdentifier(Identifier groupIdentifier) {
            super.setGroupIdentifier(groupIdentifier);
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
        public R6 setPriority(String priority) {
            super.setPriority(priority);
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
        public R6 setAuthoredOn(OffsetDateTime authoredOn) {
            super.setAuthoredOn(authoredOn);
            return this;
        }

        @Override
        public R6 setAuthor(Reference author) {
            super.setAuthor(author);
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
        @ElementOrder({
            "linkId",
            "prefix",
            "title",
            "description",
            "textEquivalent",
            "priority",
            "code",
            "documentation",
            "goal",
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
            "resource",
            "definitionCanonical",
            "definitionUri",
            "transform",
            "dynamicValue",
            "action"
        })
        public static class Action extends RequestOrchestration.Action {
            private String linkId;

            private List<RelatedArtifact> documentation;

            private List<Reference> goal;

            private List<Input> input;

            private List<Output> output;

            private List<RelatedAction> relatedAction;

            private RelativeTime timingRelativeTime;

            private CodeableReference location;

            private List<Participant> participant;

            private String applicabilityBehavior;

            private String definitionCanonical;

            private String definitionUri;

            private String transform;

            private List<DynamicValue> dynamicValue;

            private List<Action> action;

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
            public Action setCode(List<CodeableConcept> code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Action setCondition(List<RequestOrchestration.Action.Condition> condition) {
                super.setCondition(condition);
                return this;
            }

            @Override
            public Action setTimingDateTime(OffsetDateTime timingDateTime) {
                super.setTimingDateTime(timingDateTime);
                return this;
            }

            @Override
            public Action setTimingAge(Age timingAge) {
                super.setTimingAge(timingAge);
                return this;
            }

            @Override
            public Action setTimingPeriod(Period timingPeriod) {
                super.setTimingPeriod(timingPeriod);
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
            public Action setResource(Reference resource) {
                super.setResource(resource);
                return this;
            }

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
            public static class RelatedAction extends RequestOrchestration.Action.RelatedAction {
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
            public static class Participant extends BackboneElement {
                private String type;

                private String typeCanonical;

                private Reference typeReference;

                private CodeableConcept role;

                private CodeableConcept function;

                private String actorCanonical;

                private Reference actorReference;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class DynamicValue extends BackboneElement {
                private String path;

                private Expression expression;
            }
        }
    }
}
