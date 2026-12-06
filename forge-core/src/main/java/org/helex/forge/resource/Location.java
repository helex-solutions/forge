package org.helex.forge.resource;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Address;
import org.helex.forge.datatype.Availability;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.ExtendedContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.VirtualServiceDetail;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Location — details and position information for a physical place where services are
 * provided and resources and participants may be stored, found, contained, or accommodated.
 *
 * <p>See https://hl7.org/fhir/location.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Location")
public abstract class Location extends DomainResource {

    private List<Identifier> identifier;

    /** active | suspended | inactive. */
    private String status;

    /** The operational status covers the operational status of the location. */
    private Coding operationalStatus;

    /** Name of the location as used by humans. */
    private String name;

    /** A list of alternate names the location is known as, or was known as in the past. */
    private List<String> alias;

    /** Additional details about the location. */
    private String description;

    /** instance | kind. */
    private String mode;

    /** Kind of location (e.g. HOSP, WARD, ROOM). */
    private List<CodeableConcept> type;

    /** Physical location address. */
    private Address address;

    /** The absolute geographic location. */
    private Position position;

    /** Organization responsible for provisioning and upkeep. */
    private Reference managingOrganization;

    /** Another location this one is physically part of. */
    private Reference partOf;

    /** Technical endpoints providing access to services operated for the location. */
    private List<Reference> endpoint;

    /** Backbone element — the absolute geographic coordinates. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Position extends BackboneElement {
        private BigDecimal longitude;
        private BigDecimal latitude;
        private BigDecimal altitude;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Location", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "operationalStatus",
        "name",
        "alias",
        "description",
        "mode",
        "type",
        "telecom",
        "address",
        "physicalType",
        "position",
        "managingOrganization",
        "partOf",
        "hoursOfOperation",
        "availabilityExceptions",
        "endpoint"
    })
    public static class R4 extends Location {
        private List<ContactPoint> telecom;

        private CodeableConcept physicalType;

        private List<HoursOfOperation> hoursOfOperation;

        private String availabilityExceptions;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class HoursOfOperation extends BackboneElement {
            private List<String> daysOfWeek;

            private Boolean allDay;

            private LocalTime openingTime;

            private LocalTime closingTime;
        }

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
        public R4 setOperationalStatus(Coding operationalStatus) {
            super.setOperationalStatus(operationalStatus);
            return this;
        }

        @Override
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setAlias(List<String> alias) {
            super.setAlias(alias);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setMode(String mode) {
            super.setMode(mode);
            return this;
        }

        @Override
        public R4 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setAddress(Address address) {
            super.setAddress(address);
            return this;
        }

        @Override
        public R4 setPosition(Position position) {
            super.setPosition(position);
            return this;
        }

        @Override
        public R4 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R4 setPartOf(Reference partOf) {
            super.setPartOf(partOf);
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Location", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "operationalStatus",
        "name",
        "alias",
        "description",
        "mode",
        "type",
        "contact",
        "address",
        "form",
        "position",
        "managingOrganization",
        "partOf",
        "characteristic",
        "hoursOfOperation",
        "virtualService",
        "endpoint"
    })
    public static class R5 extends Location {

        /** Official contact details for the location (R5; R4's {@code telecom}). */
        private List<ExtendedContactDetail> contact;

        /** Physical form of the location (R5). */
        private CodeableConcept form;

        /** Collection of characteristics (attributes). */
        private List<CodeableConcept> characteristic;

        /** What days/times during a week is this location usually open (R5). */
        private List<Availability> hoursOfOperation;

        /** Connection details of a virtual service (e.g. conference call). */
        private List<VirtualServiceDetail> virtualService;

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
        public R5 setOperationalStatus(Coding operationalStatus) {
            super.setOperationalStatus(operationalStatus);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setAlias(List<String> alias) {
            super.setAlias(alias);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setMode(String mode) {
            super.setMode(mode);
            return this;
        }

        @Override
        public R5 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setAddress(Address address) {
            super.setAddress(address);
            return this;
        }

        @Override
        public R5 setPosition(Position position) {
            super.setPosition(position);
            return this;
        }

        @Override
        public R5 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R5 setPartOf(Reference partOf) {
            super.setPartOf(partOf);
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Location", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "operationalStatus",
        "code",
        "name",
        "alias",
        "description",
        "mode",
        "type",
        "contact",
        "address",
        "form",
        "position",
        "managingOrganization",
        "partOf",
        "characteristic",
        "hoursOfOperation",
        "virtualService",
        "endpoint"
    })
    public static class R6 extends Location {
        private List<CodeableConcept> code;

        private List<ExtendedContactDetail> contact;

        private CodeableConcept form;

        private List<CodeableConcept> characteristic;

        private Availability hoursOfOperation;

        private List<VirtualServiceDetail> virtualService;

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
        public R6 setOperationalStatus(Coding operationalStatus) {
            super.setOperationalStatus(operationalStatus);
            return this;
        }

        @Override
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setAlias(List<String> alias) {
            super.setAlias(alias);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setMode(String mode) {
            super.setMode(mode);
            return this;
        }

        @Override
        public R6 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setAddress(Address address) {
            super.setAddress(address);
            return this;
        }

        @Override
        public R6 setPosition(Position position) {
            super.setPosition(position);
            return this;
        }

        @Override
        public R6 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R6 setPartOf(Reference partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R6 setEndpoint(List<Reference> endpoint) {
            super.setEndpoint(endpoint);
            return this;
        }
    }
}
