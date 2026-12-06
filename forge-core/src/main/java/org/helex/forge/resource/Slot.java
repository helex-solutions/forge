package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Slot")
public abstract class Slot extends DomainResource {
    private List<Identifier> identifier;

    private List<CodeableConcept> serviceCategory;

    private List<CodeableConcept> specialty;

    private Reference schedule;

    private String status;

    private OffsetDateTime start;

    private OffsetDateTime end;

    private Boolean overbooked;

    private String comment;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Slot", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "serviceCategory",
        "serviceType",
        "specialty",
        "appointmentType",
        "schedule",
        "status",
        "start",
        "end",
        "overbooked",
        "comment"
    })
    public static class R4 extends Slot {
        private List<CodeableConcept> serviceType;

        private CodeableConcept appointmentType;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setServiceCategory(List<CodeableConcept> serviceCategory) {
            super.setServiceCategory(serviceCategory);
            return this;
        }

        @Override
        public R4 setSpecialty(List<CodeableConcept> specialty) {
            super.setSpecialty(specialty);
            return this;
        }

        @Override
        public R4 setSchedule(Reference schedule) {
            super.setSchedule(schedule);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setStart(OffsetDateTime start) {
            super.setStart(start);
            return this;
        }

        @Override
        public R4 setEnd(OffsetDateTime end) {
            super.setEnd(end);
            return this;
        }

        @Override
        public R4 setOverbooked(Boolean overbooked) {
            super.setOverbooked(overbooked);
            return this;
        }

        @Override
        public R4 setComment(String comment) {
            super.setComment(comment);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Slot", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "serviceCategory",
        "serviceType",
        "specialty",
        "appointmentType",
        "schedule",
        "status",
        "start",
        "end",
        "overbooked",
        "comment"
    })
    public static class R5 extends Slot {
        private List<CodeableReference> serviceType;

        private List<CodeableConcept> appointmentType;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setServiceCategory(List<CodeableConcept> serviceCategory) {
            super.setServiceCategory(serviceCategory);
            return this;
        }

        @Override
        public R5 setSpecialty(List<CodeableConcept> specialty) {
            super.setSpecialty(specialty);
            return this;
        }

        @Override
        public R5 setSchedule(Reference schedule) {
            super.setSchedule(schedule);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setStart(OffsetDateTime start) {
            super.setStart(start);
            return this;
        }

        @Override
        public R5 setEnd(OffsetDateTime end) {
            super.setEnd(end);
            return this;
        }

        @Override
        public R5 setOverbooked(Boolean overbooked) {
            super.setOverbooked(overbooked);
            return this;
        }

        @Override
        public R5 setComment(String comment) {
            super.setComment(comment);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Slot", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "serviceCategory",
        "serviceType",
        "specialty",
        "appointmentType",
        "schedule",
        "status",
        "start",
        "end",
        "overbooked",
        "comment"
    })
    public static class R6 extends Slot {
        private List<CodeableReference> serviceType;

        private List<CodeableConcept> appointmentType;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setServiceCategory(List<CodeableConcept> serviceCategory) {
            super.setServiceCategory(serviceCategory);
            return this;
        }

        @Override
        public R6 setSpecialty(List<CodeableConcept> specialty) {
            super.setSpecialty(specialty);
            return this;
        }

        @Override
        public R6 setSchedule(Reference schedule) {
            super.setSchedule(schedule);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setStart(OffsetDateTime start) {
            super.setStart(start);
            return this;
        }

        @Override
        public R6 setEnd(OffsetDateTime end) {
            super.setEnd(end);
            return this;
        }

        @Override
        public R6 setOverbooked(Boolean overbooked) {
            super.setOverbooked(overbooked);
            return this;
        }

        @Override
        public R6 setComment(String comment) {
            super.setComment(comment);
            return this;
        }
    }
}
