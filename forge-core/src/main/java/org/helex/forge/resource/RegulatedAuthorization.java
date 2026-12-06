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
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RegulatedAuthorization")
public abstract class RegulatedAuthorization extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> subject;

    private CodeableConcept type;

    private String description;

    private List<CodeableConcept> region;

    private CodeableConcept status;

    private OffsetDateTime statusDate;

    private Period validityPeriod;

    private List<CodeableReference> indication;

    private CodeableConcept intendedUse;

    private List<CodeableConcept> basis;

    private Reference holder;

    private Reference regulator;

    private List<Reference> attachedDocument;

    public abstract Case getCase_();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Case extends BackboneElement {
        private CodeableConcept type;

        private CodeableConcept status;

        private Period datePeriod;

        private OffsetDateTime dateDateTime;

        public abstract List<? extends Case> getApplication();
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RegulatedAuthorization", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "subject",
        "type",
        "description",
        "region",
        "status",
        "statusDate",
        "validityPeriod",
        "indication",
        "intendedUse",
        "basis",
        "holder",
        "regulator",
        "attachedDocument",
        "case"
    })
    public static class R5 extends RegulatedAuthorization {
        @JsonProperty("case")
        private Case case_;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setSubject(List<Reference> subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setRegion(List<CodeableConcept> region) {
            super.setRegion(region);
            return this;
        }

        @Override
        public R5 setStatus(CodeableConcept status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setStatusDate(OffsetDateTime statusDate) {
            super.setStatusDate(statusDate);
            return this;
        }

        @Override
        public R5 setValidityPeriod(Period validityPeriod) {
            super.setValidityPeriod(validityPeriod);
            return this;
        }

        @Override
        public R5 setIndication(List<CodeableReference> indication) {
            super.setIndication(indication);
            return this;
        }

        @Override
        public R5 setIntendedUse(CodeableConcept intendedUse) {
            super.setIntendedUse(intendedUse);
            return this;
        }

        @Override
        public R5 setBasis(List<CodeableConcept> basis) {
            super.setBasis(basis);
            return this;
        }

        @Override
        public R5 setHolder(Reference holder) {
            super.setHolder(holder);
            return this;
        }

        @Override
        public R5 setRegulator(Reference regulator) {
            super.setRegulator(regulator);
            return this;
        }

        @Override
        public R5 setAttachedDocument(List<Reference> attachedDocument) {
            super.setAttachedDocument(attachedDocument);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"identifier", "type", "status", "datePeriod", "dateDateTime", "application"})
        public static class Case extends RegulatedAuthorization.Case {
            private Identifier identifier;

            private List<Case> application;

            @Override
            public Case setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Case setStatus(CodeableConcept status) {
                super.setStatus(status);
                return this;
            }

            @Override
            public Case setDatePeriod(Period datePeriod) {
                super.setDatePeriod(datePeriod);
                return this;
            }

            @Override
            public Case setDateDateTime(OffsetDateTime dateDateTime) {
                super.setDateDateTime(dateDateTime);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/RegulatedAuthorization", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "subject",
        "type",
        "description",
        "region",
        "status",
        "statusDate",
        "validityPeriod",
        "indication",
        "intendedUse",
        "basis",
        "holder",
        "regulator",
        "attachedDocument",
        "case"
    })
    public static class R6 extends RegulatedAuthorization {
        @JsonProperty("case")
        private Case case_;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setSubject(List<Reference> subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setRegion(List<CodeableConcept> region) {
            super.setRegion(region);
            return this;
        }

        @Override
        public R6 setStatus(CodeableConcept status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setStatusDate(OffsetDateTime statusDate) {
            super.setStatusDate(statusDate);
            return this;
        }

        @Override
        public R6 setValidityPeriod(Period validityPeriod) {
            super.setValidityPeriod(validityPeriod);
            return this;
        }

        @Override
        public R6 setIndication(List<CodeableReference> indication) {
            super.setIndication(indication);
            return this;
        }

        @Override
        public R6 setIntendedUse(CodeableConcept intendedUse) {
            super.setIntendedUse(intendedUse);
            return this;
        }

        @Override
        public R6 setBasis(List<CodeableConcept> basis) {
            super.setBasis(basis);
            return this;
        }

        @Override
        public R6 setHolder(Reference holder) {
            super.setHolder(holder);
            return this;
        }

        @Override
        public R6 setRegulator(Reference regulator) {
            super.setRegulator(regulator);
            return this;
        }

        @Override
        public R6 setAttachedDocument(List<Reference> attachedDocument) {
            super.setAttachedDocument(attachedDocument);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"identifier", "type", "status", "datePeriod", "dateDateTime", "application"})
        public static class Case extends RegulatedAuthorization.Case {
            private List<Identifier> identifier;

            private List<Case> application;

            @Override
            public Case setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Case setStatus(CodeableConcept status) {
                super.setStatus(status);
                return this;
            }

            @Override
            public Case setDatePeriod(Period datePeriod) {
                super.setDatePeriod(datePeriod);
                return this;
            }

            @Override
            public Case setDateDateTime(OffsetDateTime dateDateTime) {
                super.setDateDateTime(dateDateTime);
                return this;
            }
        }
    }
}
