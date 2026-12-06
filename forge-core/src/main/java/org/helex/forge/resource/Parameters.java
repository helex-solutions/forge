package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;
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
import org.helex.forge.util.Lists;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Parameters — the input or the output of an operation: a list of named parameters, each a
 * value, a whole resource, or a group of parts.
 *
 * <p>Hand-written in FHIR <b>R5</b> shape. Parameters is a {@link Resource}, not a {@link
 * DomainResource}.
 *
 * <p>{@code parameter.resource} is typed as the abstract {@link Resource}.
 * Read and written through {@code ForgeMapper} (which registers {@code ForgeModule}) it is resolved
 * to its Forge class by its {@code resourceType} and written with {@code resourceType} first.
 *
 * <p>See https://hl7.org/fhir/R5/parameters.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Parameters")
public abstract class Parameters extends Resource {
    public abstract List<? extends Parameter> getParameter();

    /**
     * {@code Parameters.parameter} — and, recursively, {@code parameter.part}.
     *
     * <p>{@code value[x]} carries the same slots as {@link org.helex.forge.datatype.Extension},
     * one field per slot, with the same Java types: every type R5 allows, and R4's {@code
     * Contributor}.
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Parameter extends BackboneElement {

        /** Name from the operation definition (1..1). */
        private String name;

        private String valueBase64Binary;
        private Boolean valueBoolean;
        private String valueCanonical;
        private String valueCode;

        private LocalDate valueDate;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime valueDateTime;

        private BigDecimal valueDecimal;
        private String valueId;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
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

        /** A whole resource as the parameter, resolved by its {@code resourceType}. */
        private Resource resource;

        /** Named parts of a multi-part parameter. */
        public abstract List<? extends Parameter> getPart();

        public Parameter() {}

        public Parameter(String name) {
            this.name = name;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Parameters", fhirVersion = "4.0.1")
    @ElementOrder({"parameter"})
    public static class R4 extends Parameters {
        private List<Parameter> parameter;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "name",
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
            "valueMeta",
            "resource",
            "part"
        })
        public static class Parameter extends Parameters.Parameter {

            public Parameter() {}

            public Parameter(String name) {
                super(name);
            }

            private SampledData.R4 valueSampledData;

            private Contributor valueContributor;

            private RelatedArtifact.R4 valueRelatedArtifact;

            private Dosage.R4 valueDosage;

            private List<Parameter> part;

            @Override
            public Parameter setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Parameter setValueBase64Binary(String valueBase64Binary) {
                super.setValueBase64Binary(valueBase64Binary);
                return this;
            }

            @Override
            public Parameter setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Parameter setValueCanonical(String valueCanonical) {
                super.setValueCanonical(valueCanonical);
                return this;
            }

            @Override
            public Parameter setValueCode(String valueCode) {
                super.setValueCode(valueCode);
                return this;
            }

            @Override
            public Parameter setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Parameter setValueDateTime(OffsetDateTime valueDateTime) {
                super.setValueDateTime(valueDateTime);
                return this;
            }

            @Override
            public Parameter setValueDecimal(BigDecimal valueDecimal) {
                super.setValueDecimal(valueDecimal);
                return this;
            }

            @Override
            public Parameter setValueId(String valueId) {
                super.setValueId(valueId);
                return this;
            }

            @Override
            public Parameter setValueInstant(OffsetDateTime valueInstant) {
                super.setValueInstant(valueInstant);
                return this;
            }

            @Override
            public Parameter setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Parameter setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Parameter setValueOid(String valueOid) {
                super.setValueOid(valueOid);
                return this;
            }

            @Override
            public Parameter setValuePositiveInt(Integer valuePositiveInt) {
                super.setValuePositiveInt(valuePositiveInt);
                return this;
            }

            @Override
            public Parameter setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public Parameter setValueTime(LocalTime valueTime) {
                super.setValueTime(valueTime);
                return this;
            }

            @Override
            public Parameter setValueUnsignedInt(Integer valueUnsignedInt) {
                super.setValueUnsignedInt(valueUnsignedInt);
                return this;
            }

            @Override
            public Parameter setValueUri(String valueUri) {
                super.setValueUri(valueUri);
                return this;
            }

            @Override
            public Parameter setValueUrl(String valueUrl) {
                super.setValueUrl(valueUrl);
                return this;
            }

