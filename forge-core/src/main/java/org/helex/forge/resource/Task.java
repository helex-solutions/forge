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
import org.helex.forge.datatype.Contributor;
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
import org.helex.forge.datatype.VirtualServiceDetail;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Task")
public abstract class Task extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private Identifier groupIdentifier;

    private List<Reference> partOf;

    private String status;

    private CodeableConcept businessStatus;

    private String intent;

    private String priority;

    private CodeableConcept code;

    private String description;

    @JsonProperty("for")
    private Reference for_;

    private Reference encounter;

    private Period executionPeriod;

    private OffsetDateTime authoredOn;

    private OffsetDateTime lastModified;

    private Reference requester;

    private Reference owner;

    private Reference location;

    private List<Reference> insurance;

    private List<Annotation> note;

    private List<Reference> relevantHistory;

    private Restriction restriction;

    public abstract List<? extends Input> getInput();

    public abstract List<? extends Output> getOutput();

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
    public abstract static class Input extends BackboneElement {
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

        private Reference valueReference;

        private Signature valueSignature;

        private Timing valueTiming;

        private ContactDetail valueContactDetail;

        private DataRequirement valueDataRequirement;

        private Expression valueExpression;

        private ParameterDefinition valueParameterDefinition;

        private TriggerDefinition valueTriggerDefinition;

        private UsageContext valueUsageContext;

        private Meta valueMeta;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Output extends BackboneElement {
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

        private Reference valueReference;

        private Signature valueSignature;

        private Timing valueTiming;

        private ContactDetail valueContactDetail;

        private DataRequirement valueDataRequirement;

        private Expression valueExpression;

        private ParameterDefinition valueParameterDefinition;

        private TriggerDefinition valueTriggerDefinition;

        private UsageContext valueUsageContext;

        private Meta valueMeta;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Task", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "groupIdentifier",
        "partOf",
        "status",
        "statusReason",
        "businessStatus",
        "intent",
        "priority",
        "code",
        "description",
        "focus",
        "for",
        "encounter",
        "executionPeriod",
        "authoredOn",
        "lastModified",
        "requester",
        "performerType",
        "owner",
        "location",
        "reasonCode",
        "reasonReference",
        "insurance",
        "note",
        "relevantHistory",
        "restriction",
        "input",
        "output"
    })
    public static class R4 extends Task {
        private String instantiatesCanonical;

        private String instantiatesUri;

        private CodeableConcept statusReason;

        private Reference focus;

        private List<CodeableConcept> performerType;

        private CodeableConcept reasonCode;

        private Reference reasonReference;

        private List<Input> input;

        private List<Output> output;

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
        public R4 setGroupIdentifier(Identifier groupIdentifier) {
            super.setGroupIdentifier(groupIdentifier);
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
        public R4 setBusinessStatus(CodeableConcept businessStatus) {
            super.setBusinessStatus(businessStatus);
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
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setFor_(Reference for_) {
            super.setFor_(for_);
            return this;
        }

        @Override
        public R4 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R4 setExecutionPeriod(Period executionPeriod) {
            super.setExecutionPeriod(executionPeriod);
            return this;
        }

        @Override
        public R4 setAuthoredOn(OffsetDateTime authoredOn) {
            super.setAuthoredOn(authoredOn);
            return this;
        }

        @Override
        public R4 setLastModified(OffsetDateTime lastModified) {
            super.setLastModified(lastModified);
            return this;
        }

        @Override
        public R4 setRequester(Reference requester) {
            super.setRequester(requester);
            return this;
        }

        @Override
        public R4 setOwner(Reference owner) {
            super.setOwner(owner);
            return this;
        }

        @Override
        public R4 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R4 setInsurance(List<Reference> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setRelevantHistory(List<Reference> relevantHistory) {
            super.setRelevantHistory(relevantHistory);
            return this;
        }

        @Override
        public R4 setRestriction(Restriction restriction) {
            super.setRestriction(restriction);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueBase64Binary",
            "valueBoolean",
            "valueCanonical",
            "valueCode",
            "valueDate",
            "valueDateTime",
            "valueDecimal",
            "valueId",
            "valueInstant",
            "valueInteger",
            "valueMarkdown",
            "valueOid",
            "valuePositiveInt",
            "valueString",
            "valueTime",
            "valueUnsignedInt",
            "valueUri",
            "valueUrl",
            "valueUuid",
            "valueAddress",
            "valueAge",
            "valueAnnotation",
            "valueAttachment",
            "valueCodeableConcept",
            "valueCoding",
            "valueContactPoint",
            "valueCount",
            "valueDistance",
            "valueDuration",
            "valueHumanName",
            "valueIdentifier",
            "valueMoney",
            "valuePeriod",
            "valueQuantity",
            "valueRange",
            "valueRatio",
            "valueReference",
            "valueSampledData",
            "valueSignature",
            "valueTiming",
            "valueContactDetail",
            "valueContributor",
            "valueDataRequirement",
            "valueExpression",
            "valueParameterDefinition",
            "valueRelatedArtifact",
            "valueTriggerDefinition",
            "valueUsageContext",
            "valueDosage",
            "valueMeta"
        })
        public static class Input extends Task.Input {
            private SampledData.R4 valueSampledData;

            private Contributor valueContributor;

            private RelatedArtifact.R4 valueRelatedArtifact;

            private Dosage.R4 valueDosage;

            @Override
            public Input setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Input setValueBase64Binary(String valueBase64Binary) {
                super.setValueBase64Binary(valueBase64Binary);
                return this;
            }

            @Override
            public Input setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Input setValueCanonical(String valueCanonical) {
                super.setValueCanonical(valueCanonical);
                return this;
            }

            @Override
            public Input setValueCode(String valueCode) {
                super.setValueCode(valueCode);
                return this;
            }

            @Override
            public Input setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Input setValueDateTime(OffsetDateTime valueDateTime) {
                super.setValueDateTime(valueDateTime);
                return this;
            }

            @Override
            public Input setValueDecimal(BigDecimal valueDecimal) {
                super.setValueDecimal(valueDecimal);
                return this;
            }

            @Override
            public Input setValueId(String valueId) {
                super.setValueId(valueId);
                return this;
            }

            @Override
            public Input setValueInstant(OffsetDateTime valueInstant) {
                super.setValueInstant(valueInstant);
                return this;
            }

            @Override
            public Input setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Input setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Input setValueOid(String valueOid) {
                super.setValueOid(valueOid);
                return this;
            }

            @Override
            public Input setValuePositiveInt(Integer valuePositiveInt) {
                super.setValuePositiveInt(valuePositiveInt);
                return this;
            }

            @Override
            public Input setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public Input setValueTime(LocalTime valueTime) {
                super.setValueTime(valueTime);
                return this;
            }

            @Override
            public Input setValueUnsignedInt(Integer valueUnsignedInt) {
                super.setValueUnsignedInt(valueUnsignedInt);
                return this;
            }

            @Override
            public Input setValueUri(String valueUri) {
                super.setValueUri(valueUri);
                return this;
            }

            @Override
            public Input setValueUrl(String valueUrl) {
                super.setValueUrl(valueUrl);
                return this;
            }

            @Override
            public Input setValueUuid(String valueUuid) {
                super.setValueUuid(valueUuid);
                return this;
            }

            @Override
            public Input setValueAddress(Address valueAddress) {
                super.setValueAddress(valueAddress);
                return this;
            }

            @Override
            public Input setValueAge(Age valueAge) {
                super.setValueAge(valueAge);
                return this;
            }

            @Override
            public Input setValueAnnotation(Annotation valueAnnotation) {
                super.setValueAnnotation(valueAnnotation);
                return this;
            }

            @Override
            public Input setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public Input setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Input setValueCoding(Coding valueCoding) {
                super.setValueCoding(valueCoding);
                return this;
            }

            @Override
            public Input setValueContactPoint(ContactPoint valueContactPoint) {
                super.setValueContactPoint(valueContactPoint);
                return this;
            }

            @Override
            public Input setValueCount(Count valueCount) {
                super.setValueCount(valueCount);
                return this;
            }

            @Override
            public Input setValueDistance(Distance valueDistance) {
                super.setValueDistance(valueDistance);
                return this;
            }

            @Override
            public Input setValueDuration(Duration valueDuration) {
                super.setValueDuration(valueDuration);
                return this;
            }

            @Override
            public Input setValueHumanName(HumanName valueHumanName) {
                super.setValueHumanName(valueHumanName);
                return this;
            }

            @Override
            public Input setValueIdentifier(Identifier valueIdentifier) {
                super.setValueIdentifier(valueIdentifier);
                return this;
            }

            @Override
            public Input setValueMoney(Money valueMoney) {
                super.setValueMoney(valueMoney);
                return this;
            }

            @Override
            public Input setValuePeriod(Period valuePeriod) {
                super.setValuePeriod(valuePeriod);
                return this;
            }

            @Override
            public Input setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Input setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Input setValueRatio(Ratio valueRatio) {
                super.setValueRatio(valueRatio);
                return this;
            }

            @Override
            public Input setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public Input setValueSignature(Signature valueSignature) {
                super.setValueSignature(valueSignature);
                return this;
            }

            @Override
            public Input setValueTiming(Timing valueTiming) {
                super.setValueTiming(valueTiming);
                return this;
            }

            @Override
            public Input setValueContactDetail(ContactDetail valueContactDetail) {
                super.setValueContactDetail(valueContactDetail);
                return this;
            }

            @Override
            public Input setValueDataRequirement(DataRequirement valueDataRequirement) {
                super.setValueDataRequirement(valueDataRequirement);
                return this;
            }

            @Override
            public Input setValueExpression(Expression valueExpression) {
                super.setValueExpression(valueExpression);
                return this;
            }

            @Override
            public Input setValueParameterDefinition(ParameterDefinition valueParameterDefinition) {
                super.setValueParameterDefinition(valueParameterDefinition);
                return this;
            }

            @Override
            public Input setValueTriggerDefinition(TriggerDefinition valueTriggerDefinition) {
                super.setValueTriggerDefinition(valueTriggerDefinition);
                return this;
            }

            @Override
            public Input setValueUsageContext(UsageContext valueUsageContext) {
                super.setValueUsageContext(valueUsageContext);
                return this;
            }

            @Override
            public Input setValueMeta(Meta valueMeta) {
                super.setValueMeta(valueMeta);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueBase64Binary",
            "valueBoolean",
            "valueCanonical",
            "valueCode",
            "valueDate",
            "valueDateTime",
            "valueDecimal",
            "valueId",
            "valueInstant",
            "valueInteger",
            "valueMarkdown",
            "valueOid",
            "valuePositiveInt",
            "valueString",
            "valueTime",
            "valueUnsignedInt",
            "valueUri",
            "valueUrl",
            "valueUuid",
            "valueAddress",
            "valueAge",
            "valueAnnotation",
            "valueAttachment",
            "valueCodeableConcept",
            "valueCoding",
            "valueContactPoint",
            "valueCount",
            "valueDistance",
            "valueDuration",
            "valueHumanName",
            "valueIdentifier",
            "valueMoney",
            "valuePeriod",
            "valueQuantity",
            "valueRange",
            "valueRatio",
            "valueReference",
            "valueSampledData",
            "valueSignature",
            "valueTiming",
            "valueContactDetail",
            "valueContributor",
            "valueDataRequirement",
            "valueExpression",
            "valueParameterDefinition",
            "valueRelatedArtifact",
            "valueTriggerDefinition",
            "valueUsageContext",
            "valueDosage",
            "valueMeta"
        })
        public static class Output extends Task.Output {
            private SampledData.R4 valueSampledData;

            private Contributor valueContributor;

            private RelatedArtifact.R4 valueRelatedArtifact;

            private Dosage.R4 valueDosage;

            @Override
            public Output setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Output setValueBase64Binary(String valueBase64Binary) {
                super.setValueBase64Binary(valueBase64Binary);
                return this;
            }

            @Override
            public Output setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Output setValueCanonical(String valueCanonical) {
                super.setValueCanonical(valueCanonical);
                return this;
            }

            @Override
            public Output setValueCode(String valueCode) {
                super.setValueCode(valueCode);
                return this;
            }

            @Override
            public Output setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Output setValueDateTime(OffsetDateTime valueDateTime) {
                super.setValueDateTime(valueDateTime);
                return this;
            }

            @Override
            public Output setValueDecimal(BigDecimal valueDecimal) {
                super.setValueDecimal(valueDecimal);
                return this;
            }

            @Override
            public Output setValueId(String valueId) {
                super.setValueId(valueId);
                return this;
            }

            @Override
            public Output setValueInstant(OffsetDateTime valueInstant) {
                super.setValueInstant(valueInstant);
                return this;
            }

            @Override
            public Output setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Output setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Output setValueOid(String valueOid) {
                super.setValueOid(valueOid);
                return this;
            }

            @Override
            public Output setValuePositiveInt(Integer valuePositiveInt) {
                super.setValuePositiveInt(valuePositiveInt);
                return this;
            }

            @Override
            public Output setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public Output setValueTime(LocalTime valueTime) {
                super.setValueTime(valueTime);
                return this;
            }

            @Override
            public Output setValueUnsignedInt(Integer valueUnsignedInt) {
                super.setValueUnsignedInt(valueUnsignedInt);
                return this;
            }

            @Override
            public Output setValueUri(String valueUri) {
                super.setValueUri(valueUri);
                return this;
            }

            @Override
            public Output setValueUrl(String valueUrl) {
                super.setValueUrl(valueUrl);
                return this;
            }

            @Override
            public Output setValueUuid(String valueUuid) {
                super.setValueUuid(valueUuid);
                return this;
            }

            @Override
            public Output setValueAddress(Address valueAddress) {
                super.setValueAddress(valueAddress);
                return this;
            }

            @Override
            public Output setValueAge(Age valueAge) {
                super.setValueAge(valueAge);
                return this;
            }

            @Override
            public Output setValueAnnotation(Annotation valueAnnotation) {
                super.setValueAnnotation(valueAnnotation);
                return this;
            }

            @Override
            public Output setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public Output setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Output setValueCoding(Coding valueCoding) {
                super.setValueCoding(valueCoding);
                return this;
            }

            @Override
            public Output setValueContactPoint(ContactPoint valueContactPoint) {
                super.setValueContactPoint(valueContactPoint);
                return this;
            }

            @Override
            public Output setValueCount(Count valueCount) {
                super.setValueCount(valueCount);
                return this;
            }

            @Override
            public Output setValueDistance(Distance valueDistance) {
                super.setValueDistance(valueDistance);
                return this;
            }

            @Override
            public Output setValueDuration(Duration valueDuration) {
                super.setValueDuration(valueDuration);
                return this;
            }

            @Override
            public Output setValueHumanName(HumanName valueHumanName) {
                super.setValueHumanName(valueHumanName);
                return this;
            }

            @Override
            public Output setValueIdentifier(Identifier valueIdentifier) {
                super.setValueIdentifier(valueIdentifier);
                return this;
            }

            @Override
            public Output setValueMoney(Money valueMoney) {
                super.setValueMoney(valueMoney);
                return this;
            }

            @Override
            public Output setValuePeriod(Period valuePeriod) {
                super.setValuePeriod(valuePeriod);
                return this;
            }

            @Override
            public Output setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Output setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Output setValueRatio(Ratio valueRatio) {
                super.setValueRatio(valueRatio);
                return this;
            }

            @Override
            public Output setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public Output setValueSignature(Signature valueSignature) {
                super.setValueSignature(valueSignature);
                return this;
            }

            @Override
            public Output setValueTiming(Timing valueTiming) {
                super.setValueTiming(valueTiming);
                return this;
            }

            @Override
            public Output setValueContactDetail(ContactDetail valueContactDetail) {
                super.setValueContactDetail(valueContactDetail);
                return this;
            }

            @Override
            public Output setValueDataRequirement(DataRequirement valueDataRequirement) {
                super.setValueDataRequirement(valueDataRequirement);
                return this;
            }

            @Override
            public Output setValueExpression(Expression valueExpression) {
                super.setValueExpression(valueExpression);
                return this;
            }

            @Override
            public Output setValueParameterDefinition(ParameterDefinition valueParameterDefinition) {
                super.setValueParameterDefinition(valueParameterDefinition);
                return this;
            }

            @Override
            public Output setValueTriggerDefinition(TriggerDefinition valueTriggerDefinition) {
                super.setValueTriggerDefinition(valueTriggerDefinition);
                return this;
            }

            @Override
            public Output setValueUsageContext(UsageContext valueUsageContext) {
                super.setValueUsageContext(valueUsageContext);
                return this;
            }

            @Override
            public Output setValueMeta(Meta valueMeta) {
                super.setValueMeta(valueMeta);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Task", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "groupIdentifier",
        "partOf",
        "status",
        "statusReason",
        "businessStatus",
        "intent",
        "priority",
        "doNotPerform",
        "code",
        "description",
        "focus",
        "for",
        "encounter",
        "requestedPeriod",
        "executionPeriod",
        "authoredOn",
        "lastModified",
        "requester",
        "requestedPerformer",
        "owner",
        "performer",
        "location",
        "reason",
        "insurance",
        "note",
        "relevantHistory",
        "restriction",
        "input",
        "output"
    })
    public static class R5 extends Task {
        private String instantiatesCanonical;

        private String instantiatesUri;

        private CodeableReference statusReason;

        private Boolean doNotPerform;

        private Reference focus;

        private Period requestedPeriod;

        private List<CodeableReference> requestedPerformer;

        private List<Performer> performer;

        private List<CodeableReference> reason;

        private List<Input> input;

        private List<Output> output;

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
        public R5 setBusinessStatus(CodeableConcept businessStatus) {
            super.setBusinessStatus(businessStatus);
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
        public R5 setExecutionPeriod(Period executionPeriod) {
            super.setExecutionPeriod(executionPeriod);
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

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Performer extends BackboneElement {
            private CodeableConcept function;

            private Reference actor;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueBase64Binary",
            "valueBoolean",
            "valueCanonical",
            "valueCode",
            "valueDate",
            "valueDateTime",
            "valueDecimal",
            "valueId",
            "valueInstant",
            "valueInteger",
            "valueInteger64",
            "valueMarkdown",
            "valueOid",
            "valuePositiveInt",
            "valueString",
            "valueTime",
            "valueUnsignedInt",
            "valueUri",
            "valueUrl",
            "valueUuid",
            "valueAddress",
            "valueAge",
            "valueAnnotation",
            "valueAttachment",
            "valueCodeableConcept",
            "valueCodeableReference",
            "valueCoding",
            "valueContactPoint",
            "valueCount",
            "valueDistance",
            "valueDuration",
            "valueHumanName",
            "valueIdentifier",
            "valueMoney",
            "valuePeriod",
            "valueQuantity",
            "valueRange",
            "valueRatio",
            "valueRatioRange",
            "valueReference",
            "valueSampledData",
            "valueSignature",
            "valueTiming",
            "valueContactDetail",
            "valueDataRequirement",
            "valueExpression",
            "valueParameterDefinition",
            "valueRelatedArtifact",
            "valueTriggerDefinition",
            "valueUsageContext",
            "valueAvailability",
            "valueExtendedContactDetail",
            "valueDosage",
            "valueMeta"
        })
        public static class Input extends Task.Input {
            private Long valueInteger64;

            private CodeableReference valueCodeableReference;

            private RatioRange valueRatioRange;

            private SampledData valueSampledData;

            private RelatedArtifact valueRelatedArtifact;

            private Availability valueAvailability;

            private ExtendedContactDetail valueExtendedContactDetail;

            private Dosage valueDosage;

            @Override
            public Input setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Input setValueBase64Binary(String valueBase64Binary) {
                super.setValueBase64Binary(valueBase64Binary);
                return this;
            }

            @Override
            public Input setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Input setValueCanonical(String valueCanonical) {
                super.setValueCanonical(valueCanonical);
                return this;
            }

            @Override
            public Input setValueCode(String valueCode) {
                super.setValueCode(valueCode);
                return this;
            }

            @Override
            public Input setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Input setValueDateTime(OffsetDateTime valueDateTime) {
                super.setValueDateTime(valueDateTime);
                return this;
            }

            @Override
            public Input setValueDecimal(BigDecimal valueDecimal) {
                super.setValueDecimal(valueDecimal);
                return this;
            }

            @Override
            public Input setValueId(String valueId) {
                super.setValueId(valueId);
                return this;
            }

            @Override
            public Input setValueInstant(OffsetDateTime valueInstant) {
                super.setValueInstant(valueInstant);
                return this;
            }

            @Override
            public Input setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Input setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Input setValueOid(String valueOid) {
                super.setValueOid(valueOid);
                return this;
            }

            @Override
            public Input setValuePositiveInt(Integer valuePositiveInt) {
                super.setValuePositiveInt(valuePositiveInt);
                return this;
            }

            @Override
            public Input setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public Input setValueTime(LocalTime valueTime) {
                super.setValueTime(valueTime);
                return this;
            }

            @Override
            public Input setValueUnsignedInt(Integer valueUnsignedInt) {
                super.setValueUnsignedInt(valueUnsignedInt);
                return this;
            }

            @Override
            public Input setValueUri(String valueUri) {
                super.setValueUri(valueUri);
                return this;
            }

            @Override
            public Input setValueUrl(String valueUrl) {
                super.setValueUrl(valueUrl);
                return this;
            }

            @Override
            public Input setValueUuid(String valueUuid) {
                super.setValueUuid(valueUuid);
                return this;
            }

            @Override
            public Input setValueAddress(Address valueAddress) {
                super.setValueAddress(valueAddress);
                return this;
            }

            @Override
            public Input setValueAge(Age valueAge) {
                super.setValueAge(valueAge);
                return this;
            }

            @Override
            public Input setValueAnnotation(Annotation valueAnnotation) {
                super.setValueAnnotation(valueAnnotation);
                return this;
            }

            @Override
            public Input setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public Input setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Input setValueCoding(Coding valueCoding) {
                super.setValueCoding(valueCoding);
                return this;
            }

            @Override
            public Input setValueContactPoint(ContactPoint valueContactPoint) {
                super.setValueContactPoint(valueContactPoint);
                return this;
            }

            @Override
            public Input setValueCount(Count valueCount) {
                super.setValueCount(valueCount);
                return this;
            }

            @Override
            public Input setValueDistance(Distance valueDistance) {
                super.setValueDistance(valueDistance);
                return this;
            }

            @Override
            public Input setValueDuration(Duration valueDuration) {
                super.setValueDuration(valueDuration);
                return this;
            }

            @Override
            public Input setValueHumanName(HumanName valueHumanName) {
                super.setValueHumanName(valueHumanName);
                return this;
            }

            @Override
            public Input setValueIdentifier(Identifier valueIdentifier) {
                super.setValueIdentifier(valueIdentifier);
                return this;
            }

            @Override
            public Input setValueMoney(Money valueMoney) {
                super.setValueMoney(valueMoney);
                return this;
            }

            @Override
            public Input setValuePeriod(Period valuePeriod) {
                super.setValuePeriod(valuePeriod);
                return this;
            }

            @Override
            public Input setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Input setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Input setValueRatio(Ratio valueRatio) {
                super.setValueRatio(valueRatio);
                return this;
            }

            @Override
            public Input setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public Input setValueSignature(Signature valueSignature) {
                super.setValueSignature(valueSignature);
                return this;
            }

            @Override
            public Input setValueTiming(Timing valueTiming) {
                super.setValueTiming(valueTiming);
                return this;
            }

            @Override
            public Input setValueContactDetail(ContactDetail valueContactDetail) {
                super.setValueContactDetail(valueContactDetail);
                return this;
            }

            @Override
            public Input setValueDataRequirement(DataRequirement valueDataRequirement) {
                super.setValueDataRequirement(valueDataRequirement);
                return this;
            }

            @Override
            public Input setValueExpression(Expression valueExpression) {
                super.setValueExpression(valueExpression);
                return this;
            }

            @Override
            public Input setValueParameterDefinition(ParameterDefinition valueParameterDefinition) {
                super.setValueParameterDefinition(valueParameterDefinition);
                return this;
            }

            @Override
            public Input setValueTriggerDefinition(TriggerDefinition valueTriggerDefinition) {
                super.setValueTriggerDefinition(valueTriggerDefinition);
                return this;
            }

            @Override
            public Input setValueUsageContext(UsageContext valueUsageContext) {
                super.setValueUsageContext(valueUsageContext);
                return this;
            }

            @Override
            public Input setValueMeta(Meta valueMeta) {
                super.setValueMeta(valueMeta);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueBase64Binary",
            "valueBoolean",
            "valueCanonical",
            "valueCode",
            "valueDate",
            "valueDateTime",
            "valueDecimal",
            "valueId",
            "valueInstant",
            "valueInteger",
            "valueInteger64",
            "valueMarkdown",
            "valueOid",
            "valuePositiveInt",
            "valueString",
            "valueTime",
            "valueUnsignedInt",
            "valueUri",
            "valueUrl",
            "valueUuid",
            "valueAddress",
            "valueAge",
            "valueAnnotation",
            "valueAttachment",
            "valueCodeableConcept",
            "valueCodeableReference",
            "valueCoding",
            "valueContactPoint",
            "valueCount",
            "valueDistance",
            "valueDuration",
            "valueHumanName",
            "valueIdentifier",
            "valueMoney",
            "valuePeriod",
            "valueQuantity",
            "valueRange",
            "valueRatio",
            "valueRatioRange",
            "valueReference",
            "valueSampledData",
            "valueSignature",
            "valueTiming",
            "valueContactDetail",
            "valueDataRequirement",
            "valueExpression",
            "valueParameterDefinition",
            "valueRelatedArtifact",
            "valueTriggerDefinition",
            "valueUsageContext",
            "valueAvailability",
            "valueExtendedContactDetail",
            "valueDosage",
            "valueMeta"
        })
        public static class Output extends Task.Output {
            private Long valueInteger64;

            private CodeableReference valueCodeableReference;

            private RatioRange valueRatioRange;

            private SampledData valueSampledData;

            private RelatedArtifact valueRelatedArtifact;

            private Availability valueAvailability;

            private ExtendedContactDetail valueExtendedContactDetail;

            private Dosage valueDosage;

            @Override
            public Output setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Output setValueBase64Binary(String valueBase64Binary) {
                super.setValueBase64Binary(valueBase64Binary);
                return this;
            }

            @Override
            public Output setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Output setValueCanonical(String valueCanonical) {
                super.setValueCanonical(valueCanonical);
                return this;
            }

            @Override
            public Output setValueCode(String valueCode) {
                super.setValueCode(valueCode);
                return this;
            }

            @Override
            public Output setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Output setValueDateTime(OffsetDateTime valueDateTime) {
                super.setValueDateTime(valueDateTime);
                return this;
            }

            @Override
            public Output setValueDecimal(BigDecimal valueDecimal) {
                super.setValueDecimal(valueDecimal);
                return this;
            }

            @Override
            public Output setValueId(String valueId) {
                super.setValueId(valueId);
                return this;
            }

            @Override
            public Output setValueInstant(OffsetDateTime valueInstant) {
                super.setValueInstant(valueInstant);
                return this;
            }

            @Override
            public Output setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Output setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Output setValueOid(String valueOid) {
                super.setValueOid(valueOid);
                return this;
            }

            @Override
            public Output setValuePositiveInt(Integer valuePositiveInt) {
                super.setValuePositiveInt(valuePositiveInt);
                return this;
            }

            @Override
            public Output setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public Output setValueTime(LocalTime valueTime) {
                super.setValueTime(valueTime);
                return this;
            }

            @Override
            public Output setValueUnsignedInt(Integer valueUnsignedInt) {
                super.setValueUnsignedInt(valueUnsignedInt);
                return this;
            }

            @Override
            public Output setValueUri(String valueUri) {
                super.setValueUri(valueUri);
                return this;
            }

            @Override
            public Output setValueUrl(String valueUrl) {
                super.setValueUrl(valueUrl);
                return this;
            }

            @Override
            public Output setValueUuid(String valueUuid) {
                super.setValueUuid(valueUuid);
                return this;
            }

            @Override
            public Output setValueAddress(Address valueAddress) {
                super.setValueAddress(valueAddress);
                return this;
            }

            @Override
            public Output setValueAge(Age valueAge) {
                super.setValueAge(valueAge);
                return this;
            }

            @Override
            public Output setValueAnnotation(Annotation valueAnnotation) {
                super.setValueAnnotation(valueAnnotation);
                return this;
            }

            @Override
            public Output setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public Output setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Output setValueCoding(Coding valueCoding) {
                super.setValueCoding(valueCoding);
                return this;
            }

            @Override
            public Output setValueContactPoint(ContactPoint valueContactPoint) {
                super.setValueContactPoint(valueContactPoint);
                return this;
            }

            @Override
            public Output setValueCount(Count valueCount) {
                super.setValueCount(valueCount);
                return this;
            }

            @Override
            public Output setValueDistance(Distance valueDistance) {
                super.setValueDistance(valueDistance);
                return this;
            }

            @Override
            public Output setValueDuration(Duration valueDuration) {
                super.setValueDuration(valueDuration);
                return this;
            }

            @Override
            public Output setValueHumanName(HumanName valueHumanName) {
                super.setValueHumanName(valueHumanName);
                return this;
            }

            @Override
            public Output setValueIdentifier(Identifier valueIdentifier) {
                super.setValueIdentifier(valueIdentifier);
                return this;
            }

            @Override
            public Output setValueMoney(Money valueMoney) {
                super.setValueMoney(valueMoney);
                return this;
            }

            @Override
            public Output setValuePeriod(Period valuePeriod) {
                super.setValuePeriod(valuePeriod);
                return this;
            }

            @Override
            public Output setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Output setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Output setValueRatio(Ratio valueRatio) {
                super.setValueRatio(valueRatio);
                return this;
            }

            @Override
            public Output setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public Output setValueSignature(Signature valueSignature) {
                super.setValueSignature(valueSignature);
                return this;
            }

            @Override
            public Output setValueTiming(Timing valueTiming) {
                super.setValueTiming(valueTiming);
                return this;
            }

            @Override
            public Output setValueContactDetail(ContactDetail valueContactDetail) {
                super.setValueContactDetail(valueContactDetail);
                return this;
            }

            @Override
            public Output setValueDataRequirement(DataRequirement valueDataRequirement) {
                super.setValueDataRequirement(valueDataRequirement);
                return this;
            }

            @Override
            public Output setValueExpression(Expression valueExpression) {
                super.setValueExpression(valueExpression);
                return this;
            }

            @Override
            public Output setValueParameterDefinition(ParameterDefinition valueParameterDefinition) {
                super.setValueParameterDefinition(valueParameterDefinition);
                return this;
            }

            @Override
            public Output setValueTriggerDefinition(TriggerDefinition valueTriggerDefinition) {
                super.setValueTriggerDefinition(valueTriggerDefinition);
                return this;
            }

            @Override
            public Output setValueUsageContext(UsageContext valueUsageContext) {
                super.setValueUsageContext(valueUsageContext);
                return this;
            }

            @Override
            public Output setValueMeta(Meta valueMeta) {
                super.setValueMeta(valueMeta);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Task", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "groupIdentifier",
        "partOf",
        "status",
        "statusReason",
        "businessStatus",
        "intent",
        "priority",
        "doNotPerform",
        "code",
        "description",
        "focus",
        "for",
        "encounter",
        "requestedPeriod",
        "executionPeriod",
        "authoredOn",
        "lastModified",
        "requester",
        "requestedPerformer",
        "owner",
        "performer",
        "location",
        "reason",
        "insurance",
        "note",
        "relevantHistory",
        "restriction",
        "input",
        "output"
    })
    public static class R6 extends Task {
        private List<CodeableReference> statusReason;

        private Boolean doNotPerform;

        private List<Focus> focus;

        private Period requestedPeriod;

        private List<CodeableReference> requestedPerformer;

        private List<Performer> performer;

        private List<CodeableReference> reason;

        private List<Input> input;

        private List<Output> output;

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
        public R6 setGroupIdentifier(Identifier groupIdentifier) {
            super.setGroupIdentifier(groupIdentifier);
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
        public R6 setBusinessStatus(CodeableConcept businessStatus) {
            super.setBusinessStatus(businessStatus);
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
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setFor_(Reference for_) {
            super.setFor_(for_);
            return this;
        }

        @Override
        public R6 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R6 setExecutionPeriod(Period executionPeriod) {
            super.setExecutionPeriod(executionPeriod);
            return this;
        }

        @Override
        public R6 setAuthoredOn(OffsetDateTime authoredOn) {
            super.setAuthoredOn(authoredOn);
            return this;
        }

        @Override
        public R6 setLastModified(OffsetDateTime lastModified) {
            super.setLastModified(lastModified);
            return this;
        }

        @Override
        public R6 setRequester(Reference requester) {
            super.setRequester(requester);
            return this;
        }

        @Override
        public R6 setOwner(Reference owner) {
            super.setOwner(owner);
            return this;
        }

        @Override
        public R6 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R6 setInsurance(List<Reference> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setRelevantHistory(List<Reference> relevantHistory) {
            super.setRelevantHistory(relevantHistory);
            return this;
        }

        @Override
        public R6 setRestriction(Restriction restriction) {
            super.setRestriction(restriction);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Focus extends BackboneElement {
            private Reference valueReference;

            private String valueCanonical;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Performer extends BackboneElement {
            private CodeableConcept function;

            private Reference actor;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueBase64Binary",
            "valueBoolean",
            "valueCanonical",
            "valueCode",
            "valueDate",
            "valueDateTime",
            "valueDecimal",
            "valueId",
            "valueInstant",
            "valueInteger",
            "valueInteger64",
            "valueMarkdown",
            "valueOid",
            "valuePositiveInt",
            "valueString",
            "valueTime",
            "valueUnsignedInt",
            "valueUri",
            "valueUrl",
            "valueUuid",
            "valueAddress",
            "valueAge",
            "valueAnnotation",
            "valueAttachment",
            "valueCodeableConcept",
            "valueCodeableReference",
            "valueCoding",
            "valueContactPoint",
            "valueCount",
            "valueDistance",
            "valueDuration",
            "valueHumanName",
            "valueIdentifier",
            "valueMoney",
            "valuePeriod",
            "valueQuantity",
            "valueRange",
            "valueRatio",
            "valueRatioRange",
            "valueReference",
            "valueSampledData",
            "valueSignature",
            "valueTiming",
            "valueContactDetail",
            "valueDataRequirement",
            "valueExpression",
            "valueParameterDefinition",
            "valueRelatedArtifact",
            "valueTriggerDefinition",
            "valueUsageContext",
            "valueAvailability",
            "valueExtendedContactDetail",
            "valueVirtualServiceDetail",
            "valueDosage",
            "valueMeta"
        })
        public static class Input extends Task.Input {
            private Long valueInteger64;

            private CodeableReference valueCodeableReference;

            private RatioRange valueRatioRange;

            private SampledData valueSampledData;

            private RelatedArtifact valueRelatedArtifact;

            private Availability valueAvailability;

            private ExtendedContactDetail valueExtendedContactDetail;

            private VirtualServiceDetail valueVirtualServiceDetail;

            private Dosage.R6 valueDosage;

            @Override
            public Input setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Input setValueBase64Binary(String valueBase64Binary) {
                super.setValueBase64Binary(valueBase64Binary);
                return this;
            }

            @Override
            public Input setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Input setValueCanonical(String valueCanonical) {
                super.setValueCanonical(valueCanonical);
                return this;
            }

            @Override
            public Input setValueCode(String valueCode) {
                super.setValueCode(valueCode);
                return this;
            }

            @Override
            public Input setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Input setValueDateTime(OffsetDateTime valueDateTime) {
                super.setValueDateTime(valueDateTime);
                return this;
            }

            @Override
            public Input setValueDecimal(BigDecimal valueDecimal) {
                super.setValueDecimal(valueDecimal);
                return this;
            }

            @Override
            public Input setValueId(String valueId) {
                super.setValueId(valueId);
                return this;
            }

            @Override
            public Input setValueInstant(OffsetDateTime valueInstant) {
                super.setValueInstant(valueInstant);
                return this;
            }

            @Override
            public Input setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Input setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Input setValueOid(String valueOid) {
                super.setValueOid(valueOid);
                return this;
            }

            @Override
            public Input setValuePositiveInt(Integer valuePositiveInt) {
                super.setValuePositiveInt(valuePositiveInt);
                return this;
            }

            @Override
            public Input setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public Input setValueTime(LocalTime valueTime) {
                super.setValueTime(valueTime);
                return this;
            }

            @Override
            public Input setValueUnsignedInt(Integer valueUnsignedInt) {
                super.setValueUnsignedInt(valueUnsignedInt);
                return this;
            }

            @Override
            public Input setValueUri(String valueUri) {
                super.setValueUri(valueUri);
                return this;
            }

            @Override
            public Input setValueUrl(String valueUrl) {
                super.setValueUrl(valueUrl);
                return this;
            }

            @Override
            public Input setValueUuid(String valueUuid) {
                super.setValueUuid(valueUuid);
                return this;
            }

            @Override
            public Input setValueAddress(Address valueAddress) {
                super.setValueAddress(valueAddress);
                return this;
            }

            @Override
            public Input setValueAge(Age valueAge) {
                super.setValueAge(valueAge);
                return this;
            }

            @Override
            public Input setValueAnnotation(Annotation valueAnnotation) {
                super.setValueAnnotation(valueAnnotation);
                return this;
            }

            @Override
            public Input setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public Input setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Input setValueCoding(Coding valueCoding) {
                super.setValueCoding(valueCoding);
                return this;
            }

            @Override
            public Input setValueContactPoint(ContactPoint valueContactPoint) {
                super.setValueContactPoint(valueContactPoint);
                return this;
            }

            @Override
            public Input setValueCount(Count valueCount) {
                super.setValueCount(valueCount);
                return this;
            }

            @Override
            public Input setValueDistance(Distance valueDistance) {
                super.setValueDistance(valueDistance);
                return this;
            }

            @Override
            public Input setValueDuration(Duration valueDuration) {
                super.setValueDuration(valueDuration);
                return this;
            }

            @Override
            public Input setValueHumanName(HumanName valueHumanName) {
                super.setValueHumanName(valueHumanName);
                return this;
            }

            @Override
            public Input setValueIdentifier(Identifier valueIdentifier) {
                super.setValueIdentifier(valueIdentifier);
                return this;
            }

            @Override
            public Input setValueMoney(Money valueMoney) {
                super.setValueMoney(valueMoney);
                return this;
            }

            @Override
            public Input setValuePeriod(Period valuePeriod) {
                super.setValuePeriod(valuePeriod);
                return this;
            }

            @Override
            public Input setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Input setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Input setValueRatio(Ratio valueRatio) {
                super.setValueRatio(valueRatio);
                return this;
            }

            @Override
            public Input setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public Input setValueSignature(Signature valueSignature) {
                super.setValueSignature(valueSignature);
                return this;
            }

            @Override
            public Input setValueTiming(Timing valueTiming) {
                super.setValueTiming(valueTiming);
                return this;
            }

            @Override
            public Input setValueContactDetail(ContactDetail valueContactDetail) {
                super.setValueContactDetail(valueContactDetail);
                return this;
            }

            @Override
            public Input setValueDataRequirement(DataRequirement valueDataRequirement) {
                super.setValueDataRequirement(valueDataRequirement);
                return this;
            }

            @Override
            public Input setValueExpression(Expression valueExpression) {
                super.setValueExpression(valueExpression);
                return this;
            }

            @Override
            public Input setValueParameterDefinition(ParameterDefinition valueParameterDefinition) {
                super.setValueParameterDefinition(valueParameterDefinition);
                return this;
            }

            @Override
            public Input setValueTriggerDefinition(TriggerDefinition valueTriggerDefinition) {
                super.setValueTriggerDefinition(valueTriggerDefinition);
                return this;
            }

            @Override
            public Input setValueUsageContext(UsageContext valueUsageContext) {
                super.setValueUsageContext(valueUsageContext);
                return this;
            }

            @Override
            public Input setValueMeta(Meta valueMeta) {
                super.setValueMeta(valueMeta);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueBase64Binary",
            "valueBoolean",
            "valueCanonical",
            "valueCode",
            "valueDate",
            "valueDateTime",
            "valueDecimal",
            "valueId",
            "valueInstant",
            "valueInteger",
            "valueInteger64",
            "valueMarkdown",
            "valueOid",
            "valuePositiveInt",
            "valueString",
            "valueTime",
            "valueUnsignedInt",
            "valueUri",
            "valueUrl",
            "valueUuid",
            "valueAddress",
            "valueAge",
            "valueAnnotation",
            "valueAttachment",
            "valueCodeableConcept",
            "valueCodeableReference",
            "valueCoding",
            "valueContactPoint",
            "valueCount",
            "valueDistance",
            "valueDuration",
            "valueHumanName",
            "valueIdentifier",
            "valueMoney",
            "valuePeriod",
            "valueQuantity",
            "valueRange",
            "valueRatio",
            "valueRatioRange",
            "valueReference",
            "valueSampledData",
            "valueSignature",
            "valueTiming",
            "valueContactDetail",
            "valueDataRequirement",
            "valueExpression",
            "valueParameterDefinition",
            "valueRelatedArtifact",
            "valueTriggerDefinition",
            "valueUsageContext",
            "valueAvailability",
            "valueExtendedContactDetail",
            "valueVirtualServiceDetail",
            "valueDosage",
            "valueMeta"
        })
        public static class Output extends Task.Output {
            private Long valueInteger64;

            private CodeableReference valueCodeableReference;

            private RatioRange valueRatioRange;

            private SampledData valueSampledData;

            private RelatedArtifact valueRelatedArtifact;

            private Availability valueAvailability;

            private ExtendedContactDetail valueExtendedContactDetail;

            private VirtualServiceDetail valueVirtualServiceDetail;

            private Dosage.R6 valueDosage;

            @Override
            public Output setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Output setValueBase64Binary(String valueBase64Binary) {
                super.setValueBase64Binary(valueBase64Binary);
                return this;
            }

            @Override
            public Output setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Output setValueCanonical(String valueCanonical) {
                super.setValueCanonical(valueCanonical);
                return this;
            }

            @Override
            public Output setValueCode(String valueCode) {
                super.setValueCode(valueCode);
                return this;
            }

            @Override
            public Output setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Output setValueDateTime(OffsetDateTime valueDateTime) {
                super.setValueDateTime(valueDateTime);
                return this;
            }

            @Override
            public Output setValueDecimal(BigDecimal valueDecimal) {
                super.setValueDecimal(valueDecimal);
                return this;
            }

            @Override
            public Output setValueId(String valueId) {
                super.setValueId(valueId);
                return this;
            }

            @Override
            public Output setValueInstant(OffsetDateTime valueInstant) {
                super.setValueInstant(valueInstant);
                return this;
            }

            @Override
            public Output setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Output setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Output setValueOid(String valueOid) {
                super.setValueOid(valueOid);
                return this;
            }

            @Override
            public Output setValuePositiveInt(Integer valuePositiveInt) {
                super.setValuePositiveInt(valuePositiveInt);
                return this;
            }

            @Override
            public Output setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public Output setValueTime(LocalTime valueTime) {
                super.setValueTime(valueTime);
                return this;
            }

            @Override
            public Output setValueUnsignedInt(Integer valueUnsignedInt) {
                super.setValueUnsignedInt(valueUnsignedInt);
                return this;
            }

            @Override
            public Output setValueUri(String valueUri) {
                super.setValueUri(valueUri);
                return this;
            }

            @Override
            public Output setValueUrl(String valueUrl) {
                super.setValueUrl(valueUrl);
                return this;
            }

            @Override
            public Output setValueUuid(String valueUuid) {
                super.setValueUuid(valueUuid);
                return this;
            }

            @Override
            public Output setValueAddress(Address valueAddress) {
                super.setValueAddress(valueAddress);
                return this;
            }

            @Override
            public Output setValueAge(Age valueAge) {
                super.setValueAge(valueAge);
                return this;
            }

            @Override
            public Output setValueAnnotation(Annotation valueAnnotation) {
                super.setValueAnnotation(valueAnnotation);
                return this;
            }

            @Override
            public Output setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public Output setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Output setValueCoding(Coding valueCoding) {
                super.setValueCoding(valueCoding);
                return this;
            }

            @Override
            public Output setValueContactPoint(ContactPoint valueContactPoint) {
                super.setValueContactPoint(valueContactPoint);
                return this;
            }

            @Override
            public Output setValueCount(Count valueCount) {
                super.setValueCount(valueCount);
                return this;
            }

            @Override
            public Output setValueDistance(Distance valueDistance) {
                super.setValueDistance(valueDistance);
                return this;
            }

            @Override
            public Output setValueDuration(Duration valueDuration) {
                super.setValueDuration(valueDuration);
                return this;
            }

            @Override
            public Output setValueHumanName(HumanName valueHumanName) {
                super.setValueHumanName(valueHumanName);
                return this;
            }

            @Override
            public Output setValueIdentifier(Identifier valueIdentifier) {
                super.setValueIdentifier(valueIdentifier);
                return this;
            }

            @Override
            public Output setValueMoney(Money valueMoney) {
                super.setValueMoney(valueMoney);
                return this;
            }

            @Override
            public Output setValuePeriod(Period valuePeriod) {
                super.setValuePeriod(valuePeriod);
                return this;
            }

            @Override
            public Output setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Output setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Output setValueRatio(Ratio valueRatio) {
                super.setValueRatio(valueRatio);
                return this;
            }

            @Override
            public Output setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public Output setValueSignature(Signature valueSignature) {
                super.setValueSignature(valueSignature);
                return this;
            }

            @Override
            public Output setValueTiming(Timing valueTiming) {
                super.setValueTiming(valueTiming);
                return this;
            }

            @Override
            public Output setValueContactDetail(ContactDetail valueContactDetail) {
                super.setValueContactDetail(valueContactDetail);
                return this;
            }

            @Override
            public Output setValueDataRequirement(DataRequirement valueDataRequirement) {
                super.setValueDataRequirement(valueDataRequirement);
                return this;
            }

            @Override
            public Output setValueExpression(Expression valueExpression) {
                super.setValueExpression(valueExpression);
                return this;
            }

            @Override
            public Output setValueParameterDefinition(ParameterDefinition valueParameterDefinition) {
                super.setValueParameterDefinition(valueParameterDefinition);
                return this;
            }

            @Override
            public Output setValueTriggerDefinition(TriggerDefinition valueTriggerDefinition) {
                super.setValueTriggerDefinition(valueTriggerDefinition);
                return this;
            }

            @Override
            public Output setValueUsageContext(UsageContext valueUsageContext) {
                super.setValueUsageContext(valueUsageContext);
                return this;
            }

            @Override
            public Output setValueMeta(Meta valueMeta) {
                super.setValueMeta(valueMeta);
                return this;
            }
        }
    }
}
