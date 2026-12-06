package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EnrollmentResponse")
public abstract class EnrollmentResponse extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private Reference request;

    private String outcome;

    private String disposition;

    private OffsetDateTime created;

    private Reference organization;

    private Reference requestProvider;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EnrollmentResponse", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "request",
        "outcome",
        "disposition",
        "created",
        "organization",
        "requestProvider"
    })
    public static class R4 extends EnrollmentResponse {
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
        public R4 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R4 setOutcome(String outcome) {
            super.setOutcome(outcome);
            return this;
        }

        @Override
        public R4 setDisposition(String disposition) {
            super.setDisposition(disposition);
            return this;
        }

        @Override
        public R4 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R4 setOrganization(Reference organization) {
            super.setOrganization(organization);
            return this;
        }

        @Override
        public R4 setRequestProvider(Reference requestProvider) {
            super.setRequestProvider(requestProvider);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EnrollmentResponse", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "request",
        "outcome",
        "disposition",
        "created",
        "organization",
        "requestProvider"
    })
    public static class R5 extends EnrollmentResponse {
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
        public R5 setRequest(Reference request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R5 setOutcome(String outcome) {
            super.setOutcome(outcome);
            return this;
        }

        @Override
        public R5 setDisposition(String disposition) {
            super.setDisposition(disposition);
            return this;
        }

        @Override
        public R5 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R5 setOrganization(Reference organization) {
            super.setOrganization(organization);
            return this;
        }

        @Override
        public R5 setRequestProvider(Reference requestProvider) {
            super.setRequestProvider(requestProvider);
            return this;
        }
    }
}
