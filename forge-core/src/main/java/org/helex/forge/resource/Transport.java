package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Address;
import org.helex.forge.datatype.Age;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.Availability;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.Count;
import org.helex.forge.datatype.DataRequirement;
import org.helex.forge.datatype.Distance;
import org.helex.forge.datatype.Dosage;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.ExtendedContactDetail;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Meta;
import org.helex.forge.datatype.Money;
import org.helex.forge.datatype.ParameterDefinition;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.RatioRange;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.SampledData;
import org.helex.forge.datatype.Signature;
import org.helex.forge.datatype.Timing;
import org.helex.forge.datatype.TriggerDefinition;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Transport")
public abstract class Transport extends DomainResource {
    private List<Identifier> identifier;

    private String instantiatesCanonical;

    private String instantiatesUri;

    private List<Reference> basedOn;

    private Identifier groupIdentifier;

    private List<Reference> partOf;

    private String status;

    private CodeableConcept statusReason;

    private String intent;

    private String priority;

    private CodeableConcept code;

    private String description;

    private Reference focus;

    @JsonProperty("for")
    private Reference for_;

    private Reference encounter;

    private OffsetDateTime completionTime;

    private OffsetDateTime authoredOn;

    private OffsetDateTime lastModified;

    private Reference requester;

    private List<CodeableConcept> performerType;

    private Reference owner;

    private Reference location;

    private List<Reference> insurance;

    private List<Annotation> note;

    private List<Reference> relevantHistory;

    private Restriction restriction;

    private List<Input> input;

    private List<Output> output;

    private Reference requestedLocation;

    private Reference currentLocation;

    private CodeableReference reason;