            @Override
            public Parameter setValueUuid(String valueUuid) {
                super.setValueUuid(valueUuid);
                return this;
            }

            @Override
            public Parameter setValueAddress(Address valueAddress) {
                super.setValueAddress(valueAddress);
                return this;
            }

            @Override
            public Parameter setValueAge(Age valueAge) {
                super.setValueAge(valueAge);
                return this;
            }

            @Override
            public Parameter setValueAnnotation(Annotation valueAnnotation) {
                super.setValueAnnotation(valueAnnotation);
                return this;
            }

            @Override
            public Parameter setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public Parameter setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Parameter setValueCoding(Coding valueCoding) {
                super.setValueCoding(valueCoding);
                return this;
            }

            @Override
            public Parameter setValueContactPoint(ContactPoint valueContactPoint) {
                super.setValueContactPoint(valueContactPoint);
                return this;
            }

            @Override
            public Parameter setValueCount(Count valueCount) {
                super.setValueCount(valueCount);
                return this;
            }

            @Override
            public Parameter setValueDistance(Distance valueDistance) {
                super.setValueDistance(valueDistance);
                return this;
            }

            @Override
            public Parameter setValueDuration(Duration valueDuration) {
                super.setValueDuration(valueDuration);
                return this;
            }

            @Override
            public Parameter setValueHumanName(HumanName valueHumanName) {
                super.setValueHumanName(valueHumanName);
                return this;
            }

            @Override
            public Parameter setValueIdentifier(Identifier valueIdentifier) {
                super.setValueIdentifier(valueIdentifier);
                return this;
            }

            @Override
            public Parameter setValueMoney(Money valueMoney) {
                super.setValueMoney(valueMoney);
                return this;
            }

            @Override
            public Parameter setValuePeriod(Period valuePeriod) {
                super.setValuePeriod(valuePeriod);
                return this;
            }

            @Override
            public Parameter setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Parameter setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Parameter setValueRatio(Ratio valueRatio) {
                super.setValueRatio(valueRatio);
                return this;
            }

            @Override
            public Parameter setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public Parameter setValueSignature(Signature valueSignature) {
                super.setValueSignature(valueSignature);
                return this;
            }

            @Override
            public Parameter setValueTiming(Timing valueTiming) {
                super.setValueTiming(valueTiming);
                return this;
            }

            @Override
            public Parameter setValueContactDetail(ContactDetail valueContactDetail) {
                super.setValueContactDetail(valueContactDetail);
                return this;
            }

            @Override
            public Parameter setValueDataRequirement(DataRequirement valueDataRequirement) {
                super.setValueDataRequirement(valueDataRequirement);
                return this;
            }

            @Override
            public Parameter setValueExpression(Expression valueExpression) {
                super.setValueExpression(valueExpression);
                return this;
            }

            @Override
            public Parameter setValueParameterDefinition(ParameterDefinition valueParameterDefinition) {
                super.setValueParameterDefinition(valueParameterDefinition);
                return this;
            }

            @Override
            public Parameter setValueTriggerDefinition(TriggerDefinition valueTriggerDefinition) {
                super.setValueTriggerDefinition(valueTriggerDefinition);
                return this;
            }

            @Override
            public Parameter setValueUsageContext(UsageContext valueUsageContext) {
                super.setValueUsageContext(valueUsageContext);
                return this;
            }

            @Override
            public Parameter setValueMeta(Meta valueMeta) {
                super.setValueMeta(valueMeta);
                return this;
            }

            @Override
            public Parameter setResource(Resource resource) {
                super.setResource(resource);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Parameters", fhirVersion = "5.0.0")
    @ElementOrder({"parameter"})
    public static class R5 extends Parameters {

        private List<Parameter> parameter;

        /**
         * {@code Parameters.parameter} — and, recursively, {@code parameter.part}.
         *
         * <p>{@code value[x]} carries the same slots as {@link org.helex.forge.datatype.Extension},
         * one field per slot, with the same Java types: every type R5 allows, and R4's {@code
         * Contributor}.
         */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "name",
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
            "valueMeta",
            "resource",
            "part"
        })
        public static class Parameter extends Parameters.Parameter {

            public Parameter() {}

            public Parameter(String name) {
                super(name);
            }

