package org.helex.forge.datatype;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * A condition for applying a dosage (FHIR R6, {@code DosageCondition}): a code, an operation and a value of any type.
 *
 * <p>New in R6. {@code value[x]} is one field per type, as on {@link Extension}. See https://build.fhir.org/dosagecondition.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DosageCondition")
public class DosageCondition extends BackboneElement {
    /** The specific event occurrence or resource context used as a base point (reference point) in time */
    private CodeableConcept code;
    /** Additional details about the event - depends on the code */
    private CodeableConcept details;
    /** eq | ne | in | nin | gt | lt | ge | le | sa | eb | ap */
    private String operation;
    /** value[x] — The value for this critera */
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
    private VirtualServiceDetail valueVirtualServiceDetail;
    /** R6's Dosage: only R6 has this type. */
    private Dosage.R6 valueDosage;

    private Meta valueMeta;
    /** Free-text description */
    private String text;
}
