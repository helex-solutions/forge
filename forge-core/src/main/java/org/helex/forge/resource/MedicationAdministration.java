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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationAdministration")
public abstract class MedicationAdministration extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> partOf;

    private String status;

    private List<CodeableConcept> statusReason;

    private Reference subject;

    private List<Reference> supportingInformation;

    private Reference request;

    private List<Annotation> note;

    private Dosage dosage;

    private List<Reference> eventHistory;

    public abstract List<? extends Performer> getPerformer();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Dosage extends BackboneElement {
        private String text;

        private CodeableConcept site;

        private CodeableConcept route;

        private CodeableConcept method;

        private Quantity dose;

        private Ratio rateRatio;

        private Quantity rateQuantity;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Performer extends BackboneElement {
        private CodeableConcept function;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationAdministration", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "instantiates",
        "partOf",
        "status",
        "statusReason",
        "category",
        "medicationCodeableConcept",
        "medicationReference",
        "subject",
        "context",
        "supportingInformation",
        "effectiveDateTime",
        "effectivePeriod",
        "performer",
        "reasonCode",
        "reasonReference",
        "request",
        "device",
        "note",
        "dosage",
        "eventHistory"
    })
    public static class R4 extends MedicationAdministration {
        private List<String> instantiates;

        private CodeableConcept category;

        private CodeableConcept medicationCodeableConcept;

        private Reference medicationReference;

        private Reference context;

        private OffsetDateTime effectiveDateTime;

        private Period effectivePeriod;

        private List<Performer> performer;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private List<Reference> device;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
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
        public R4 setStatusReason(List<CodeableConcept> statusReason) {
            super.setStatusReason(statusReason);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
            return this;
        }

        @Override
        public R4 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setDosage(Dosage dosage) {
            super.setDosage(dosage);
            return this;
        }

        @Override
        public R4 setEventHistory(List<Reference> eventHistory) {
            super.setEventHistory(eventHistory);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"function", "actor"})
        public static class Performer extends MedicationAdministration.Performer {
            private Reference actor;

            @Override
            public Performer setFunction(CodeableConcept function) {
                super.setFunction(function);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationAdministration", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "status",
        "statusReason",
        "category",
        "medication",
        "subject",
        "encounter",
        "supportingInformation",
        "occurenceDateTime",
        "occurencePeriod",
        "occurenceTiming",
        "recorded",
        "isSubPotent",
        "subPotentReason",
        "performer",
        "reason",
        "request",
        "device",
        "note",
        "dosage",
        "eventHistory"
    })
    public static class R5 extends MedicationAdministration {
        private List<Reference> basedOn;

        private List<CodeableConcept> category;

        private CodeableReference medication;

        private Reference encounter;

        private OffsetDateTime occurenceDateTime;

        private Period occurencePeriod;

        private Timing occurenceTiming;

        private OffsetDateTime recorded;

        private Boolean isSubPotent;

        private List<CodeableConcept> subPotentReason;

        private List<Performer> performer;

        private List<CodeableReference> reason;

        private List<CodeableReference> device;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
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
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
            return this;
        }

        @Override
        public R5 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setDosage(Dosage dosage) {
            super.setDosage(dosage);
            return this;
        }

        @Override
        public R5 setEventHistory(List<Reference> eventHistory) {
            super.setEventHistory(eventHistory);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"function", "actor"})
        public static class Performer extends MedicationAdministration.Performer {
            private CodeableReference actor;

            @Override
            public Performer setFunction(CodeableConcept function) {
                super.setFunction(function);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(
            url = "http://hl7.org/fhir/StructureDefinition/MedicationAdministration",
            fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "status",
        "statusReason",
        "category",
        "medication",
        "subject",
        "encounter",
        "supportingInformation",
        "occurrenceDateTime",
        "occurrencePeriod",
        "occurrenceTiming",
        "recorded",
        "isSubPotent",
        "subPotentReason",
        "performer",
        "reason",
        "request",
        "device",
        "note",
        "dosage",
        "eventHistory"
    })
    public static class R6 extends MedicationAdministration {
        private List<Reference> basedOn;

        private List<CodeableConcept> category;

        private CodeableReference medication;

        private Reference encounter;

        private OffsetDateTime occurrenceDateTime;

        private Period occurrencePeriod;

        private Timing occurrenceTiming;

        private OffsetDateTime recorded;

        private Boolean isSubPotent;

        private List<CodeableConcept> subPotentReason;

        private List<Performer> performer;

        private List<CodeableReference> reason;

        private List<CodeableReference> device;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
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
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
            return this;
        }

        @Override
        public R6 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setDosage(Dosage dosage) {
            super.setDosage(dosage);
            return this;
        }

        @Override
        public R6 setEventHistory(List<Reference> eventHistory) {
            super.setEventHistory(eventHistory);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"function", "actor"})
        public static class Performer extends MedicationAdministration.Performer {
            private CodeableReference actor;

            @Override
            public Performer setFunction(CodeableConcept function) {
                super.setFunction(function);
                return this;
            }
        }
    }
}
