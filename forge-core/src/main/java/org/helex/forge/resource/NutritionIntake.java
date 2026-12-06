package org.helex.forge.resource;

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
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NutritionIntake")
public abstract class NutritionIntake extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private List<Reference> partOf;

    private String status;

    private List<CodeableConcept> statusReason;

    private CodeableConcept code;

    private Reference subject;

    private Reference encounter;

    private OffsetDateTime occurrenceDateTime;

    private Period occurrencePeriod;

    private OffsetDateTime recorded;

    private Boolean reportedBoolean;

    private Reference reportedReference;

    private List<Performer> performer;

    private Reference location;

    private List<Reference> derivedFrom;

    private List<CodeableReference> reason;

    private List<Annotation> note;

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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NutritionIntake", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "partOf",
        "status",
        "statusReason",
        "code",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "recorded",
        "reportedBoolean",
        "reportedReference",
        "consumedItem",
        "ingredientLabel",
        "performer",
        "location",
        "derivedFrom",
        "reason",
        "note"
    })
    public static class R5 extends NutritionIntake {
        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private List<ConsumedItem> consumedItem;

        private List<IngredientLabel> ingredientLabel;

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
        public R5 setStatusReason(List<CodeableConcept> statusReason) {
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
        public R5 setRecorded(OffsetDateTime recorded) {
            super.setRecorded(recorded);
            return this;
        }

        @Override
        public R5 setReportedBoolean(Boolean reportedBoolean) {
            super.setReportedBoolean(reportedBoolean);
            return this;
        }

        @Override
        public R5 setReportedReference(Reference reportedReference) {
            super.setReportedReference(reportedReference);
            return this;
        }

        @Override
        public R5 setPerformer(List<Performer> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R5 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R5 setDerivedFrom(List<Reference> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Override
        public R5 setReason(List<CodeableReference> reason) {
            super.setReason(reason);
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
        public static class ConsumedItem extends BackboneElement {
            private CodeableConcept type;

            private CodeableReference nutritionProduct;

            private Timing schedule;

            private Quantity amount;

            private Quantity rate;

            private Boolean notConsumed;

            private CodeableConcept notConsumedReason;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class IngredientLabel extends BackboneElement {
            private CodeableReference nutrient;

            private Quantity amount;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/NutritionIntake", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "status",
        "statusReason",
        "code",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "occurrencePeriod",
        "recorded",
        "reportedBoolean",
        "reportedReference",
        "nutritionItem",
        "performer",
        "location",
        "derivedFrom",
        "reason",
        "note"
    })
    public static class R6 extends NutritionIntake {
        private List<NutritionItem> nutritionItem;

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
        public R6 setStatusReason(List<CodeableConcept> statusReason) {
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
        public R6 setRecorded(OffsetDateTime recorded) {
            super.setRecorded(recorded);
            return this;
        }

        @Override
        public R6 setReportedBoolean(Boolean reportedBoolean) {
            super.setReportedBoolean(reportedBoolean);
            return this;
        }

        @Override
        public R6 setReportedReference(Reference reportedReference) {
            super.setReportedReference(reportedReference);
            return this;
        }

        @Override
        public R6 setPerformer(List<Performer> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R6 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R6 setDerivedFrom(List<Reference> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Override
        public R6 setReason(List<CodeableReference> reason) {
            super.setReason(reason);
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
        public static class NutritionItem extends BackboneElement {
            private CodeableConcept type;

            private CodeableReference nutritionProduct;

            private List<ConsumedItem> consumedItem;

            private List<NotConsumedItem> notConsumedItem;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ConsumedItem extends BackboneElement {
                private Timing schedule;

                private Quantity amount;

                private Quantity rateQuantity;

                private Ratio rateRatio;

                private List<TotalIntake> totalIntake;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class TotalIntake extends BackboneElement {
                    private CodeableReference nutrient;

                    private Quantity amount;

                    private Quantity energy;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class NotConsumedItem extends BackboneElement {
                private CodeableConcept reason;

                private Timing schedule;

                private Quantity amount;
            }
        }
    }
}
