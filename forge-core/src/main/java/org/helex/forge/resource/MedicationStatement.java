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
import org.helex.forge.datatype.Dosage;
import org.helex.forge.datatype.DosageDetails;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationStatement")
public abstract class MedicationStatement extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> partOf;

    private String status;

    private Reference subject;

    private OffsetDateTime effectiveDateTime;

    private Period effectivePeriod;

    private OffsetDateTime dateAsserted;

    private List<Reference> derivedFrom;

    private List<Annotation> note;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationStatement", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "status",
        "statusReason",
        "category",
        "medicationCodeableConcept",
        "medicationReference",
        "subject",
        "context",
        "effectiveDateTime",
        "effectivePeriod",
        "dateAsserted",
        "informationSource",
        "derivedFrom",
        "reasonCode",
        "reasonReference",
        "note",
        "dosage"
    })
    public static class R4 extends MedicationStatement {
        private List<Reference> basedOn;

        private List<CodeableConcept> statusReason;

        private CodeableConcept category;

        private CodeableConcept medicationCodeableConcept;

        private Reference medicationReference;

        private Reference context;

        private Reference informationSource;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private List<Dosage.R4> dosage;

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
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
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
        public R4 setDateAsserted(OffsetDateTime dateAsserted) {
            super.setDateAsserted(dateAsserted);
            return this;
        }

        @Override
        public R4 setDerivedFrom(List<Reference> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationStatement", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "partOf",
        "status",
        "category",
        "medication",
        "subject",
        "encounter",
        "effectiveDateTime",
        "effectivePeriod",
        "effectiveTiming",
        "dateAsserted",
        "informationSource",
        "derivedFrom",
        "reason",
        "note",
        "relatedClinicalInformation",
        "renderedDosageInstruction",
        "dosage",
        "adherence"
    })
    public static class R5 extends MedicationStatement {
        private List<CodeableConcept> category;

        private CodeableReference medication;

        private Reference encounter;

        private Timing effectiveTiming;

        private List<Reference> informationSource;

        private List<CodeableReference> reason;

        private List<Reference> relatedClinicalInformation;

        private String renderedDosageInstruction;

        private List<Dosage> dosage;

        private Adherence adherence;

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
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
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
        public R5 setDateAsserted(OffsetDateTime dateAsserted) {
            super.setDateAsserted(dateAsserted);
            return this;
        }

        @Override
        public R5 setDerivedFrom(List<Reference> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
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
        public static class Adherence extends BackboneElement {
            private CodeableConcept code;

            private CodeableConcept reason;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationStatement", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "partOf",
        "status",
        "category",
        "medication",
        "subject",
        "encounter",
        "effectiveDateTime",
        "effectivePeriod",
        "effectiveTiming",
        "dateAsserted",
        "author",
        "informationSource",
        "derivedFrom",
        "reason",
        "note",
        "relatedClinicalInformation",
        "dosage",
        "adherence"
    })
    public static class R6 extends MedicationStatement {
        private List<CodeableConcept> category;

        private CodeableReference medication;

        private Reference encounter;

        private Timing effectiveTiming;

        private Reference author;

        private List<Reference> informationSource;

        private List<CodeableReference> reason;

        private List<Reference> relatedClinicalInformation;

        private DosageDetails dosage;

        private Adherence adherence;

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
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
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
        public R6 setDateAsserted(OffsetDateTime dateAsserted) {
            super.setDateAsserted(dateAsserted);
            return this;
        }

        @Override
        public R6 setDerivedFrom(List<Reference> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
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
        public static class Adherence extends BackboneElement {
            private CodeableConcept code;

            private CodeableConcept reason;
        }
    }
}
