package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR ElementDefinition — one element inside a {@code StructureDefinition.snapshot} or
 * {@code differential}, describing a field on a resource or datatype.
 *
 * <p>ElementDefinition is FHIR's largest complex type with ~60 top-level fields and ~15
 * nested backbone elements. One class serves R4 and R5: it holds the elements of both, and each
 * choice element ({@code defaultValue[x]}, {@code fixed[x]}, {@code pattern[x]},
 * {@code example.value[x]}, {@code minValue[x]}, {@code maxValue[x]}) has a field for every type
 * either release allows there. The backbone inner classes are kept simple ({@code
 * Slicing.Discriminator.type} and friends are plain codes).
 *
 * <p>See https://hl7.org/fhir/elementdefinition.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ElementDefinition")
public class ElementDefinition extends BackboneElement {

    // ---- Identity ----
    private String path;
    private List<String> representation;
    private String sliceName;
    private Boolean sliceIsConstraining;
    private String label;
    private List<Coding> code;

    // ---- Slicing + base ----
    private Slicing slicing;
    private Base base;
    private String contentReference;

    // ---- Type and cardinality ----
    private Integer min;
    private String max;
    private List<Type> type;

    // ---- Human readable ----
    // The FHIR wire name is `short` (a Java keyword, hence the field spelling); the alias keeps
    // JSON persisted under the accidental `short_` spelling readable.
    @JsonProperty("short")
    @JsonAlias("short_")
    private String short_;

    private String definition;
    private String comment;
    private String requirements;
    private List<String> alias;
    private List<String> mappingTargets;
    private String orderMeaning;

    // ---- Default / fixed / pattern values ----
    // defaultValue[x]: every type R5 allows, then R4's Contributor
    private String defaultValueBase64Binary;
    private Boolean defaultValueBoolean;
    private String defaultValueCanonical;
    private String defaultValueCode;
    private LocalDate defaultValueDate;
    private OffsetDateTime defaultValueDateTime;
    private BigDecimal defaultValueDecimal;
    private String defaultValueId;
    private OffsetDateTime defaultValueInstant;
    private Integer defaultValueInteger;
    private Long defaultValueInteger64;
    private String defaultValueMarkdown;
    private String defaultValueOid;
    private Integer defaultValuePositiveInt;
    private String defaultValueString;
    private LocalTime defaultValueTime;
    private Integer defaultValueUnsignedInt;
    private String defaultValueUri;
    private String defaultValueUrl;
    private String defaultValueUuid;
    private Address defaultValueAddress;
    private Age defaultValueAge;
    private Annotation defaultValueAnnotation;
    private Attachment defaultValueAttachment;
    private CodeableConcept defaultValueCodeableConcept;
    private CodeableReference defaultValueCodeableReference;
    private Coding defaultValueCoding;
    private ContactPoint defaultValueContactPoint;
    private Count defaultValueCount;
    private Distance defaultValueDistance;
    private Duration defaultValueDuration;
    private HumanName defaultValueHumanName;
    private Identifier defaultValueIdentifier;
    private Money defaultValueMoney;
    private Period defaultValuePeriod;
    private Quantity defaultValueQuantity;
    private Range defaultValueRange;
    private Ratio defaultValueRatio;
    private RatioRange defaultValueRatioRange;
    private Reference defaultValueReference;
    private SampledData defaultValueSampledData;
    private Signature defaultValueSignature;
    private Timing defaultValueTiming;
    private ContactDetail defaultValueContactDetail;
    private DataRequirement defaultValueDataRequirement;
    private Expression defaultValueExpression;
    private ParameterDefinition defaultValueParameterDefinition;
    private RelatedArtifact defaultValueRelatedArtifact;
    private TriggerDefinition defaultValueTriggerDefinition;
    private UsageContext defaultValueUsageContext;
    private Availability defaultValueAvailability;
    private ExtendedContactDetail defaultValueExtendedContactDetail;
    private VirtualServiceDetail defaultValueVirtualServiceDetail; // R6
    private Dosage defaultValueDosage;
    private Meta defaultValueMeta;
    private Contributor defaultValueContributor;

