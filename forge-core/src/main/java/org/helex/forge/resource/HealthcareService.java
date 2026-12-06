package org.helex.forge.resource;

import java.time.LocalTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.Availability;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.ExtendedContactDetail;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/HealthcareService")
public abstract class HealthcareService extends DomainResource {
    private List<Identifier> identifier;

    private Boolean active;

    private Reference providedBy;

    private List<CodeableConcept> category;

    private List<CodeableConcept> type;

    private List<CodeableConcept> specialty;

    private List<Reference> location;

    private String name;

    private String comment;

    private String extraDetails;

    private Attachment photo;

    private List<Reference> coverageArea;

    private List<CodeableConcept> serviceProvisionCode;

    private List<CodeableConcept> program;

    private List<CodeableConcept> characteristic;

    private List<CodeableConcept> communication;

    private List<CodeableConcept> referralMethod;

    private Boolean appointmentRequired;

    private List<Reference> endpoint;

    public abstract List<? extends Eligibility> getEligibility();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Eligibility extends BackboneElement {
        private CodeableConcept code;

        private String comment;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/HealthcareService", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "active",
        "providedBy",
        "category",
        "type",
        "specialty",
        "location",
        "name",
        "comment",
        "extraDetails",
        "photo",
        "telecom",
        "coverageArea",
        "serviceProvisionCode",
        "eligibility",
        "program",
        "characteristic",
        "communication",
        "referralMethod",
        "appointmentRequired",
        "availableTime",
        "notAvailable",
        "availabilityExceptions",
        "endpoint"
    })
    public static class R4 extends HealthcareService {
        private List<ContactPoint> telecom;

        private List<Eligibility> eligibility;

        private List<AvailableTime> availableTime;

        private List<NotAvailable> notAvailable;

        private String availabilityExceptions;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R4 setProvidedBy(Reference providedBy) {
            super.setProvidedBy(providedBy);
            return this;
        }

        @Override
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setSpecialty(List<CodeableConcept> specialty) {
            super.setSpecialty(specialty);
            return this;
        }

        @Override
        public R4 setLocation(List<Reference> location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setComment(String comment) {
            super.setComment(comment);
            return this;
        }

        @Override
        public R4 setExtraDetails(String extraDetails) {
            super.setExtraDetails(extraDetails);
            return this;
        }

        @Override
        public R4 setPhoto(Attachment photo) {
            super.setPhoto(photo);
            return this;
        }

        @Override
        public R4 setCoverageArea(List<Reference> coverageArea) {
            super.setCoverageArea(coverageArea);
            return this;
        }

        @Override
        public R4 setServiceProvisionCode(List<CodeableConcept> serviceProvisionCode) {
            super.setServiceProvisionCode(serviceProvisionCode);
            return this;
        }

        @Override
        public R4 setProgram(List<CodeableConcept> program) {
            super.setProgram(program);
            return this;
        }

        @Override
        public R4 setCharacteristic(List<CodeableConcept> characteristic) {
            super.setCharacteristic(characteristic);
            return this;
        }

        @Override
        public R4 setCommunication(List<CodeableConcept> communication) {
            super.setCommunication(communication);
            return this;
        }

        @Override
        public R4 setReferralMethod(List<CodeableConcept> referralMethod) {
            super.setReferralMethod(referralMethod);
            return this;
        }

        @Override
        public R4 setAppointmentRequired(Boolean appointmentRequired) {
            super.setAppointmentRequired(appointmentRequired);
            return this;
        }

        @Override
        public R4 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "comment"})
        public static class Eligibility extends HealthcareService.Eligibility {
            @Override
            public Eligibility setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Eligibility setComment(String comment) {
                super.setComment(comment);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class AvailableTime extends BackboneElement {
            private List<String> daysOfWeek;

            private Boolean allDay;

            private LocalTime availableStartTime;

            private LocalTime availableEndTime;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class NotAvailable extends BackboneElement {
            private String description;

            private Period during;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/HealthcareService", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "active",
        "providedBy",
        "offeredIn",
        "category",
        "type",
        "specialty",
        "location",
        "name",
        "comment",
        "extraDetails",
        "photo",
        "contact",
        "coverageArea",
        "serviceProvisionCode",
        "eligibility",
        "program",
        "characteristic",
        "communication",
        "referralMethod",
        "appointmentRequired",
        "availability",
        "endpoint"
    })
    public static class R5 extends HealthcareService {
        private List<Reference> offeredIn;

        private List<ExtendedContactDetail> contact;

        private List<Eligibility> eligibility;

        private List<Availability> availability;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R5 setProvidedBy(Reference providedBy) {
            super.setProvidedBy(providedBy);
            return this;
        }

        @Override
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setSpecialty(List<CodeableConcept> specialty) {
            super.setSpecialty(specialty);
            return this;
        }

        @Override
        public R5 setLocation(List<Reference> location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setComment(String comment) {
            super.setComment(comment);
            return this;
        }

        @Override
        public R5 setExtraDetails(String extraDetails) {
            super.setExtraDetails(extraDetails);
            return this;
        }

        @Override
        public R5 setPhoto(Attachment photo) {
            super.setPhoto(photo);
            return this;
        }

        @Override
        public R5 setCoverageArea(List<Reference> coverageArea) {
            super.setCoverageArea(coverageArea);
            return this;
        }

        @Override
        public R5 setServiceProvisionCode(List<CodeableConcept> serviceProvisionCode) {
            super.setServiceProvisionCode(serviceProvisionCode);
            return this;
        }

        @Override
        public R5 setProgram(List<CodeableConcept> program) {
            super.setProgram(program);
            return this;
        }

        @Override
        public R5 setCharacteristic(List<CodeableConcept> characteristic) {
            super.setCharacteristic(characteristic);
            return this;
        }

        @Override
        public R5 setCommunication(List<CodeableConcept> communication) {
            super.setCommunication(communication);
            return this;
        }

        @Override
        public R5 setReferralMethod(List<CodeableConcept> referralMethod) {
            super.setReferralMethod(referralMethod);
            return this;
        }

        @Override
        public R5 setAppointmentRequired(Boolean appointmentRequired) {
            super.setAppointmentRequired(appointmentRequired);
            return this;
        }

        @Override
        public R5 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "comment"})
        public static class Eligibility extends HealthcareService.Eligibility {
            @Override
            public Eligibility setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Eligibility setComment(String comment) {
                super.setComment(comment);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/HealthcareService", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "active",
        "providedBy",
        "offeredIn",
        "category",
        "type",
        "specialty",
        "location",
        "name",
        "comment",
        "extraDetails",
        "photo",
        "contact",
        "coverageArea",
        "serviceProvisionCode",
        "eligibility",
        "program",
        "characteristic",
        "communication",
        "referralMethod",
        "referralRequired",
        "appointmentRequired",
        "availability",
        "endpoint"
    })
    public static class R6 extends HealthcareService {
        private List<Reference> offeredIn;

        private List<ExtendedContactDetail> contact;

        private List<Eligibility> eligibility;

        private Boolean referralRequired;

        private Availability availability;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R6 setProvidedBy(Reference providedBy) {
            super.setProvidedBy(providedBy);
            return this;
        }

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setSpecialty(List<CodeableConcept> specialty) {
            super.setSpecialty(specialty);
            return this;
        }

        @Override
        public R6 setLocation(List<Reference> location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setComment(String comment) {
            super.setComment(comment);
            return this;
        }

        @Override
        public R6 setExtraDetails(String extraDetails) {
            super.setExtraDetails(extraDetails);
            return this;
        }

        @Override
        public R6 setPhoto(Attachment photo) {
            super.setPhoto(photo);
            return this;
        }

        @Override
        public R6 setCoverageArea(List<Reference> coverageArea) {
            super.setCoverageArea(coverageArea);
            return this;
        }

        @Override
        public R6 setServiceProvisionCode(List<CodeableConcept> serviceProvisionCode) {
            super.setServiceProvisionCode(serviceProvisionCode);
            return this;
        }

        @Override
        public R6 setProgram(List<CodeableConcept> program) {
            super.setProgram(program);
            return this;
        }

        @Override
        public R6 setCharacteristic(List<CodeableConcept> characteristic) {
            super.setCharacteristic(characteristic);
            return this;
        }

        @Override
        public R6 setCommunication(List<CodeableConcept> communication) {
            super.setCommunication(communication);
            return this;
        }

        @Override
        public R6 setReferralMethod(List<CodeableConcept> referralMethod) {
            super.setReferralMethod(referralMethod);
            return this;
        }

        @Override
        public R6 setAppointmentRequired(Boolean appointmentRequired) {
            super.setAppointmentRequired(appointmentRequired);
            return this;
        }

        @Override
        public R6 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "code",
            "valueCodeableConcept",
            "valueBoolean",
            "valueQuantity",
            "valueRange",
            "valueReference",
            "comment",
            "period"
        })
        public static class Eligibility extends HealthcareService.Eligibility {
            private CodeableConcept valueCodeableConcept;

            private Boolean valueBoolean;

            private Quantity valueQuantity;

            private Range valueRange;

            private Reference valueReference;

            private Period period;

            @Override
            public Eligibility setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Eligibility setComment(String comment) {
                super.setComment(comment);
                return this;
            }
        }
    }
}