            /** Written as a JSON number, where R5 writes an {@code integer64} as text; both are read. */
            private Long valueInteger64;
            /** R5 and later; R4 has no such type. */
            private CodeableReference valueCodeableReference;

            private RatioRange valueRatioRange;
            private SampledData valueSampledData;
            private RelatedArtifact valueRelatedArtifact;
            private Availability valueAvailability;
            private ExtendedContactDetail valueExtendedContactDetail;
            private Dosage valueDosage;

            /** Named parts of a multi-part parameter. */
            private List<Parameter> part;

            @Override
            public Parameter setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Parameter setValueBase64Binary(String valueBase64Binary) {
                super.setValueBase64Binary(valueBase64Binary);
                return this;
            }

            @Override
            public Parameter setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Parameter setValueCanonical(String valueCanonical) {
                super.setValueCanonical(valueCanonical);
                return this;
            }

            @Override
            public Parameter setValueCode(String valueCode) {
                super.setValueCode(valueCode);
                return this;
            }

            @Override
            public Parameter setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Parameter setValueDateTime(OffsetDateTime valueDateTime) {
                super.setValueDateTime(valueDateTime);
                return this;
            }

            @Override
            public Parameter setValueDecimal(BigDecimal valueDecimal) {
                super.setValueDecimal(valueDecimal);
                return this;
            }

            @Override
            public Parameter setValueId(String valueId) {
                super.setValueId(valueId);
                return this;
            }

            @Override
            public Parameter setValueInstant(OffsetDateTime valueInstant) {
                super.setValueInstant(valueInstant);
                return this;
            }

            @Override
            public Parameter setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Parameter setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Parameter setValueOid(String valueOid) {
                super.setValueOid(valueOid);
                return this;
            }

            @Override
            public Parameter setValuePositiveInt(Integer valuePositiveInt) {
                super.setValuePositiveInt(valuePositiveInt);
                return this;
            }

            @Override
            public Parameter setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public Parameter setValueTime(LocalTime valueTime) {
                super.setValueTime(valueTime);
                return this;
            }

            @Override
            public Parameter setValueUnsignedInt(Integer valueUnsignedInt) {
                super.setValueUnsignedInt(valueUnsignedInt);
                return this;
            }

            @Override
            public Parameter setValueUri(String valueUri) {
                super.setValueUri(valueUri);
                return this;
            }

            @Override
            public Parameter setValueUrl(String valueUrl) {
                super.setValueUrl(valueUrl);
                return this;
            }

            @Override
            public Parameter setValueUuid(String valueUuid) {
                super.setValueUuid(valueUuid);
                return this;
            }

            @Override
            public Parameter setValueAddress(Address valueAddress) {
                super.setValueAddress(valueAddress);
                return this;
            }

            @Override
            public Parameter setValueAge(Age valueAge) {
                super.setValueAge(valueAge);
                return this;
            }

            @Override
            public Parameter setValueAnnotation(Annotation valueAnnotation) {
                super.setValueAnnotation(valueAnnotation);
                return this;
            }

            @Override
            public Parameter setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public Parameter setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Parameter setValueCoding(Coding valueCoding) {
                super.setValueCoding(valueCoding);
                return this;
            }

            @Override
            public Parameter setValueContactPoint(ContactPoint valueContactPoint) {
                super.setValueContactPoint(valueContactPoint);
                return this;
            }

            @Override
            public Parameter setValueCount(Count valueCount) {
                super.setValueCount(valueCount);
                return this;
            }

            @Override
            public Parameter setValueDistance(Distance valueDistance) {
                super.setValueDistance(valueDistance);
                return this;
            }

            @Override
            public Parameter setValueDuration(Duration valueDuration) {
                super.setValueDuration(valueDuration);
                return this;
            }

            @Override
            public Parameter setValueHumanName(HumanName valueHumanName) {
                super.setValueHumanName(valueHumanName);
                return this;
            }

            @Override
            public Parameter setValueIdentifier(Identifier valueIdentifier) {
                super.setValueIdentifier(valueIdentifier);
                return this;
            }

            @Override
            public Parameter setValueMoney(Money valueMoney) {
                super.setValueMoney(valueMoney);
                return this;
            }

            @Override
            public Parameter setValuePeriod(Period valuePeriod) {
                super.setValuePeriod(valuePeriod);
                return this;
            }