    // fixed[x]: every type R5 allows, then R4's Contributor
    private String fixedBase64Binary;
    private Boolean fixedBoolean;
    private String fixedCanonical;
    private String fixedCode;
    private LocalDate fixedDate;
    private OffsetDateTime fixedDateTime;
    private BigDecimal fixedDecimal;
    private String fixedId;
    private OffsetDateTime fixedInstant;
    private Integer fixedInteger;
    private Long fixedInteger64;
    private String fixedMarkdown;
    private String fixedOid;
    private Integer fixedPositiveInt;
    private String fixedString;
    private LocalTime fixedTime;
    private Integer fixedUnsignedInt;
    private String fixedUri;
    private String fixedUrl;
    private String fixedUuid;
    private Address fixedAddress;
    private Age fixedAge;
    private Annotation fixedAnnotation;
    private Attachment fixedAttachment;
    private CodeableConcept fixedCodeableConcept;
    private CodeableReference fixedCodeableReference;
    private Coding fixedCoding;
    private ContactPoint fixedContactPoint;
    private Count fixedCount;
    private Distance fixedDistance;
    private Duration fixedDuration;
    private HumanName fixedHumanName;
    private Identifier fixedIdentifier;
    private Money fixedMoney;
    private Period fixedPeriod;
    private Quantity fixedQuantity;
    private Range fixedRange;
    private Ratio fixedRatio;
    private RatioRange fixedRatioRange;
    private Reference fixedReference;
    private SampledData fixedSampledData;
    private Signature fixedSignature;
    private Timing fixedTiming;
    private ContactDetail fixedContactDetail;
    private DataRequirement fixedDataRequirement;
    private Expression fixedExpression;
    private ParameterDefinition fixedParameterDefinition;
    private RelatedArtifact fixedRelatedArtifact;
    private TriggerDefinition fixedTriggerDefinition;
    private UsageContext fixedUsageContext;
    private Availability fixedAvailability;
    private ExtendedContactDetail fixedExtendedContactDetail;
    private VirtualServiceDetail fixedVirtualServiceDetail; // R6
    private Dosage fixedDosage;
    private Meta fixedMeta;
    private Contributor fixedContributor;

    // pattern[x]: every type R5 allows, then R4's Contributor
    private String patternBase64Binary;
    private Boolean patternBoolean;
    private String patternCanonical;
    private String patternCode;
    private LocalDate patternDate;
    private OffsetDateTime patternDateTime;
    private BigDecimal patternDecimal;
    private String patternId;
    private OffsetDateTime patternInstant;
    private Integer patternInteger;
    private Long patternInteger64;
    private String patternMarkdown;
    private String patternOid;
    private Integer patternPositiveInt;
    private String patternString;
    private LocalTime patternTime;
    private Integer patternUnsignedInt;
    private String patternUri;
    private String patternUrl;
    private String patternUuid;
    private Address patternAddress;
    private Age patternAge;
    private Annotation patternAnnotation;
    private Attachment patternAttachment;
    private CodeableConcept patternCodeableConcept;
    private CodeableReference patternCodeableReference;
    private Coding patternCoding;
    private ContactPoint patternContactPoint;
    private Count patternCount;
    private Distance patternDistance;
    private Duration patternDuration;
    private HumanName patternHumanName;
    private Identifier patternIdentifier;
    private Money patternMoney;
    private Period patternPeriod;
    private Quantity patternQuantity;
    private Range patternRange;
    private Ratio patternRatio;
    private RatioRange patternRatioRange;
    private Reference patternReference;
    private SampledData patternSampledData;
    private Signature patternSignature;
    private Timing patternTiming;
    private ContactDetail patternContactDetail;
    private DataRequirement patternDataRequirement;
    private Expression patternExpression;
    private ParameterDefinition patternParameterDefinition;
    private RelatedArtifact patternRelatedArtifact;
    private TriggerDefinition patternTriggerDefinition;
    private UsageContext patternUsageContext;
    private Availability patternAvailability;
    private ExtendedContactDetail patternExtendedContactDetail;
    private VirtualServiceDetail patternVirtualServiceDetail; // R6
    private Dosage patternDosage;
    private Meta patternMeta;
    private Contributor patternContributor;

