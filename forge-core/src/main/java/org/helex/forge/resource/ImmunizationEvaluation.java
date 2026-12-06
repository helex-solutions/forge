package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImmunizationEvaluation")
public abstract class ImmunizationEvaluation extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private Reference patient;

    private OffsetDateTime date;

    private Reference authority;

    private CodeableConcept targetDisease;

    private Reference immunizationEvent;

    private CodeableConcept doseStatus;

    private List<CodeableConcept> doseStatusReason;

    private String description;

    private String series;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImmunizationEvaluation", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "patient",
        "date",
        "authority",
        "targetDisease",
        "immunizationEvent",
        "doseStatus",
        "doseStatusReason",
        "description",
        "series",
        "doseNumberPositiveInt",
        "doseNumberString",
        "seriesDosesPositiveInt",
        "seriesDosesString"
    })
    public static class R4 extends ImmunizationEvaluation {
        private Integer doseNumberPositiveInt;

        private String doseNumberString;

        private Integer seriesDosesPositiveInt;

        private String seriesDosesString;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R4 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R4 setAuthority(Reference authority) {
            super.setAuthority(authority);
            return this;
        }

        @Override
        public R4 setTargetDisease(CodeableConcept targetDisease) {
            super.setTargetDisease(targetDisease);
            return this;
        }

        @Override
        public R4 setImmunizationEvent(Reference immunizationEvent) {
            super.setImmunizationEvent(immunizationEvent);
            return this;
        }

        @Override
        public R4 setDoseStatus(CodeableConcept doseStatus) {
            super.setDoseStatus(doseStatus);
            return this;
        }

        @Override
        public R4 setDoseStatusReason(List<CodeableConcept> doseStatusReason) {
            super.setDoseStatusReason(doseStatusReason);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setSeries(String series) {
            super.setSeries(series);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImmunizationEvaluation", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "patient",
        "date",
        "authority",
        "targetDisease",
        "immunizationEvent",
        "doseStatus",
        "doseStatusReason",
        "description",
        "series",
        "doseNumber",
        "seriesDoses"
    })
    public static class R5 extends ImmunizationEvaluation {
        private String doseNumber;

        private String seriesDoses;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R5 setAuthority(Reference authority) {
            super.setAuthority(authority);
            return this;
        }

        @Override
        public R5 setTargetDisease(CodeableConcept targetDisease) {
            super.setTargetDisease(targetDisease);
            return this;
        }

        @Override
        public R5 setImmunizationEvent(Reference immunizationEvent) {
            super.setImmunizationEvent(immunizationEvent);
            return this;
        }

        @Override
        public R5 setDoseStatus(CodeableConcept doseStatus) {
            super.setDoseStatus(doseStatus);
            return this;
        }

        @Override
        public R5 setDoseStatusReason(List<CodeableConcept> doseStatusReason) {
            super.setDoseStatusReason(doseStatusReason);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setSeries(String series) {
            super.setSeries(series);
            return this;
        }
    }
}
