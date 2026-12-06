package org.helex.forge.resource;

import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.SampledData;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Observation")
public abstract class Observation extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private List<Reference> partOf;

    private String status;

    private List<CodeableConcept> category;

    private CodeableConcept code;

    private Reference subject;

    private List<Reference> focus;

    private Reference encounter;

    private OffsetDateTime effectiveDateTime;

    private Period effectivePeriod;

    private Timing effectiveTiming;

    private OffsetDateTime effectiveInstant;

    private OffsetDateTime issued;

    private List<Reference> performer;

    private Quantity valueQuantity;

    private CodeableConcept valueCodeableConcept;

    private String valueString;

    private Boolean valueBoolean;

    private Integer valueInteger;

    private Range valueRange;

    private Ratio valueRatio;

    private LocalTime valueTime;

    private OffsetDateTime valueDateTime;

    private Period valuePeriod;

    private CodeableConcept dataAbsentReason;

    private List<CodeableConcept> interpretation;

    private List<Annotation> note;

    private CodeableConcept bodySite;

    private CodeableConcept method;

    private Reference specimen;

    private Reference device;

    private List<Reference> hasMember;

    private List<Reference> derivedFrom;

    public abstract List<? extends ReferenceRange> getReferenceRange();

    public abstract List<? extends Component> getComponent();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class ReferenceRange extends BackboneElement {
        private Quantity low;

        private Quantity high;

        private CodeableConcept type;

        private List<CodeableConcept> appliesTo;

        private Range age;

        private String text;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Component extends BackboneElement {
        private CodeableConcept code;

        private Quantity valueQuantity;

        private CodeableConcept valueCodeableConcept;

        private String valueString;

        private Boolean valueBoolean;

        private Integer valueInteger;

        private Range valueRange;

        private Ratio valueRatio;

        private LocalTime valueTime;

        private OffsetDateTime valueDateTime;

        private Period valuePeriod;

        private CodeableConcept dataAbsentReason;

        private List<CodeableConcept> interpretation;

        public abstract List<? extends ReferenceRange> getReferenceRange();
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Observation", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "status",
        "category",
        "code",
        "subject",
        "focus",
        "encounter",
        "effectiveDateTime",
        "effectivePeriod",
        "effectiveTiming",
        "effectiveInstant",
        "issued",
        "performer",
        "valueQuantity",
        "valueCodeableConcept",
        "valueString",
        "valueBoolean",
        "valueInteger",
        "valueRange",
        "valueRatio",
        "valueSampledData",
        "valueTime",
        "valueDateTime",
        "valuePeriod",
        "dataAbsentReason",
        "interpretation",
        "note",
        "bodySite",
        "method",
        "specimen",
        "device",
        "referenceRange",
        "hasMember",
        "derivedFrom",
        "component"
    })
    public static class R4 extends Observation {
        private SampledData.R4 valueSampledData;

        private List<ReferenceRange> referenceRange;

        private List<Component> component;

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
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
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
        public R4 setFocus(List<Reference> focus) {
            super.setFocus(focus);
            return this;
        }

        @Override
        public R4 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R4 setEffectiveDateTime(OffsetDateTime effectiveDateTime) {
            super.setEffectiveDateTime(effectiveDateTime);
            return this;
        }

        @Override
        public R4 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Override
        public R4 setEffectiveTiming(Timing effectiveTiming) {
            super.setEffectiveTiming(effectiveTiming);
            return this;
        }

        @Override
        public R4 setEffectiveInstant(OffsetDateTime effectiveInstant) {
            super.setEffectiveInstant(effectiveInstant);
            return this;
        }

        @Override
        public R4 setIssued(OffsetDateTime issued) {
            super.setIssued(issued);
            return this;
        }

        @Override
        public R4 setPerformer(List<Reference> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R4 setValueQuantity(Quantity valueQuantity) {
            super.setValueQuantity(valueQuantity);
            return this;
        }

        @Override
        public R4 setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
            super.setValueCodeableConcept(valueCodeableConcept);
            return this;
        }

        @Override
        public R4 setValueString(String valueString) {
            super.setValueString(valueString);
            return this;
        }

        @Override
        public R4 setValueBoolean(Boolean valueBoolean) {
            super.setValueBoolean(valueBoolean);
            return this;
        }

        @Override
        public R4 setValueInteger(Integer valueInteger) {
            super.setValueInteger(valueInteger);
            return this;
        }

        @Override
        public R4 setValueRange(Range valueRange) {
            super.setValueRange(valueRange);
            return this;
        }

        @Override
        public R4 setValueRatio(Ratio valueRatio) {
            super.setValueRatio(valueRatio);
            return this;
        }

        @Override
        public R4 setValueTime(LocalTime valueTime) {
            super.setValueTime(valueTime);
            return this;
        }

        @Override
        public R4 setValueDateTime(OffsetDateTime valueDateTime) {
            super.setValueDateTime(valueDateTime);
            return this;
        }

        @Override
        public R4 setValuePeriod(Period valuePeriod) {
            super.setValuePeriod(valuePeriod);
            return this;
        }

        @Override
        public R4 setDataAbsentReason(CodeableConcept dataAbsentReason) {
            super.setDataAbsentReason(dataAbsentReason);
            return this;
        }

        @Override
        public R4 setInterpretation(List<CodeableConcept> interpretation) {
            super.setInterpretation(interpretation);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setBodySite(CodeableConcept bodySite) {
            super.setBodySite(bodySite);
            return this;
        }

        @Override
        public R4 setMethod(CodeableConcept method) {
            super.setMethod(method);
            return this;
        }

        @Override
        public R4 setSpecimen(Reference specimen) {
            super.setSpecimen(specimen);
            return this;
        }

        @Override
        public R4 setDevice(Reference device) {
            super.setDevice(device);
            return this;
        }

        @Override
        public R4 setHasMember(List<Reference> hasMember) {
            super.setHasMember(hasMember);
            return this;
        }

        @Override
        public R4 setDerivedFrom(List<Reference> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"low", "high", "type", "appliesTo", "age", "text"})
        public static class ReferenceRange extends Observation.ReferenceRange {
            @Override
            public ReferenceRange setLow(Quantity low) {
                super.setLow(low);
                return this;
            }

            @Override
            public ReferenceRange setHigh(Quantity high) {
                super.setHigh(high);
                return this;
            }

            @Override
            public ReferenceRange setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public ReferenceRange setAppliesTo(List<CodeableConcept> appliesTo) {
                super.setAppliesTo(appliesTo);
                return this;
            }

            @Override
            public ReferenceRange setAge(Range age) {
                super.setAge(age);
                return this;
            }

            @Override
            public ReferenceRange setText(String text) {
                super.setText(text);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "code",
            "valueQuantity",
            "valueCodeableConcept",
            "valueString",
            "valueBoolean",
            "valueInteger",
            "valueRange",
            "valueRatio",
            "valueSampledData",
            "valueTime",
            "valueDateTime",
            "valuePeriod",
            "dataAbsentReason",
            "interpretation",
            "referenceRange"
        })
        public static class Component extends Observation.Component {
            private SampledData.R4 valueSampledData;

            private List<ReferenceRange> referenceRange;

            @Override
            public Component setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Component setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Component setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Component setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public Component setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Component setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Component setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Component setValueRatio(Ratio valueRatio) {
                super.setValueRatio(valueRatio);
                return this;
            }

            @Override
            public Component setValueTime(LocalTime valueTime) {
                super.setValueTime(valueTime);
                return this;
            }

            @Override
            public Component setValueDateTime(OffsetDateTime valueDateTime) {
                super.setValueDateTime(valueDateTime);
                return this;
            }

            @Override
            public Component setValuePeriod(Period valuePeriod) {
                super.setValuePeriod(valuePeriod);
                return this;
            }

            @Override
            public Component setDataAbsentReason(CodeableConcept dataAbsentReason) {
                super.setDataAbsentReason(dataAbsentReason);
                return this;
            }

            @Override
            public Component setInterpretation(List<CodeableConcept> interpretation) {
                super.setInterpretation(interpretation);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Observation", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesReference",
        "basedOn",
        "triggeredBy",
        "partOf",
        "status",
        "category",
        "code",
        "subject",
        "focus",
        "encounter",
        "effectiveDateTime",
        "effectivePeriod",
        "effectiveTiming",
        "effectiveInstant",
        "issued",
        "performer",
        "valueQuantity",
        "valueCodeableConcept",
        "valueString",
        "valueBoolean",
        "valueInteger",
        "valueRange",
        "valueRatio",
        "valueSampledData",
        "valueTime",
        "valueDateTime",
        "valuePeriod",
        "valueAttachment",
        "valueReference",
        "dataAbsentReason",
        "interpretation",
        "note",
        "bodySite",
        "bodyStructure",
        "method",
        "specimen",
        "device",
        "referenceRange",
        "hasMember",
        "derivedFrom",
        "component"
    })
    public static class R5 extends Observation {
        private String instantiatesCanonical;

        private Reference instantiatesReference;

        private List<TriggeredBy> triggeredBy;

        private SampledData valueSampledData;

        private Attachment valueAttachment;

        private Reference valueReference;

        private Reference bodyStructure;

        private List<ReferenceRange> referenceRange;

        private List<Component> component;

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
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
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
        public R5 setFocus(List<Reference> focus) {
            super.setFocus(focus);
            return this;
        }

        @Override
        public R5 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R5 setEffectiveDateTime(OffsetDateTime effectiveDateTime) {
            super.setEffectiveDateTime(effectiveDateTime);
            return this;
        }

        @Override
        public R5 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Override
        public R5 setEffectiveTiming(Timing effectiveTiming) {
            super.setEffectiveTiming(effectiveTiming);
            return this;
        }

        @Override
        public R5 setEffectiveInstant(OffsetDateTime effectiveInstant) {
            super.setEffectiveInstant(effectiveInstant);
            return this;
        }

        @Override
        public R5 setIssued(OffsetDateTime issued) {
            super.setIssued(issued);
            return this;
        }

        @Override
        public R5 setPerformer(List<Reference> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R5 setValueQuantity(Quantity valueQuantity) {
            super.setValueQuantity(valueQuantity);
            return this;
        }

        @Override
        public R5 setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
            super.setValueCodeableConcept(valueCodeableConcept);
            return this;
        }

        @Override
        public R5 setValueString(String valueString) {
            super.setValueString(valueString);
            return this;
        }

        @Override
        public R5 setValueBoolean(Boolean valueBoolean) {
            super.setValueBoolean(valueBoolean);
            return this;
        }

        @Override
        public R5 setValueInteger(Integer valueInteger) {
            super.setValueInteger(valueInteger);
            return this;
        }

        @Override
        public R5 setValueRange(Range valueRange) {
            super.setValueRange(valueRange);
            return this;
        }

        @Override
        public R5 setValueRatio(Ratio valueRatio) {
            super.setValueRatio(valueRatio);
            return this;
        }

        @Override
        public R5 setValueTime(LocalTime valueTime) {
            super.setValueTime(valueTime);
            return this;
        }

        @Override
        public R5 setValueDateTime(OffsetDateTime valueDateTime) {
            super.setValueDateTime(valueDateTime);
            return this;
        }

        @Override
        public R5 setValuePeriod(Period valuePeriod) {
            super.setValuePeriod(valuePeriod);
            return this;
        }

        @Override
        public R5 setDataAbsentReason(CodeableConcept dataAbsentReason) {
            super.setDataAbsentReason(dataAbsentReason);
            return this;
        }

        @Override
        public R5 setInterpretation(List<CodeableConcept> interpretation) {
            super.setInterpretation(interpretation);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setBodySite(CodeableConcept bodySite) {
            super.setBodySite(bodySite);
            return this;
        }

        @Override
        public R5 setMethod(CodeableConcept method) {
            super.setMethod(method);
            return this;
        }

        @Override
        public R5 setSpecimen(Reference specimen) {
            super.setSpecimen(specimen);
            return this;
        }

        @Override
        public R5 setDevice(Reference device) {
            super.setDevice(device);
            return this;
        }

        @Override
        public R5 setHasMember(List<Reference> hasMember) {
            super.setHasMember(hasMember);
            return this;
        }

        @Override
        public R5 setDerivedFrom(List<Reference> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class TriggeredBy extends BackboneElement {
            private Reference observation;

            private String type;

            private String reason;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"low", "high", "normalValue", "type", "appliesTo", "age", "text"})
        public static class ReferenceRange extends Observation.ReferenceRange {
            private CodeableConcept normalValue;

            @Override
            public ReferenceRange setLow(Quantity low) {
                super.setLow(low);
                return this;
            }

            @Override
            public ReferenceRange setHigh(Quantity high) {
                super.setHigh(high);
                return this;
            }

            @Override
            public ReferenceRange setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public ReferenceRange setAppliesTo(List<CodeableConcept> appliesTo) {
                super.setAppliesTo(appliesTo);
                return this;
            }

            @Override
            public ReferenceRange setAge(Range age) {
                super.setAge(age);
                return this;
            }

            @Override
            public ReferenceRange setText(String text) {
                super.setText(text);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "code",
            "valueQuantity",
            "valueCodeableConcept",
            "valueString",
            "valueBoolean",
            "valueInteger",
            "valueRange",
            "valueRatio",
            "valueSampledData",
            "valueTime",
            "valueDateTime",
            "valuePeriod",
            "valueAttachment",
            "valueReference",
            "dataAbsentReason",
            "interpretation",
            "referenceRange"
        })
        public static class Component extends Observation.Component {
            private SampledData valueSampledData;

            private Attachment valueAttachment;

            private Reference valueReference;

            private List<ReferenceRange> referenceRange;

            @Override
            public Component setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Component setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Component setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Component setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public Component setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Component setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Component setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Component setValueRatio(Ratio valueRatio) {
                super.setValueRatio(valueRatio);
                return this;
            }

            @Override
            public Component setValueTime(LocalTime valueTime) {
                super.setValueTime(valueTime);
                return this;
            }

            @Override
            public Component setValueDateTime(OffsetDateTime valueDateTime) {
                super.setValueDateTime(valueDateTime);
                return this;
            }

            @Override
            public Component setValuePeriod(Period valuePeriod) {
                super.setValuePeriod(valuePeriod);
                return this;
            }

            @Override
            public Component setDataAbsentReason(CodeableConcept dataAbsentReason) {
                super.setDataAbsentReason(dataAbsentReason);
                return this;
            }

            @Override
            public Component setInterpretation(List<CodeableConcept> interpretation) {
                super.setInterpretation(interpretation);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Observation", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "triggeredBy",
        "partOf",
        "status",
        "statusReason",
        "category",
        "code",
        "subject",
        "focus",
        "organizer",
        "encounter",
        "effectiveDateTime",
        "effectivePeriod",
        "effectiveTiming",
        "effectiveInstant",
        "issued",
        "performer",
        "valueQuantity",
        "valueCodeableConcept",
        "valueString",
        "valueBoolean",
        "valueInteger",
        "valueRange",
        "valueRatio",
        "valueSampledData",
        "valueTime",
        "valueDateTime",
        "valuePeriod",
        "valueAttachment",
        "dataAbsentReason",
        "interpretation",
        "context",
        "note",
        "bodySite",
        "bodyStructure",
        "method",
        "specimen",
        "device",
        "supportingDevice",
        "referenceRange",
        "hasMember",
        "derivedFrom",
        "component"
    })
    public static class R6 extends Observation {
        private List<TriggeredBy> triggeredBy;

        private CodeableConcept statusReason;

        private Boolean organizer;

        private SampledData valueSampledData;

        private Attachment valueAttachment;

        private List<CodeableReference> context;

        private List<CodeableReference> bodyStructure;

        private List<CodeableReference> supportingDevice;

        private List<ReferenceRange> referenceRange;

        private List<Component> component;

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
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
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
        public R6 setFocus(List<Reference> focus) {
            super.setFocus(focus);
            return this;
        }

        @Override
        public R6 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R6 setEffectiveDateTime(OffsetDateTime effectiveDateTime) {
            super.setEffectiveDateTime(effectiveDateTime);
            return this;
        }

        @Override
        public R6 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Override
        public R6 setEffectiveTiming(Timing effectiveTiming) {
            super.setEffectiveTiming(effectiveTiming);
            return this;
        }

        @Override
        public R6 setEffectiveInstant(OffsetDateTime effectiveInstant) {
            super.setEffectiveInstant(effectiveInstant);
            return this;
        }

        @Override
        public R6 setIssued(OffsetDateTime issued) {
            super.setIssued(issued);
            return this;
        }

        @Override
        public R6 setPerformer(List<Reference> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R6 setValueQuantity(Quantity valueQuantity) {
            super.setValueQuantity(valueQuantity);
            return this;
        }

        @Override
        public R6 setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
            super.setValueCodeableConcept(valueCodeableConcept);
            return this;
        }

        @Override
        public R6 setValueString(String valueString) {
            super.setValueString(valueString);
            return this;
        }

        @Override
        public R6 setValueBoolean(Boolean valueBoolean) {
            super.setValueBoolean(valueBoolean);
            return this;
        }

        @Override
        public R6 setValueInteger(Integer valueInteger) {
            super.setValueInteger(valueInteger);
            return this;
        }

        @Override
        public R6 setValueRange(Range valueRange) {
            super.setValueRange(valueRange);
            return this;
        }

        @Override
        public R6 setValueRatio(Ratio valueRatio) {
            super.setValueRatio(valueRatio);
            return this;
        }

        @Override
        public R6 setValueTime(LocalTime valueTime) {
            super.setValueTime(valueTime);
            return this;
        }

        @Override
        public R6 setValueDateTime(OffsetDateTime valueDateTime) {
            super.setValueDateTime(valueDateTime);
            return this;
        }

        @Override
        public R6 setValuePeriod(Period valuePeriod) {
            super.setValuePeriod(valuePeriod);
            return this;
        }

        @Override
        public R6 setDataAbsentReason(CodeableConcept dataAbsentReason) {
            super.setDataAbsentReason(dataAbsentReason);
            return this;
        }

        @Override
        public R6 setInterpretation(List<CodeableConcept> interpretation) {
            super.setInterpretation(interpretation);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setBodySite(CodeableConcept bodySite) {
            super.setBodySite(bodySite);
            return this;
        }

        @Override
        public R6 setMethod(CodeableConcept method) {
            super.setMethod(method);
            return this;
        }

        @Override
        public R6 setSpecimen(Reference specimen) {
            super.setSpecimen(specimen);
            return this;
        }

        @Override
        public R6 setDevice(Reference device) {
            super.setDevice(device);
            return this;
        }

        @Override
        public R6 setHasMember(List<Reference> hasMember) {
            super.setHasMember(hasMember);
            return this;
        }

        @Override
        public R6 setDerivedFrom(List<Reference> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class TriggeredBy extends BackboneElement {
            private Reference observation;

            private String type;

            private String reason;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"low", "high", "normalValue", "type", "appliesTo", "age", "text"})
        public static class ReferenceRange extends Observation.ReferenceRange {
            private CodeableConcept normalValue;

            @Override
            public ReferenceRange setLow(Quantity low) {
                super.setLow(low);
                return this;
            }

            @Override
            public ReferenceRange setHigh(Quantity high) {
                super.setHigh(high);
                return this;
            }

            @Override
            public ReferenceRange setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public ReferenceRange setAppliesTo(List<CodeableConcept> appliesTo) {
                super.setAppliesTo(appliesTo);
                return this;
            }

            @Override
            public ReferenceRange setAge(Range age) {
                super.setAge(age);
                return this;
            }

            @Override
            public ReferenceRange setText(String text) {
                super.setText(text);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "code",
            "valueQuantity",
            "valueCodeableConcept",
            "valueString",
            "valueBoolean",
            "valueInteger",
            "valueRange",
            "valueRatio",
            "valueSampledData",
            "valueTime",
            "valueDateTime",
            "valuePeriod",
            "valueAttachment",
            "dataAbsentReason",
            "interpretation",
            "referenceRange"
        })
        public static class Component extends Observation.Component {
            private SampledData valueSampledData;

            private Attachment valueAttachment;

            private List<ReferenceRange> referenceRange;

            @Override
            public Component setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Component setValueQuantity(Quantity valueQuantity) {
                super.setValueQuantity(valueQuantity);
                return this;
            }

            @Override
            public Component setValueCodeableConcept(CodeableConcept valueCodeableConcept) {
                super.setValueCodeableConcept(valueCodeableConcept);
                return this;
            }

            @Override
            public Component setValueString(String valueString) {
                super.setValueString(valueString);
                return this;
            }

            @Override
            public Component setValueBoolean(Boolean valueBoolean) {
                super.setValueBoolean(valueBoolean);
                return this;
            }

            @Override
            public Component setValueInteger(Integer valueInteger) {
                super.setValueInteger(valueInteger);
                return this;
            }

            @Override
            public Component setValueRange(Range valueRange) {
                super.setValueRange(valueRange);
                return this;
            }

            @Override
            public Component setValueRatio(Ratio valueRatio) {
                super.setValueRatio(valueRatio);
                return this;
            }

            @Override
            public Component setValueTime(LocalTime valueTime) {
                super.setValueTime(valueTime);
                return this;
            }

            @Override
            public Component setValueDateTime(OffsetDateTime valueDateTime) {
                super.setValueDateTime(valueDateTime);
                return this;
            }

            @Override
            public Component setValuePeriod(Period valuePeriod) {
                super.setValuePeriod(valuePeriod);
                return this;
            }

            @Override
            public Component setDataAbsentReason(CodeableConcept dataAbsentReason) {
                super.setDataAbsentReason(dataAbsentReason);
                return this;
            }

            @Override
            public Component setInterpretation(List<CodeableConcept> interpretation) {
                super.setInterpretation(interpretation);
                return this;
            }
        }
    }
}
