package org.helex.forge.resource;

import java.time.LocalTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Availability;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.ExtendedContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR PractitionerRole — a specific set of roles, locations, specialties, and services that a
 * practitioner may perform at an organization for a period of time.
 *
 * <p>See https://hl7.org/fhir/practitionerrole.html.
 *
 * <p>R5-shaped: R4's {@code availableTime} / {@code notAvailable} / {@code availabilityExceptions}
 * are R5's {@link Availability} in {@code availability}, and R4's {@code telecom} is R5's
 * {@link ExtendedContactDetail} in {@code contact}. {@code telecom} is kept for the callers that
 * set it; R5 has no such element, so a resource meant for R5 carries its contact points in
 * {@code contact} instead.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PractitionerRole")
public abstract class PractitionerRole extends DomainResource {

    /** Business identifiers that are specific to a role/location. */
    private List<Identifier> identifier;

    /** Whether this practitioner role record is in active use. */
    private Boolean active;

    /** The period during which the practitioner is authorized to perform in these role(s). */
    private Period period;

    /** Practitioner that is able to provide the defined services for the organization. */
    private Reference practitioner;

    /** Organization where the role is available. */
    private Reference organization;

    /** Roles the practitioner may perform. */
    private List<CodeableConcept> code;

    /** Specific specialty of the practitioner. */
    private List<CodeableConcept> specialty;

    /** The location(s) at which this practitioner provides care. */
    private List<Reference> location;

    /** The list of healthcare services this worker provides for the role's organization / location(s). */
    private List<Reference> healthcareService;

    /** Technical endpoints providing access to services operated for the practitioner role. */
    private List<Reference> endpoint;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PractitionerRole", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "active",
        "period",
        "practitioner",
        "organization",
        "code",
        "specialty",
        "location",
        "healthcareService",
        "telecom",
        "availableTime",
        "notAvailable",
        "availabilityExceptions",
        "endpoint"
    })
    public static class R4 extends PractitionerRole {
        private List<ContactPoint> telecom;

        private List<AvailableTime> availableTime;

        private List<NotAvailable> notAvailable;

        private String availabilityExceptions;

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
        public R4 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R4 setPractitioner(Reference practitioner) {
            super.setPractitioner(practitioner);
            return this;
        }

        @Override
        public R4 setOrganization(Reference organization) {
            super.setOrganization(organization);
            return this;
        }

        @Override
        public R4 setCode(List<CodeableConcept> code) {
            super.setCode(code);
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
        public R4 setHealthcareService(List<Reference> healthcareService) {
            super.setHealthcareService(healthcareService);
            return this;
        }

        @Override
        public R4 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PractitionerRole", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "active",
        "period",
        "practitioner",
        "organization",
        "code",
        "specialty",
        "location",
        "healthcareService",
        "contact",
        "characteristic",
        "communication",
        "availability",
        "endpoint"
    })
    public static class R5 extends PractitionerRole {

        /** Official contact details relating to this practitioner role (R5). */
        private List<ExtendedContactDetail> contact;

        /** Collection of characteristics (attributes). */
        private List<CodeableConcept> characteristic;

        /** A language the practitioner can use in patient communication. */
        private List<CodeableConcept> communication;

        /** Times the practitioner is available at this location and/or healthcare service. */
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
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R5 setPractitioner(Reference practitioner) {
            super.setPractitioner(practitioner);
            return this;
        }

        @Override
        public R5 setOrganization(Reference organization) {
            super.setOrganization(organization);
            return this;
        }

        @Override
        public R5 setCode(List<CodeableConcept> code) {
            super.setCode(code);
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
        public R5 setHealthcareService(List<Reference> healthcareService) {
            super.setHealthcareService(healthcareService);
            return this;
        }

        @Override
        public R5 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PractitionerRole", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "active",
        "period",
        "practitioner",
        "organization",
        "code",
        "display",
        "specialty",
        "location",
        "healthcareService",
        "contact",
        "characteristic",
        "communication",
        "availability",
        "endpoint"
    })
    public static class R6 extends PractitionerRole {
        private String display;

        private List<ExtendedContactDetail> contact;

        private List<CodeableConcept> characteristic;

        private List<CodeableConcept> communication;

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
        public R6 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R6 setPractitioner(Reference practitioner) {
            super.setPractitioner(practitioner);
            return this;
        }

        @Override
        public R6 setOrganization(Reference organization) {
            super.setOrganization(organization);
            return this;
        }

        @Override
        public R6 setCode(List<CodeableConcept> code) {
            super.setCode(code);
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
        public R6 setHealthcareService(List<Reference> healthcareService) {
            super.setHealthcareService(healthcareService);
            return this;
        }

        @Override
        public R6 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }
    }
}
