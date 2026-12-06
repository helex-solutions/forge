package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EncounterHistory")
public abstract class EncounterHistory extends DomainResource {
    private Reference encounter;

    private List<Identifier> identifier;

    private String status;

    @JsonProperty("class")
    private CodeableConcept class_;

    private List<CodeableConcept> type;

    private List<CodeableReference> serviceType;

    private Reference subject;

    private CodeableConcept subjectStatus;

    private Period actualPeriod;

    private OffsetDateTime plannedStartDate;

    private OffsetDateTime plannedEndDate;

    private Duration length;

    private List<Location> location;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Location extends BackboneElement {
        private Reference location;

        private CodeableConcept form;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EncounterHistory", fhirVersion = "5.0.0")
    @ElementOrder({
        "encounter",
        "identifier",
        "status",
        "class",
        "type",
        "serviceType",
        "subject",
        "subjectStatus",
        "actualPeriod",
        "plannedStartDate",
        "plannedEndDate",
        "length",
        "location"
    })
    public static class R5 extends EncounterHistory {
        @Override
        public R5 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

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
        public R5 setClass_(CodeableConcept class_) {
            super.setClass_(class_);
            return this;
        }

        @Override
        public R5 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setServiceType(List<CodeableReference> serviceType) {
            super.setServiceType(serviceType);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setSubjectStatus(CodeableConcept subjectStatus) {
            super.setSubjectStatus(subjectStatus);
            return this;
        }

        @Override
        public R5 setActualPeriod(Period actualPeriod) {
            super.setActualPeriod(actualPeriod);
            return this;
        }

        @Override
        public R5 setPlannedStartDate(OffsetDateTime plannedStartDate) {
            super.setPlannedStartDate(plannedStartDate);
            return this;
        }

        @Override
        public R5 setPlannedEndDate(OffsetDateTime plannedEndDate) {
            super.setPlannedEndDate(plannedEndDate);
            return this;
        }

        @Override
        public R5 setLength(Duration length) {
            super.setLength(length);
            return this;
        }

        @Override
        public R5 setLocation(List<Location> location) {
            super.setLocation(location);
            return this;
        }
    }
}
