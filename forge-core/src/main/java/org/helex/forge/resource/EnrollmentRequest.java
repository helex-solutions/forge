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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EnrollmentRequest")
public abstract class EnrollmentRequest extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private OffsetDateTime created;

    private Reference insurer;

    private Reference provider;

    private Reference candidate;

    private Reference coverage;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EnrollmentRequest", fhirVersion = "4.0.1")
    @ElementOrder({"identifier", "status", "created", "insurer", "provider", "candidate", "coverage"})
    public static class R4 extends EnrollmentRequest {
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
        public R4 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R4 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R4 setProvider(Reference provider) {
            super.setProvider(provider);
            return this;
        }

        @Override
        public R4 setCandidate(Reference candidate) {
            super.setCandidate(candidate);
            return this;
        }

        @Override
        public R4 setCoverage(Reference coverage) {
            super.setCoverage(coverage);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EnrollmentRequest", fhirVersion = "5.0.0")
    @ElementOrder({"identifier", "status", "created", "insurer", "provider", "candidate", "coverage"})
    public static class R5 extends EnrollmentRequest {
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
        public R5 setCreated(OffsetDateTime created) {
            super.setCreated(created);
            return this;
        }

        @Override
        public R5 setInsurer(Reference insurer) {
            super.setInsurer(insurer);
            return this;
        }

        @Override
        public R5 setProvider(Reference provider) {
            super.setProvider(provider);
            return this;
        }

        @Override
        public R5 setCandidate(Reference candidate) {
            super.setCandidate(candidate);
            return this;
        }

        @Override
        public R5 setCoverage(Reference coverage) {
            super.setCoverage(coverage);
            return this;
        }
    }
}