    private Reference history;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Restriction extends BackboneElement {
        private Integer repetitions;

        private Period period;

        private List<Reference> recipient;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Input extends BackboneElement {
        private CodeableConcept type;

        private String valueBase64Binary;

        private Boolean valueBoolean;

        private String valueCanonical;

        private String valueCode;

        private LocalDate valueDate;

        private OffsetDateTime valueDateTime;

        private BigDecimal valueDecimal;

        private String valueId;

        private OffsetDateTime valueInstant;

        private Integer valueInteger;

        private Long valueInteger64;

        private String valueMarkdown;

        private String valueOid;

        private Integer valuePositiveInt;

        private String valueString;

        private LocalTime valueTime;

        private Integer valueUnsignedInt;

        private String valueUri;

        private String valueUrl;

        private String valueUuid;

        private Address valueAddress;

        private Age valueAge;

        private Annotation valueAnnotation;

        private Attachment valueAttachment;

        private CodeableConcept valueCodeableConcept;

        private CodeableReference valueCodeableReference;

        private Coding valueCoding;

        private ContactPoint valueContactPoint;

        private Count valueCount;

        private Distance valueDistance;

        private Duration valueDuration;

        private HumanName valueHumanName;

        private Identifier valueIdentifier;

        private Money valueMoney;

        private Period valuePeriod;

        private Quantity valueQuantity;

        private Range valueRange;

        private Ratio valueRatio;

        private RatioRange valueRatioRange;

        private Reference valueReference;

        private SampledData valueSampledData;

        private Signature valueSignature;

        private Timing valueTiming;

        private ContactDetail valueContactDetail;

        private DataRequirement valueDataRequirement;

        private Expression valueExpression;

        private ParameterDefinition valueParameterDefinition;

        private RelatedArtifact valueRelatedArtifact;

        private TriggerDefinition valueTriggerDefinition;

        private UsageContext valueUsageContext;

        private Availability valueAvailability;

        private ExtendedContactDetail valueExtendedContactDetail;

        private Dosage valueDosage;

        private Meta valueMeta;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Output extends BackboneElement {
        private CodeableConcept type;

        private String valueBase64Binary;

        private Boolean valueBoolean;

        private String valueCanonical;

        private String valueCode;

        private LocalDate valueDate;

        private OffsetDateTime valueDateTime;

        private BigDecimal valueDecimal;

        private String valueId;

        private OffsetDateTime valueInstant;

        private Integer valueInteger;

        private Long valueInteger64;

        private String valueMarkdown;

        private String valueOid;

        private Integer valuePositiveInt;

        private String valueString;

        private LocalTime valueTime;

        private Integer valueUnsignedInt;

        private String valueUri;

        private String valueUrl;

        private String valueUuid;

        private Address valueAddress;

        private Age valueAge;

        private Annotation valueAnnotation;

        private Attachment valueAttachment;

        private CodeableConcept valueCodeableConcept;

        private CodeableReference valueCodeableReference;

        private Coding valueCoding;

        private ContactPoint valueContactPoint;

        private Count valueCount;

        private Distance valueDistance;

        private Duration valueDuration;

        private HumanName valueHumanName;

        private Identifier valueIdentifier;

        private Money valueMoney;

        private Period valuePeriod;

        private Quantity valueQuantity;

        private Range valueRange;

        private Ratio valueRatio;

        private RatioRange valueRatioRange;

        private Reference valueReference;

        private SampledData valueSampledData;

        private Signature valueSignature;

        private Timing valueTiming;

        private ContactDetail valueContactDetail;

        private DataRequirement valueDataRequirement;

        private Expression valueExpression;

        private ParameterDefinition valueParameterDefinition;

        private RelatedArtifact valueRelatedArtifact;

        private TriggerDefinition valueTriggerDefinition;

        private UsageContext valueUsageContext;

        private Availability valueAvailability;

        private ExtendedContactDetail valueExtendedContactDetail;

        private Dosage valueDosage;

        private Meta valueMeta;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Transport", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "groupIdentifier",
        "partOf",
        "status",
        "statusReason",
        "intent",
        "priority",
        "code",
        "description",
        "focus",
        "for",
        "encounter",
        "completionTime",
        "authoredOn",
        "lastModified",
        "requester",
        "performerType",
        "owner",
        "location",
        "insurance",
        "note",
        "relevantHistory",
        "restriction",
        "input",
        "output",
        "requestedLocation",
        "currentLocation",
        "reason",
        "history"
    })
    public static class R5 extends Transport {
        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setInstantiatesCanonical(String instantiatesCanonical) {
            super.setInstantiatesCanonical(instantiatesCanonical);
            return this;
        }

        @Override
        public R5 setInstantiatesUri(String instantiatesUri) {
            super.setInstantiatesUri(instantiatesUri);
            return this;
        }

        @Override
        public R5 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R5 setGroupIdentifier(Identifier groupIdentifier) {
            super.setGroupIdentifier(groupIdentifier);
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
        public R5 setStatusReason(CodeableConcept statusReason) {
            super.setStatusReason(statusReason);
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
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setFocus(Reference focus) {
            super.setFocus(focus);
            return this;
        }

        @Override
        public R5 setFor_(Reference for_) {
            super.setFor_(for_);
            return this;
        }

        @Override
        public R5 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R5 setCompletionTime(OffsetDateTime completionTime) {
            super.setCompletionTime(completionTime);
            return this;
        }

        @Override
        public R5 setAuthoredOn(OffsetDateTime authoredOn) {
            super.setAuthoredOn(authoredOn);
            return this;
        }

        @Override
        public R5 setLastModified(OffsetDateTime lastModified) {
            super.setLastModified(lastModified);
            return this;
        }

        @Override
        public R5 setRequester(Reference requester) {
            super.setRequester(requester);
            return this;
        }

        @Override
        public R5 setPerformerType(List<CodeableConcept> performerType) {
            super.setPerformerType(performerType);
            return this;
        }

        @Override
        public R5 setOwner(Reference owner) {
            super.setOwner(owner);
            return this;
        }

        @Override
        public R5 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R5 setInsurance(List<Reference> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setRelevantHistory(List<Reference> relevantHistory) {
            super.setRelevantHistory(relevantHistory);
            return this;
        }

        @Override
        public R5 setRestriction(Restriction restriction) {
            super.setRestriction(restriction);
            return this;
        }

        @Override
        public R5 setInput(List<Input> input) {
            super.setInput(input);
            return this;
        }

        @Override
        public R5 setOutput(List<Output> output) {
            super.setOutput(output);
            return this;
        }

        @Override
        public R5 setRequestedLocation(Reference requestedLocation) {
            super.setRequestedLocation(requestedLocation);
            return this;
        }

        @Override
        public R5 setCurrentLocation(Reference currentLocation) {
            super.setCurrentLocation(currentLocation);
            return this;
        }

        @Override
        public R5 setReason(CodeableReference reason) {
            super.setReason(reason);
            return this;
        }

        @Override
        public R5 setHistory(Reference history) {
            super.setHistory(history);
            return this;
        }
    }
}
