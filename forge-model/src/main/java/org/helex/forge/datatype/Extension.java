package org.helex.forge.datatype;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TerminologyClient;
import org.helex.forge.validation.TypeForged;
import org.helex.forge.validation.Validatable;
import org.helex.forge.validation.ValidationError;

/**
 * FHIR Extension, with a field for every type {@code value[x]} allows: all of R5's and R4's,
 * R4's {@code Contributor} included.
 *
 * <p>The list was a curated subset once. A value of a type that had no field was passed over on
 * reading, which nothing reported; conversion between releases carries elements as extension
 * values of any type, so the subset became every type.
 *
 * <p>Placed in {@code org.helex.forge.datatype} rather than a root package for consistency with Forge's
 * package layout.
 *
 * <p>See https://hl7.org/fhir/extensibility.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Extension")
public class Extension extends Element implements Validatable {

    private String url;

    private String valueString;
    private String valueCode;
    private Integer valueInteger;
    private Integer valuePositiveInt;
    private BigDecimal valueDecimal;
    private OffsetDateTime valueDateTime;
    private LocalDate valueDate;
    private Boolean valueBoolean;
    private Reference valueReference;
    private Identifier valueIdentifier;
    private Coding valueCoding;
    private CodeableConcept valueCodeableConcept;
    /** R5 and later; R4 has no such type, and a converter into R4 carries it as sub-extensions. */
    private CodeableReference valueCodeableReference;

    private Quantity valueQuantity;
    private Age valueAge;
    private Duration valueDuration;
    private Range valueRange;
    private Period valuePeriod;
    private Money valueMoney;
    private Attachment valueAttachment;
    private String valueUrl;
    private String valueUri;
    private RelatedArtifact valueRelatedArtifact;
    private String valueCanonical;
    /** SDC / cqf expressions ({@code initialExpression}, {@code calculatedExpression}, {@code variable}, …). */
    private Expression valueExpression;

    // The rest of what FHIR allows as a value.
    private String valueBase64Binary;
    private String valueId;
    private OffsetDateTime valueInstant;
    /** Written as a JSON number, where R5 writes an {@code integer64} as text; both are read. */
    private Long valueInteger64;

    private String valueMarkdown;
    private String valueOid;
    private LocalTime valueTime;
    private Integer valueUnsignedInt;
    private String valueUuid;
    private Address valueAddress;
    private Annotation valueAnnotation;
    private ContactPoint valueContactPoint;
    private Count valueCount;
    private Distance valueDistance;
    private HumanName valueHumanName;
    private Ratio valueRatio;
    private RatioRange valueRatioRange;
    private SampledData valueSampledData;
    private Signature valueSignature;
    private Timing valueTiming;
    private ContactDetail valueContactDetail;
    private DataRequirement valueDataRequirement;
    private ParameterDefinition valueParameterDefinition;
    private TriggerDefinition valueTriggerDefinition;
    private UsageContext valueUsageContext;
    private Availability valueAvailability;
    private ExtendedContactDetail valueExtendedContactDetail;
    /** R6. */
    private VirtualServiceDetail valueVirtualServiceDetail;

    private Dosage valueDosage;
    private Meta valueMeta;
    /** R4 only; R5 has no such value type, and a converter into R5 carries it as sub-extensions. */
    private Contributor valueContributor;

    public Extension() {}

    public Extension(String url) {
        this.url = url;
    }

    /**
     * Count how many {@code value[x]} slots are currently populated. FHIR invariant
     * {@code ext-1}: an extension has at most one value slot set.
     */
    private int valueSetCount() {
        int count = 0;
        for (Object value : new Object[] {
            valueString,
            valueCode,
            valueInteger,
            valuePositiveInt,
            valueDecimal,
            valueDateTime,
            valueDate,
            valueBoolean,
            valueReference,
            valueIdentifier,
            valueCoding,
            valueCodeableConcept,
            valueCodeableReference,
            valueQuantity,
            valueAge,
            valueDuration,
            valueRange,
            valuePeriod,
            valueMoney,
            valueAttachment,
            valueUrl,
            valueUri,
            valueRelatedArtifact,
            valueCanonical,
            valueExpression,
            valueBase64Binary,
            valueId,
            valueInstant,
            valueInteger64,
            valueMarkdown,
            valueOid,
            valueTime,
            valueUnsignedInt,
            valueUuid,
            valueAddress,
            valueAnnotation,
            valueContactPoint,
            valueCount,
            valueDistance,
            valueHumanName,
            valueRatio,
            valueRatioRange,
            valueSampledData,
            valueSignature,
            valueTiming,
            valueContactDetail,
            valueDataRequirement,
            valueParameterDefinition,
            valueTriggerDefinition,
            valueUsageContext,
            valueAvailability,
            valueExtendedContactDetail,
            valueVirtualServiceDetail,
            valueDosage,
            valueMeta,
            valueContributor
        }) {
            if (value != null) {
                count++;
            }
        }
        return count;
    }

    @Override
    public List<ValidationError> validate(TerminologyClient tc) {
        List<ValidationError> errors = new ArrayList<>();
        if (url == null || url.isEmpty()) {
            errors.add(new ValidationError("url", "ext-required", "Extension.url is required"));
        }
        if (valueSetCount() > 1) {
            errors.add(new ValidationError("value", "ext-1", "Extension may carry at most one value[x]"));
        }
        return errors;
    }
}