            @Override
            public Parameter setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Parameter setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Parameter setValueRatio(Ratio valueRatio) {
                super.setValueRatio(valueRatio);
                return this;
            }

            @Override
            public Parameter setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public Parameter setValueSignature(Signature valueSignature) {
                super.setValueSignature(valueSignature);
                return this;
            }

            @Override
            public Parameter setValueTiming(Timing valueTiming) {
                super.setValueTiming(valueTiming);
                return this;
            }

            @Override
            public Parameter setValueContactDetail(ContactDetail valueContactDetail) {
                super.setValueContactDetail(valueContactDetail);
                return this;
            }

            @Override
            public Parameter setValueDataRequirement(DataRequirement valueDataRequirement) {
                super.setValueDataRequirement(valueDataRequirement);
                return this;
            }

            @Override
            public Parameter setValueExpression(Expression valueExpression) {
                super.setValueExpression(valueExpression);
                return this;
            }

            @Override
            public Parameter setValueParameterDefinition(ParameterDefinition valueParameterDefinition) {
                super.setValueParameterDefinition(valueParameterDefinition);
                return this;
            }

            @Override
            public Parameter setValueTriggerDefinition(TriggerDefinition valueTriggerDefinition) {
                super.setValueTriggerDefinition(valueTriggerDefinition);
                return this;
            }

            @Override
            public Parameter setValueUsageContext(UsageContext valueUsageContext) {
                super.setValueUsageContext(valueUsageContext);
                return this;
            }

            @Override
            public Parameter setValueMeta(Meta valueMeta) {
                super.setValueMeta(valueMeta);
                return this;
            }

            @Override
            public Parameter setResource(Resource resource) {
                super.setResource(resource);
                return this;
            }

            public Parameter addPart(Parameter p) {
                this.part = Lists.add(this.part, p);
                return this;
            }
        }

        public R5 addParameter(Parameter p) {
            this.parameter = Lists.add(this.parameter, p);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Parameters", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({"parameter"})
    public static class R6 extends Parameters {
        private List<Parameter> parameter;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "name",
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
            "valueMeta",
            "resource",
            "part"
        })
        public static class Parameter extends Parameters.Parameter {

            public Parameter() {}

            public Parameter(String name) {
                super(name);
            }

            private Long valueInteger64;

            private CodeableReference valueCodeableReference;

            private RatioRange valueRatioRange;

            private SampledData valueSampledData;

            private RelatedArtifact valueRelatedArtifact;

            private Availability valueAvailability;

            private ExtendedContactDetail valueExtendedContactDetail;

            private VirtualServiceDetail valueVirtualServiceDetail;

            private Dosage.R6 valueDosage;

            private List<Parameter> part;

            @Override
            public Parameter setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Parameter setValueBase64Binary(String valueBase64Binary) {
                super.setValueBase64Binary(valueBase64Binary);
                return this;
            }

            @Override
            public Parameter setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Parameter setValueCanonical(String valueCanonical) {
                super.setValueCanonical(valueCanonical);
                return this;
            }

            @Override
            public Parameter setValueCode(String valueCode) {
                super.setValueCode(valueCode);
                return this;
            }

            @Override
            public Parameter setValueDate(LocalDate valueDate) {
                super.setValueDate(valueDate);
                return this;
            }

            @Override
            public Parameter setValueDateTime(OffsetDateTime valueDateTime) {
                super.setValueDateTime(valueDateTime);
                return this;
            }

            @Override
            public Parameter setValueDecimal(BigDecimal valueDecimal) {
                super.setValueDecimal(valueDecimal);
                return this;
            }

            @Override
            public Parameter setValueId(String valueId) {
                super.setValueId(valueId);
                return this;
            }

            @Override
            public Parameter setValueInstant(OffsetDateTime valueInstant) {
                super.setValueInstant(valueInstant);
                return this;
            }

            @Override
            public Parameter setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Parameter setValueMarkdown(String valueMarkdown) {
                super.setValueMarkdown(valueMarkdown);
                return this;
            }

            @Override
            public Parameter setValueOid(String valueOid) {
                super.setValueOid(valueOid);
                return this;
            }

            @Override
            public Parameter setValuePositiveInt(Integer valuePositiveInt) {
                super.setValuePositiveInt(valuePositiveInt);
                return this;
            }

            @Override
            public Parameter setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public Parameter setValueTime(LocalTime valueTime) {
                super.setValueTime(valueTime);
                return this;
            }

