package org.helex.forge.resource;

import java.time.LocalDate;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AppointmentResponse")
public abstract class AppointmentResponse extends DomainResource {
    private List<Identifier> identifier;

    private Reference appointment;

    private OffsetDateTime start;

    private OffsetDateTime end;

    private List<CodeableConcept> participantType;

    private Reference actor;

    private String participantStatus;

    private String comment;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AppointmentResponse", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "appointment",
        "start",
        "end",
        "participantType",
        "actor",
        "participantStatus",
        "comment"
    })
    public static class R4 extends AppointmentResponse {
        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setAppointment(Reference appointment) {
            super.setAppointment(appointment);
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
        public R4 setParticipantType(List<CodeableConcept> participantType) {
            super.setParticipantType(participantType);
            return this;
        }

        @Override
        public R4 setActor(Reference actor) {
            super.setActor(actor);
            return this;
        }

        @Override
        public R4 setParticipantStatus(String participantStatus) {
            super.setParticipantStatus(participantStatus);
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AppointmentResponse", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "appointment",
        "proposedNewTime",
        "start",
        "end",
        "participantType",
        "actor",
        "participantStatus",
        "comment",
        "recurring",
        "occurrenceDate",
        "recurrenceId"
    })
    public static class R5 extends AppointmentResponse {
        private Boolean proposedNewTime;

        private Boolean recurring;

        private LocalDate occurrenceDate;

        private Integer recurrenceId;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setAppointment(Reference appointment) {
            super.setAppointment(appointment);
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
        public R5 setParticipantType(List<CodeableConcept> participantType) {
            super.setParticipantType(participantType);
            return this;
        }

        @Override
        public R5 setActor(Reference actor) {
            super.setActor(actor);
            return this;
        }

        @Override
        public R5 setParticipantStatus(String participantStatus) {
            super.setParticipantStatus(participantStatus);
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/AppointmentResponse", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "appointment",
        "proposedNewTime",
        "start",
        "end",
        "participantType",
        "actor",
        "participantStatus",
        "comment",
        "recurring",
        "occurrenceDate",
        "recurrenceId"
    })
    public static class R6 extends AppointmentResponse {
        private Boolean proposedNewTime;

        private Boolean recurring;

        private LocalDate occurrenceDate;

        private Integer recurrenceId;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setAppointment(Reference appointment) {
            super.setAppointment(appointment);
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
        public R6 setParticipantType(List<CodeableConcept> participantType) {
            super.setParticipantType(participantType);
            return this;
        }

        @Override
        public R6 setActor(Reference actor) {
            super.setActor(actor);
            return this;
        }

        @Override
        public R6 setParticipantStatus(String participantStatus) {
            super.setParticipantStatus(participantStatus);
            return this;
        }

        @Override
        public R6 setComment(String comment) {
            super.setComment(comment);
            return this;
        }
    }
}