    // ---- Examples + meaningWhenMissing ----
    private List<Example> example;
    private String meaningWhenMissing;

    // ---- Value range and length ----
    // minValue[x] (integer64 is R5 only)
    private LocalDate minValueDate;
    private OffsetDateTime minValueDateTime;
    private OffsetDateTime minValueInstant;
    private LocalTime minValueTime;
    private BigDecimal minValueDecimal;
    private Integer minValueInteger;
    private Long minValueInteger64;
    private Integer minValuePositiveInt;
    private Integer minValueUnsignedInt;
    private Quantity minValueQuantity;

    // maxValue[x] (integer64 is R5 only)
    private LocalDate maxValueDate;
    private OffsetDateTime maxValueDateTime;
    private OffsetDateTime maxValueInstant;
    private LocalTime maxValueTime;
    private BigDecimal maxValueDecimal;
    private Integer maxValueInteger;
    private Long maxValueInteger64;
    private Integer maxValuePositiveInt;
    private Integer maxValueUnsignedInt;
    private Quantity maxValueQuantity;

    private Integer maxLength;

    // ---- Validation ----
    private Boolean mustSupport;
    private Boolean isModifier;
    private String isModifierReason;
    private Boolean isSummary;
    private Binding binding;
    /** The ids of the constraints that apply to the element ({@code ele-1}). */
    private List<String> condition;

    private List<Constraint> constraint;
    /** R5 and later: the element must have a value, not only extensions. */
    private Boolean mustHaveValue;
    /** R5 and later: extensions that may stand in for the value (canonicals). */
    private List<String> valueAlternatives;

    private List<Mapping> mapping;

    // ---- Backbone inner classes ----

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Slicing extends Element {
        private List<Discriminator> discriminator;
        private String description;
        private Boolean ordered;
        private String rules; // closed | open | openAtEnd
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Discriminator extends Element {
        private String type; // value | exists | type | profile | position
        private String path;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Base extends Element {
        private String path;
        private Integer min;
        private String max;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Type extends Element {
        private String code;
        private List<String> profile;
        private List<String> targetProfile;
        private List<String> aggregation;
        private String versioning;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Example extends Element {
        private String label;

        // value[x]: every type R5 allows, then R4's Contributor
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
        private VirtualServiceDetail valueVirtualServiceDetail; // R6
        private Dosage valueDosage;
        private Meta valueMeta;
        private Contributor valueContributor;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Constraint extends Element {
        private String key;
        private String requirements;
        private String severity; // error | warning
        private Boolean suppress;
        private String human;
        private String expression; // FHIRPath
        private String xpath;
        private String source;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Binding extends Element {
        private String strength; // required | extensible | preferred | example
        private String description;
        private String valueSet;
        /** Additional bindings (R5+; normative in the R6 ballot) — usage-scoped bindings beside
         * the main one, e.g. a UI pick-list or a component-specific required set. */
        private List<Additional> additional;

        public Binding addAdditional(Additional a) {
            this.additional = Lists.add(this.additional, a);
            return this;
        }
    }

    /**
     * One additional binding — {@code ElementDefinition.binding.additional} as shaped by the R6
     * ballot (unchanged there since the previous normative ballot, so a stable target).
     */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Additional extends Element {
        /** R6: a key the binding is known by. */
        private String key;

        /** maximum | minimum | required | extensible | candidate | current | preferred | ui | starter | component */
        private String purpose;

        private String valueSet; // canonical
        private String documentation; // markdown
        private String shortDoco;
        private List<UsageContext> usage;
        private Boolean any;

        public Additional addUsage(UsageContext u) {
            this.usage = Lists.add(this.usage, u);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Mapping extends Element {
        private String identity;
        private String language;
        private String map;
        private String comment;
    }
}
