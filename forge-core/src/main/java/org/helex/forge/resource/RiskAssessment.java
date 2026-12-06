package org.helex.forge.resource;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RiskAssessment")
public abstract class RiskAssessment extends DomainResource {
    private List<Identifier> identifier;

    private Reference basedOn;

    private Reference parent;

    private String status;

    private CodeableConcept method;

    private CodeableConcept code;

    private Reference subject;

    private Reference encounter;

    private OffsetDateTime occurrenceDateTime;

    private Period occurrencePeriod;

    private Reference condition;

    private Reference performer;

    private List<Reference> basis;

    private String mitigation;

    private List<Annotation> note;

    public abstract List<? extends Prediction> getPrediction();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Prediction extends BackboneElement {
        private CodeableConcept outcome;

        private BigDecimal probabilityDecimal;

        private Range probabilityRange;

        private CodeableConcept qualitativeRisk;

        private BigDecimal relativeRisk;

        private Period whenPeriod;

        private Range whenRange;

        private String rationale;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RiskAssessment", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "parent",
        "status",
        "method",
        "code",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "condition",
        "performer",
        "reasonCode",
        "reasonReference",
        "basis",
        "prediction",
        "mitigation",
        "note"
    })
    public static class R4 extends RiskAssessment {
        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private List<Prediction> prediction;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setBasedOn(Reference basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R4 setParent(Reference parent) {
            super.setParent(parent);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setMethod(CodeableConcept method) {
            super.setMethod(method);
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
        public R4 setOccurrenceDateTime(OffsetDateTime occurrenceDateTime) {
            super.setOccurrenceDateTime(occurrenceDateTime);
            return this;
        }

        @Override
        public R4 setOccurrencePeriod(Period occurrencePeriod) {
            super.setOccurrencePeriod(occurrencePeriod);
            return this;
        }

        @Override
        public R4 setCondition(Reference condition) {
            super.setCondition(condition);
            return this;
        }

        @Override
        public R4 setPerformer(Reference performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R4 setBasis(List<Reference> basis) {
            super.setBasis(basis);
            return this;
        }

        @Override
        public R4 setMitigation(String mitigation) {
            super.setMitigation(mitigation);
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
            "outcome",
            "probabilityDecimal",
            "probabilityRange",
            "qualitativeRisk",
            "relativeRisk",
            "whenPeriod",
            "whenRange",
            "rationale"
        })
        public static class Prediction extends RiskAssessment.Prediction {
            @Override
            public Prediction setOutcome(CodeableConcept outcome) {
                super.setOutcome(outcome);
                return this;
            }

            @Override
            public Prediction setProbabilityDecimal(BigDecimal probabilityDecimal) {
                super.setProbabilityDecimal(probabilityDecimal);
                return this;
            }

            @Override
            public Prediction setProbabilityRange(Range probabilityRange) {
                super.setProbabilityRange(probabilityRange);
                return this;
            }

            @Override
            public Prediction setQualitativeRisk(CodeableConcept qualitativeRisk) {
                super.setQualitativeRisk(qualitativeRisk);
                return this;
            }

            @Override
            public Prediction setRelativeRisk(BigDecimal relativeRisk) {
                super.setRelativeRisk(relativeRisk);
                return this;
            }

            @Override
            public Prediction setWhenPeriod(Period whenPeriod) {
                super.setWhenPeriod(whenPeriod);
                return this;
            }

            @Override
            public Prediction setWhenRange(Range whenRange) {
                super.setWhenRange(whenRange);
                return this;
            }

            @Override
            public Prediction setRationale(String rationale) {
                super.setRationale(rationale);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RiskAssessment", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "basedOn",
        "parent",
        "status",
        "method",
        "code",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "condition",
        "performer",
        "reason",
        "basis",
        "prediction",
        "mitigation",
        "note"
    })
    public static class R5 extends RiskAssessment {
        private List<CodeableReference> reason;

        private List<Prediction> prediction;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setBasedOn(Reference basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R5 setParent(Reference parent) {
            super.setParent(parent);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setMethod(CodeableConcept method) {
            super.setMethod(method);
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
        public R5 setOccurrenceDateTime(OffsetDateTime occurrenceDateTime) {
            super.setOccurrenceDateTime(occurrenceDateTime);
            return this;
        }

        @Override
        public R5 setOccurrencePeriod(Period occurrencePeriod) {
            super.setOccurrencePeriod(occurrencePeriod);
            return this;
        }

        @Override
        public R5 setCondition(Reference condition) {
            super.setCondition(condition);
            return this;
        }

        @Override
        public R5 setPerformer(Reference performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R5 setBasis(List<Reference> basis) {
            super.setBasis(basis);
            return this;
        }

        @Override
        public R5 setMitigation(String mitigation) {
            super.setMitigation(mitigation);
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
            "outcome",
            "probabilityDecimal",
            "probabilityRange",
            "qualitativeRisk",
            "relativeRisk",
            "whenPeriod",
            "whenRange",
            "rationale"
        })
        public static class Prediction extends RiskAssessment.Prediction {
            @Override
            public Prediction setOutcome(CodeableConcept outcome) {
                super.setOutcome(outcome);
                return this;
            }

            @Override
            public Prediction setProbabilityDecimal(BigDecimal probabilityDecimal) {
                super.setProbabilityDecimal(probabilityDecimal);
                return this;
            }

            @Override
            public Prediction setProbabilityRange(Range probabilityRange) {
                super.setProbabilityRange(probabilityRange);
                return this;
            }

            @Override
            public Prediction setQualitativeRisk(CodeableConcept qualitativeRisk) {
                super.setQualitativeRisk(qualitativeRisk);
                return this;
            }

            @Override
            public Prediction setRelativeRisk(BigDecimal relativeRisk) {
                super.setRelativeRisk(relativeRisk);
                return this;
            }

            @Override
            public Prediction setWhenPeriod(Period whenPeriod) {
                super.setWhenPeriod(whenPeriod);
                return this;
            }

            @Override
            public Prediction setWhenRange(Range whenRange) {
                super.setWhenRange(whenRange);
                return this;
            }

            @Override
            public Prediction setRationale(String rationale) {
                super.setRationale(rationale);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RiskAssessment", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "parent",
        "status",
        "method",
        "code",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "condition",
        "performer",
        "reason",
        "basis",
        "prediction",
        "mitigation",
        "note"
    })
    public static class R6 extends RiskAssessment {
        private List<CodeableReference> reason;

        private List<Prediction> prediction;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setBasedOn(Reference basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R6 setParent(Reference parent) {
            super.setParent(parent);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setMethod(CodeableConcept method) {
            super.setMethod(method);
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
        public R6 setOccurrenceDateTime(OffsetDateTime occurrenceDateTime) {
            super.setOccurrenceDateTime(occurrenceDateTime);
            return this;
        }

        @Override
        public R6 setOccurrencePeriod(Period occurrencePeriod) {
            super.setOccurrencePeriod(occurrencePeriod);
            return this;
        }

        @Override
        public R6 setCondition(Reference condition) {
            super.setCondition(condition);
            return this;
        }

        @Override
        public R6 setPerformer(Reference performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R6 setBasis(List<Reference> basis) {
            super.setBasis(basis);
            return this;
        }

        @Override
        public R6 setMitigation(String mitigation) {
            super.setMitigation(mitigation);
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
            "outcome",
            "probabilityDecimal",
            "probabilityQuantity",
            "probabilityRange",
            "qualitativeRisk",
            "relativeRisk",
            "whenPeriod",
            "whenRange",
            "rationale"
        })
        public static class Prediction extends RiskAssessment.Prediction {
            private Quantity probabilityQuantity;

            @Override
            public Prediction setOutcome(CodeableConcept outcome) {
                super.setOutcome(outcome);
                return this;
            }

            @Override
            public Prediction setProbabilityDecimal(BigDecimal probabilityDecimal) {
                super.setProbabilityDecimal(probabilityDecimal);
                return this;
            }

            @Override
            public Prediction setProbabilityRange(Range probabilityRange) {
                super.setProbabilityRange(probabilityRange);
                return this;
            }

            @Override
            public Prediction setQualitativeRisk(CodeableConcept qualitativeRisk) {
                super.setQualitativeRisk(qualitativeRisk);
                return this;
            }

            @Override
            public Prediction setRelativeRisk(BigDecimal relativeRisk) {
                super.setRelativeRisk(relativeRisk);
                return this;
            }

            @Override
            public Prediction setWhenPeriod(Period whenPeriod) {
                super.setWhenPeriod(whenPeriod);
                return this;
            }

            @Override
            public Prediction setWhenRange(Range whenRange) {
                super.setWhenRange(whenRange);
                return this;
            }

            @Override
            public Prediction setRationale(String rationale) {
                super.setRationale(rationale);
                return this;
            }
        }
    }
}