            @Override
            public Parameter setValueUnsignedInt(Integer valueUnsignedInt) {
                super.setValueUnsignedInt(valueUnsignedInt);
                return this;
            }

            @Override
            public Parameter setValueUri(String valueUri) {
                super.setValueUri(valueUri);
                return this;
            }

            @Override
            public Parameter setValueUrl(String valueUrl) {
                super.setValueUrl(valueUrl);
                return this;
            }

            @Override
            public Parameter setValueUuid(String valueUuid) {
                super.setValueUuid(valueUuid);
                return this;
            }

            @Override
            public Parameter setValueAddress(Address valueAddress) {
                super.setValueAddress(valueAddress);
                return this;
            }

            @Override
            public Parameter setValueAge(Age valueAge) {
                super.setValueAge(valueAge);
                return this;
            }

            @Override
            public Parameter setValueAnnotation(Annotation valueAnnotation) {
                super.setValueAnnotation(valueAnnotation);
                return this;
            }

            @Override
            public Parameter setValueAttachment(Attachment valueAttachment) {
                super.setValueAttachment(valueAttachment);
                return this;
            }

            @Override
            public Parameter setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Parameter setValueCoding(Coding valueCoding) {
                super.setValueCoding(valueCoding);
                return this;
            }

            @Override
            public Parameter setValueContactPoint(ContactPoint valueContactPoint) {
                super.setValueContactPoint(valueContactPoint);
                return this;
            }

            @Override
            public Parameter setValueCount(Count valueCount) {
                super.setValueCount(valueCount);
                return this;
            }

            @Override
            public Parameter setValueDistance(Distance valueDistance) {
                super.setValueDistance(valueDistance);
                return this;
            }

            @Override
            public Parameter setValueDuration(Duration valueDuration) {
                super.setValueDuration(valueDuration);
                return this;
            }

            @Override
            public Parameter setValueHumanName(HumanName valueHumanName) {
                super.setValueHumanName(valueHumanName);
                return this;
            }

            @Override
            public Parameter setValueIdentifier(Identifier valueIdentifier) {
                super.setValueIdentifier(valueIdentifier);
                return this;
            }

            @Override
            public Parameter setValueMoney(Money valueMoney) {
                super.setValueMoney(valueMoney);
                return this;
            }

            @Override
            public Parameter setValuePeriod(Period valuePeriod) {
                super.setValuePeriod(valuePeriod);
                return this;
            }

            @Override
            public Parameter setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Parameter setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Parameter setValueRatio(Ratio valueRatio) {
                super.setValueRatio(valueRatio);
                return this;
            }

            @Override
            public Parameter setValueReference(Reference valueReference) {
                super.setValueReference(valueReference);
                return this;
            }

            @Override
            public Parameter setValueSignature(Signature valueSignature) {
                super.setValueSignature(valueSignature);
                return this;
            }

            @Override
            public Parameter setValueTiming(Timing valueTiming) {
                super.setValueTiming(valueTiming);
                return this;
            }

            @Override
            public Parameter setValueContactDetail(ContactDetail valueContactDetail) {
                super.setValueContactDetail(valueContactDetail);
                return this;
            }

            @Override
            public Parameter setValueDataRequirement(DataRequirement valueDataRequirement) {
                super.setValueDataRequirement(valueDataRequirement);
                return this;
            }

            @Override
            public Parameter setValueExpression(Expression valueExpression) {
                super.setValueExpression(valueExpression);
                return this;
            }

            @Override
            public Parameter setValueParameterDefinition(ParameterDefinition valueParameterDefinition) {
                super.setValueParameterDefinition(valueParameterDefinition);
                return this;
            }

            @Override
            public Parameter setValueTriggerDefinition(TriggerDefinition valueTriggerDefinition) {
                super.setValueTriggerDefinition(valueTriggerDefinition);
                return this;
            }

            @Override
            public Parameter setValueUsageContext(UsageContext valueUsageContext) {
                super.setValueUsageContext(valueUsageContext);
                return this;
            }

            @Override
            public Parameter setValueMeta(Meta valueMeta) {
                super.setValueMeta(valueMeta);
                return this;
            }

            @Override
            public Parameter setResource(Resource resource) {
                super.setResource(resource);
                return this;
            }
        }
    }
}
