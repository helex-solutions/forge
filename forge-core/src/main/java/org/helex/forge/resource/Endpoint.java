package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Availability;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Endpoint")
public abstract class Endpoint extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private String name;

    private Reference managingOrganization;

    private List<ContactPoint> contact;

    private Period period;

    private String address;

    private List<String> header;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Endpoint", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "connectionType",
        "name",
        "managingOrganization",
        "contact",
        "period",
        "payloadType",
        "payloadMimeType",
        "address",
        "header"
    })
    public static class R4 extends Endpoint {
        private Coding connectionType;

        private List<CodeableConcept> payloadType;

        private List<String> payloadMimeType;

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
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R4 setContact(List<ContactPoint> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R4 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R4 setAddress(String address) {
            super.setAddress(address);
            return this;
        }

        @Override
        public R4 setHeader(List<String> header) {
            super.setHeader(header);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Endpoint", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "connectionType",
        "name",
        "description",
        "environmentType",
        "managingOrganization",
        "contact",
        "period",
        "payload",
        "address",
        "header"
    })
    public static class R5 extends Endpoint {
        private List<CodeableConcept> connectionType;

        private String description;

        private List<CodeableConcept> environmentType;

        private List<Payload> payload;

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
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R5 setContact(List<ContactPoint> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R5 setAddress(String address) {
            super.setAddress(address);
            return this;
        }

        @Override
        public R5 setHeader(List<String> header) {
            super.setHeader(header);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Payload extends BackboneElement {
            private List<CodeableConcept> type;

            private List<String> mimeType;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Endpoint", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "connectionType",
        "name",
        "description",
        "environmentType",
        "managingOrganization",
        "contact",
        "period",
        "availability",
        "payload",
        "address",
        "header"
    })
    public static class R6 extends Endpoint {
        private List<CodeableConcept> connectionType;

        private String description;

        private List<CodeableConcept> environmentType;

        private Availability availability;

        private List<Payload> payload;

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
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R6 setContact(List<ContactPoint> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R6 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R6 setAddress(String address) {
            super.setAddress(address);
            return this;
        }

        @Override
        public R6 setHeader(List<String> header) {
            super.setHeader(header);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Payload extends BackboneElement {
            private List<CodeableConcept> type;

            private List<String> mimeType;

            private List<String> profileCanonical;

            private List<String> profileUri;
        }
    }
}
