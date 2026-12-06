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
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Procedure")
public abstract class Procedure extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private List<Reference> partOf;

    private String status;

    private CodeableConcept statusReason;

    private CodeableConcept code;

    private Reference subject;

    private Reference encounter;

    private Reference recorder;

    private Reference location;

    private List<Reference> report;

    private List<Annotation> note;

    private List<FocalDevice> focalDevice;

    public abstract List<? extends Performer> getPerformer();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class FocalDevice extends BackboneElement {
        private CodeableConcept action;

        private Reference manipulated;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Performer extends BackboneElement {
        private CodeableConcept function;

        private Reference actor;

        private Reference onBehalfOf;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Procedure", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "partOf",
        "status",
        "statusReason",
        "category",
        "code",
        "subject",
        "encounter",
        "performedDateTime",
        "performedPeriod",
        "performedString",
        "performedAge",
        "performedRange",
        "recorder",
        "asserter",
        "performer",
        "location",
        "reasonCode",
        "reasonReference",
        "bodySite",
        "outcome",
        "report",
        "complication",
        "complicationDetail",
        "followUp",
        "note",
        "focalDevice",
        "usedReference",
        "usedCode"
    })
    public static class R4 extends Procedure {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private CodeableConcept category;

        private OffsetDateTime performedDateTime;

        private Period performedPeriod;

        private String performedString;

        private Age performedAge;

        private Range performedRange;

        private Reference asserter;

        private List<Performer> performer;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private List<CodeableConcept> bodySite;

        private CodeableConcept outcome;

        private List<CodeableConcept> complication;

        private List<Reference> complicationDetail;

        private List<CodeableConcept> followUp;

        private List<Reference> usedReference;

        private List<CodeableConcept> usedCode;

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
        public R4 setStatusReason(CodeableConcept statusReason) {
            super.setStatusReason(statusReason);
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
        public R4 setRecorder(Reference recorder) {
            super.setRecorder(recorder);
            return this;
        }

        @Override
        public R4 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R4 setReport(List<Reference> report) {
            super.setReport(report);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setFocalDevice(List<FocalDevice> focalDevice) {
            super.setFocalDevice(focalDevice);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"function", "actor", "onBehalfOf"})
        public static class Performer extends Procedure.Performer {
            @Override
            public Performer setFunction(CodeableConcept function) {
                super.setFunction(function);
                return this;
            }

            @Override
            public Performer setActor(Reference actor) {
                super.setActor(actor);
                return this;
            }

            @Override
            public Performer setOnBehalfOf(Reference onBehalfOf) {
                super.setOnBehalfOf(onBehalfOf);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Procedure", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "partOf",
        "status",
        "statusReason",
        "category",
        "code",
        "subject",
        "focus",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceString",
        "occurrenceAge",
        "occurrenceRange",
        "occurrenceTiming",
        "recorded",
        "recorder",
        "reportedBoolean",
        "reportedReference",
        "performer",
        "location",
        "reason",
        "bodySite",
        "outcome",
        "report",
        "complication",
        "followUp",
        "note",
        "focalDevice",
        "used",
        "supportingInfo"
    })
    public static class R5 extends Procedure {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private List<CodeableConcept> category;

        private Reference focus;

        private OffsetDateTime occurrenceDateTime;

        private Period occurrencePeriod;

        private String occurrenceString;

        private Age occurrenceAge;

        private Range occurrenceRange;

        private Timing occurrenceTiming;

        private OffsetDateTime recorded;

        private Boolean reportedBoolean;

        private Reference reportedReference;

        private List<Performer> performer;

        private List<CodeableReference> reason;

        private List<CodeableConcept> bodySite;

        private CodeableConcept outcome;

        private List<CodeableReference> complication;

        private List<CodeableConcept> followUp;

        private List<CodeableReference> used;

        private List<Reference> supportingInfo;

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
        public R5 setStatusReason(CodeableConcept statusReason) {
            super.setStatusReason(statusReason);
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
        public R5 setRecorder(Reference recorder) {
            super.setRecorder(recorder);
            return this;
        }

        @Override
        public R5 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R5 setReport(List<Reference> report) {
            super.setReport(report);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setFocalDevice(List<FocalDevice> focalDevice) {
            super.setFocalDevice(focalDevice);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"function", "actor", "onBehalfOf", "period"})
        public static class Performer extends Procedure.Performer {
            private Period period;

            @Override
            public Performer setFunction(CodeableConcept function) {
                super.setFunction(function);
                return this;
            }

            @Override
            public Performer setActor(Reference actor) {
                super.setActor(actor);
                return this;
            }

            @Override
            public Performer setOnBehalfOf(Reference onBehalfOf) {
                super.setOnBehalfOf(onBehalfOf);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Procedure", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "status",
        "statusReason",
        "category",
        "code",
        "subject",
        "focus",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceString",
        "occurrenceAge",
        "occurrenceRange",
        "occurrenceTiming",
        "recorded",
        "recorder",
        "reportedBoolean",
        "reportedReference",
        "performer",
        "location",
        "reason",
        "bodyStructure",
        "outcome",
        "report",
        "complication",
        "followUp",
        "note",
        "focalDevice",
        "used",
        "supportingInfo"
    })
    public static class R6 extends Procedure {
        private List<CodeableConcept> category;

        private Reference focus;

        private OffsetDateTime occurrenceDateTime;

        private Period occurrencePeriod;

        private String occurrenceString;

        private Age occurrenceAge;

        private Range occurrenceRange;

        private Timing occurrenceTiming;

        private OffsetDateTime recorded;

        private Boolean reportedBoolean;

        private Reference reportedReference;

        private List<Performer> performer;

        private List<CodeableReference> reason;

        private List<CodeableReference> bodyStructure;

        private List<CodeableReference> outcome;

        private List<CodeableReference> complication;

        private List<CodeableReference> followUp;

        private List<CodeableReference> used;

        private List<Reference> supportingInfo;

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
        public R6 setStatusReason(CodeableConcept statusReason) {
            super.setStatusReason(statusReason);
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
        public R6 setRecorder(Reference recorder) {
            super.setRecorder(recorder);
            return this;
        }

        @Override
        public R6 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R6 setReport(List<Reference> report) {
            super.setReport(report);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setFocalDevice(List<FocalDevice> focalDevice) {
            super.setFocalDevice(focalDevice);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"function", "actor", "onBehalfOf", "period"})
        public static class Performer extends Procedure.Performer {
            private Period period;

            @Override
            public Performer setFunction(CodeableConcept function) {
                super.setFunction(function);
                return this;
            }

            @Override
            public Performer setActor(Reference actor) {
                super.setActor(actor);
                return this;
            }

            @Override
            public Performer setOnBehalfOf(Reference onBehalfOf) {
                super.setOnBehalfOf(onBehalfOf);
                return this;
            }
        }
    }
}
