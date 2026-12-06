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
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Duration;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Encounter")
public abstract class Encounter extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private CodeableConcept priority;

    private List<CodeableConcept> type;

    private Reference subject;

    private List<Reference> episodeOfCare;

    private List<Reference> basedOn;

    private Reference partOf;

    private Reference serviceProvider;

    private List<Reference> appointment;

    private Duration length;

    private List<Reference> account;

    public abstract List<? extends Participant> getParticipant();

    public abstract List<? extends Location> getLocation();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Participant extends BackboneElement {
        private List<CodeableConcept> type;

        private Period period;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Location extends BackboneElement {
        private Reference location;

        private String status;

        private Period period;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Encounter", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "statusHistory",
        "class",
        "classHistory",
        "type",
        "serviceType",
        "priority",
        "subject",
        "episodeOfCare",
        "basedOn",
        "participant",
        "appointment",
        "period",
        "length",
        "reasonCode",
        "reasonReference",
        "diagnosis",
        "account",
        "hospitalization",
        "location",
        "serviceProvider",
        "partOf"
    })
    public static class R4 extends Encounter {
        private List<StatusHistory> statusHistory;

        @JsonProperty("class")
        private Coding class_;

        private List<ClassHistory> classHistory;

        private CodeableConcept serviceType;

        private List<Participant> participant;

        private Period period;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private List<Diagnosis> diagnosis;

        private Hospitalization hospitalization;

        private List<Location> location;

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
        public R4 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R4 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setEpisodeOfCare(List<Reference> episodeOfCare) {
            super.setEpisodeOfCare(episodeOfCare);
            return this;
        }

        @Override
        public R4 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R4 setPartOf(Reference partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R4 setServiceProvider(Reference serviceProvider) {
            super.setServiceProvider(serviceProvider);
            return this;
        }

        @Override
        public R4 setAppointment(List<Reference> appointment) {
            super.setAppointment(appointment);
            return this;
        }

        @Override
        public R4 setLength(Duration length) {
            super.setLength(length);
            return this;
        }

        @Override
        public R4 setAccount(List<Reference> account) {
            super.setAccount(account);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class StatusHistory extends BackboneElement {
            private String status;

            private Period period;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ClassHistory extends BackboneElement {
            @JsonProperty("class")
            private Coding class_;

            private Period period;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "period", "individual"})
        public static class Participant extends Encounter.Participant {
            private Reference individual;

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
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Diagnosis extends BackboneElement {
            private Reference condition;

            private CodeableConcept use;

            private Integer rank;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Hospitalization extends BackboneElement {
            private Identifier preAdmissionIdentifier;

            private Reference origin;

            private CodeableConcept admitSource;

            private CodeableConcept reAdmission;

            private List<CodeableConcept> dietPreference;

            private List<CodeableConcept> specialCourtesy;

            private List<CodeableConcept> specialArrangement;

            private Reference destination;

            private CodeableConcept dischargeDisposition;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"location", "status", "physicalType", "period"})
        public static class Location extends Encounter.Location {
            private CodeableConcept physicalType;

            @Override
            public Location setLocation(Reference location) {
                super.setLocation(location);
                return this;
            }

            @Override
            public Location setStatus(String status) {
                super.setStatus(status);
                return this;
            }

            @Override
            public Location setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Encounter", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "class",
        "priority",
        "type",
        "serviceType",
        "subject",
        "subjectStatus",
        "episodeOfCare",
        "basedOn",
        "careTeam",
        "partOf",
        "serviceProvider",
        "participant",
        "appointment",
        "virtualService",
        "actualPeriod",
        "plannedStartDate",
        "plannedEndDate",
        "length",
        "reason",
        "diagnosis",
        "account",
        "dietPreference",
        "specialArrangement",
        "specialCourtesy",
        "admission",
        "location"
    })
    public static class R5 extends Encounter {
        @JsonProperty("class")
        private List<CodeableConcept> class_;

        private List<CodeableReference> serviceType;

        private CodeableConcept subjectStatus;

        private List<Reference> careTeam;

        private List<Participant> participant;

        private List<VirtualServiceDetail> virtualService;

        private Period actualPeriod;

        private OffsetDateTime plannedStartDate;

        private OffsetDateTime plannedEndDate;

        private List<Reason> reason;

        private List<Diagnosis> diagnosis;

        private List<CodeableConcept> dietPreference;

        private List<CodeableConcept> specialArrangement;

        private List<CodeableConcept> specialCourtesy;

        private Admission admission;

        private List<Location> location;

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
        public R5 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R5 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setEpisodeOfCare(List<Reference> episodeOfCare) {
            super.setEpisodeOfCare(episodeOfCare);
            return this;
        }

        @Override
        public R5 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R5 setPartOf(Reference partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R5 setServiceProvider(Reference serviceProvider) {
            super.setServiceProvider(serviceProvider);
            return this;
        }

        @Override
        public R5 setAppointment(List<Reference> appointment) {
            super.setAppointment(appointment);
            return this;
        }

        @Override
        public R5 setLength(Duration length) {
            super.setLength(length);
            return this;
        }

        @Override
        public R5 setAccount(List<Reference> account) {
            super.setAccount(account);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "period", "actor"})
        public static class Participant extends Encounter.Participant {
            private Reference actor;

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
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Reason extends BackboneElement {
            private List<CodeableConcept> use;

            private List<CodeableReference> value;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Diagnosis extends BackboneElement {
            private List<CodeableReference> condition;

            private List<CodeableConcept> use;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Admission extends BackboneElement {
            private Identifier preAdmissionIdentifier;

            private Reference origin;

            private CodeableConcept admitSource;

            private CodeableConcept reAdmission;

            private Reference destination;

            private CodeableConcept dischargeDisposition;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"location", "status", "form", "period"})
        public static class Location extends Encounter.Location {
            private CodeableConcept form;

            @Override
            public Location setLocation(Reference location) {
                super.setLocation(location);
                return this;
            }

            @Override
            public Location setStatus(String status) {
                super.setStatus(status);
                return this;
            }

            @Override
            public Location setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Encounter", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "businessStatus",
        "class",
        "priority",
        "type",
        "serviceType",
        "subject",
        "subjectStatus",
        "episodeOfCare",
        "basedOn",
        "careTeam",
        "partOf",
        "serviceProvider",
        "participant",
        "appointment",
        "virtualService",
        "actualPeriod",
        "plannedStartDate",
        "plannedEndDate",
        "length",
        "reason",
        "diagnosis",
        "account",
        "dietPreference",
        "specialArrangement",
        "specialCourtesy",
        "admission",
        "location"
    })
    public static class R6 extends Encounter {
        private List<BusinessStatus> businessStatus;

        @JsonProperty("class")
        private List<CodeableConcept> class_;

        private List<CodeableReference> serviceType;

        private CodeableConcept subjectStatus;

        private List<Reference> careTeam;

        private List<Participant> participant;

        private List<VirtualServiceDetail> virtualService;

        private Period actualPeriod;

        private OffsetDateTime plannedStartDate;

        private OffsetDateTime plannedEndDate;

        private List<Reason> reason;

        private List<Diagnosis> diagnosis;

        private List<CodeableConcept> dietPreference;

        private List<CodeableConcept> specialArrangement;

        private List<CodeableConcept> specialCourtesy;

        private Admission admission;

        private List<Location> location;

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
        public R6 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R6 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setEpisodeOfCare(List<Reference> episodeOfCare) {
            super.setEpisodeOfCare(episodeOfCare);
            return this;
        }

        @Override
        public R6 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R6 setPartOf(Reference partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R6 setServiceProvider(Reference serviceProvider) {
            super.setServiceProvider(serviceProvider);
            return this;
        }

        @Override
        public R6 setAppointment(List<Reference> appointment) {
            super.setAppointment(appointment);
            return this;
        }

        @Override
        public R6 setLength(Duration length) {
            super.setLength(length);
            return this;
        }

        @Override
        public R6 setAccount(List<Reference> account) {
            super.setAccount(account);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class BusinessStatus extends BackboneElement {
            private CodeableConcept code;

            private CodeableConcept type;

            private OffsetDateTime effectiveDate;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "period", "actor"})
        public static class Participant extends Encounter.Participant {
            private Reference actor;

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
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Reason extends BackboneElement {
            private List<CodeableConcept> use;

            private List<CodeableReference> value;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Diagnosis extends BackboneElement {
            private List<CodeableReference> condition;

            private List<CodeableConcept> use;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Admission extends BackboneElement {
            private Identifier preAdmissionIdentifier;

            private Reference origin;

            private CodeableConcept admitSource;

            private CodeableConcept reAdmission;

            private Reference destination;

            private CodeableConcept dischargeDisposition;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"location", "status", "form", "period"})
        public static class Location extends Encounter.Location {
            private CodeableConcept form;

            @Override
            public Location setLocation(Reference location) {
                super.setLocation(location);
                return this;
            }

            @Override
            public Location setStatus(String status) {
                super.setStatus(status);
                return this;
            }

            @Override
            public Location setPeriod(Period period) {
                super.setPeriod(period);
                return this;
            }
        }
    }
}
