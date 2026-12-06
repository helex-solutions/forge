package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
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
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.VirtualServiceDetail;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Appointment")
public abstract class Appointment extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private List<CodeableConcept> serviceCategory;

    private List<CodeableConcept> specialty;

    private CodeableConcept appointmentType;

    private String description;

    private List<Reference> supportingInformation;

    private OffsetDateTime start;

    private OffsetDateTime end;

    private Integer minutesDuration;

    private List<Period> requestedPeriod;

    private List<Reference> slot;

    private OffsetDateTime created;

    private List<Reference> basedOn;

    public abstract List<? extends Participant> getParticipant();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Participant extends BackboneElement {
        private List<CodeableConcept> type;

        private Period period;

        private Reference actor;

        private String status;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Appointment", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "cancelationReason",
        "serviceCategory",
        "serviceType",
        "specialty",
        "appointmentType",
        "reasonCode",
        "reasonReference",
        "priority",
        "description",
        "supportingInformation",
        "start",
        "end",
        "minutesDuration",
        "slot",
        "created",
        "comment",
        "patientInstruction",
        "basedOn",
        "participant",
        "requestedPeriod"
    })
    public static class R4 extends Appointment {
        private CodeableConcept cancelationReason;

        private List<CodeableConcept> serviceType;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private Integer priority;

        private String comment;

        private String patientInstruction;

        private List<Participant> participant;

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
        public R4 setAppointmentType(CodeableConcept appointmentType) {
            super.setAppointmentType(appointmentType);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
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
        public R4 setMinutesDuration(Integer minutesDuration) {
            super.setMinutesDuration(minutesDuration);
            return this;
        }

        @Override
        public R4 setRequestedPeriod(List<Period> requestedPeriod) {
            super.setRequestedPeriod(requestedPeriod);
            return this;
        }

        @Override
        public R4 setSlot(List<Reference> slot) {
            super.setSlot(slot);
            return this;
        }

        @Override
        public R4 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R4 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "actor", "required", "status", "period"})
        public static class Participant extends Appointment.Participant {
            private String required;

            @Override
            public Participant setType(List<CodeableConcept> type) {
                super.setType(type);
                return this;
            }

            @Override
            public Participant setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }

            @Override
            public Participant setActor(Reference actor) {
                super.setActor(actor);
                return this;
            }

            @Override
            public Participant setStatus(String status) {
                super.setStatus(status);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Appointment", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "cancellationReason",
        "class",
        "serviceCategory",
        "serviceType",
        "specialty",
        "appointmentType",
        "reason",
        "priority",
        "description",
        "replaces",
        "virtualService",
        "supportingInformation",
        "previousAppointment",
        "originatingAppointment",
        "start",
        "end",
        "minutesDuration",
        "requestedPeriod",
        "slot",
        "account",
        "created",
        "cancellationDate",
        "note",
        "patientInstruction",
        "basedOn",
        "subject",
        "participant",
        "recurrenceId",
        "occurrenceChanged",
        "recurrenceTemplate"
    })
    public static class R5 extends Appointment {
        private CodeableConcept cancellationReason;

        @JsonProperty("class")
        private List<CodeableConcept> class_;

        private List<CodeableReference> serviceType;

        private List<CodeableReference> reason;

        private CodeableConcept priority;

        private List<Reference> replaces;

        private List<VirtualServiceDetail> virtualService;

        private Reference previousAppointment;

        private Reference originatingAppointment;

        private List<Reference> account;

        private OffsetDateTime cancellationDate;

        private List<Annotation> note;

        private List<CodeableReference> patientInstruction;

        private Reference subject;

        private List<Participant> participant;

        private Integer recurrenceId;

        private Boolean occurrenceChanged;

        private List<RecurrenceTemplate> recurrenceTemplate;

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
        public R5 setAppointmentType(CodeableConcept appointmentType) {
            super.setAppointmentType(appointmentType);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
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
        public R5 setMinutesDuration(Integer minutesDuration) {
            super.setMinutesDuration(minutesDuration);
            return this;
        }

        @Override
        public R5 setRequestedPeriod(List<Period> requestedPeriod) {
            super.setRequestedPeriod(requestedPeriod);
            return this;
        }

        @Override
        public R5 setSlot(List<Reference> slot) {
            super.setSlot(slot);
            return this;
        }

        @Override
        public R5 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R5 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "period", "actor", "required", "status"})
        public static class Participant extends Appointment.Participant {
            private Boolean required;

            @Override
            public Participant setType(List<CodeableConcept> type) {
                super.setType(type);
                return this;
            }

            @Override
            public Participant setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }

            @Override
            public Participant setActor(Reference actor) {
                super.setActor(actor);
                return this;
            }

            @Override
            public Participant setStatus(String status) {
                super.setStatus(status);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class RecurrenceTemplate extends BackboneElement {
            private CodeableConcept timezone;

            private CodeableConcept recurrenceType;

            private LocalDate lastOccurrenceDate;

            private Integer occurrenceCount;

            private List<LocalDate> occurrenceDate;

            private WeeklyTemplate weeklyTemplate;

            private MonthlyTemplate monthlyTemplate;

            private YearlyTemplate yearlyTemplate;

            private List<LocalDate> excludingDate;

            private List<Integer> excludingRecurrenceId;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class WeeklyTemplate extends BackboneElement {
                private Boolean monday;

                private Boolean tuesday;

                private Boolean wednesday;

                private Boolean thursday;

                private Boolean friday;

                private Boolean saturday;

                private Boolean sunday;

                private Integer weekInterval;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class MonthlyTemplate extends BackboneElement {
                private Integer dayOfMonth;

                private Coding nthWeekOfMonth;

                private Coding dayOfWeek;

                private Integer monthInterval;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class YearlyTemplate extends BackboneElement {
                private Integer yearInterval;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Appointment", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "cancellationReason",
        "class",
        "serviceCategory",
        "serviceType",
        "specialty",
        "appointmentType",
        "reason",
        "priority",
        "description",
        "replaces",
        "virtualService",
        "supportingInformation",
        "previousAppointment",
        "originatingAppointment",
        "start",
        "end",
        "minutesDuration",
        "requestedPeriod",
        "slot",
        "account",
        "created",
        "cancellationDate",
        "note",
        "patientInstruction",
        "basedOn",
        "subject",
        "participant",
        "recurrenceId",
        "occurrenceChanged",
        "recurrenceTemplate"
    })
    public static class R6 extends Appointment {
        private CodeableConcept cancellationReason;

        @JsonProperty("class")
        private List<CodeableConcept> class_;

        private List<CodeableReference> serviceType;

        private List<CodeableReference> reason;

        private CodeableConcept priority;

        private List<Reference> replaces;

        private List<VirtualServiceDetail> virtualService;

        private Reference previousAppointment;

        private Reference originatingAppointment;

        private List<Reference> account;

        private OffsetDateTime cancellationDate;

        private List<Annotation> note;

        private List<CodeableReference> patientInstruction;

        private Reference subject;

        private List<Participant> participant;

        private Integer recurrenceId;

        private Boolean occurrenceChanged;

        private List<RecurrenceTemplate> recurrenceTemplate;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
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
        public R6 setAppointmentType(CodeableConcept appointmentType) {
            super.setAppointmentType(appointmentType);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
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
        public R6 setMinutesDuration(Integer minutesDuration) {
            super.setMinutesDuration(minutesDuration);
            return this;
        }

        @Override
        public R6 setRequestedPeriod(List<Period> requestedPeriod) {
            super.setRequestedPeriod(requestedPeriod);
            return this;
        }

        @Override
        public R6 setSlot(List<Reference> slot) {
            super.setSlot(slot);
            return this;
        }

        @Override
        public R6 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R6 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "period", "actor", "required", "status"})
        public static class Participant extends Appointment.Participant {
            private Boolean required;

            @Override
            public Participant setType(List<CodeableConcept> type) {
                super.setType(type);
                return this;
            }

            @Override
            public Participant setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }

            @Override
            public Participant setActor(Reference actor) {
                super.setActor(actor);
                return this;
            }

            @Override
            public Participant setStatus(String status) {
                super.setStatus(status);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class RecurrenceTemplate extends BackboneElement {
            private CodeableConcept timezone;

            private CodeableConcept recurrenceType;

            private LocalDate lastOccurrenceDate;

            private Integer occurrenceCount;

            private List<LocalDate> occurrenceDate;

            private WeeklyTemplate weeklyTemplate;

            private MonthlyTemplate monthlyTemplate;

            private YearlyTemplate yearlyTemplate;

            private List<LocalDate> excludingDate;

            private List<Integer> excludingRecurrenceId;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class WeeklyTemplate extends BackboneElement {
                private List<String> daysOfWeek;

                private Integer weekInterval;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class MonthlyTemplate extends BackboneElement {
                private Integer dayOfMonth;

                private String nthWeekOfMonth;

                private String dayOfWeek;

                private Integer monthInterval;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class YearlyTemplate extends BackboneElement {
                private Integer yearInterval;
            }
        }
    }
}
