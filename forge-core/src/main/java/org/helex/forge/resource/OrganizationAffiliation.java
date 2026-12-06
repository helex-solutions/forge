package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.ExtendedContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/OrganizationAffiliation")
public abstract class OrganizationAffiliation extends DomainResource {
    private List<Identifier> identifier;

    private Boolean active;

    private Period period;

    private Reference organization;

    private Reference participatingOrganization;

    private List<CodeableConcept> code;

    private List<CodeableConcept> specialty;

    private List<Reference> location;

    private List<Reference> healthcareService;

    private List<Reference> endpoint;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/OrganizationAffiliation", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "active",
        "period",
        "organization",
        "participatingOrganization",
        "network",
        "code",
        "specialty",
        "location",
        "healthcareService",
        "telecom",
        "endpoint"
    })
    public static class R4 extends OrganizationAffiliation {
        private List<Reference> network;

        private List<ContactPoint> telecom;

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
        public R4 setOrganization(Reference organization) {
            super.setOrganization(organization);
            return this;
        }

        @Override
        public R4 setParticipatingOrganization(Reference participatingOrganization) {
            super.setParticipatingOrganization(participatingOrganization);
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/OrganizationAffiliation", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "active",
        "period",
        "organization",
        "participatingOrganization",
        "network",
        "code",
        "specialty",
        "location",
        "healthcareService",
        "contact",
        "endpoint"
    })
    public static class R5 extends OrganizationAffiliation {
        private List<Reference> network;

        private List<ExtendedContactDetail> contact;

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
        public R5 setOrganization(Reference organization) {
            super.setOrganization(organization);
            return this;
        }

        @Override
        public R5 setParticipatingOrganization(Reference participatingOrganization) {
            super.setParticipatingOrganization(participatingOrganization);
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
    @TypeForged(
            url = "http://hl7.org/fhir/StructureDefinition/OrganizationAffiliation",
            fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "active",
        "period",
        "organization",
        "participatingOrganization",
        "code",
        "specialty",
        "location",
        "healthcareService",
        "contact",
        "endpoint"
    })
    public static class R6 extends OrganizationAffiliation {
        private List<ExtendedContactDetail> contact;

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
        public R6 setOrganization(Reference organization) {
            super.setOrganization(organization);
            return this;
        }

        @Override
        public R6 setParticipatingOrganization(Reference participatingOrganization) {
            super.setParticipatingOrganization(participatingOrganization);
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
