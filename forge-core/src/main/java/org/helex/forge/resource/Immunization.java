package org.helex.forge.resource;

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
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Immunization")
public abstract class Immunization extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private CodeableConcept statusReason;

    private CodeableConcept vaccineCode;

    private String lotNumber;

    private LocalDate expirationDate;

    private Reference patient;

    private Reference encounter;

    private OffsetDateTime occurrenceDateTime;

    private String occurrenceString;

    private Boolean primarySource;

    private Reference location;

    private CodeableConcept site;

    private CodeableConcept route;

    private Quantity doseQuantity;

    private List<Performer> performer;

    private List<Annotation> note;

    private Boolean isSubpotent;

    private List<CodeableConcept> subpotentReason;

    private CodeableConcept fundingSource;

    public abstract List<? extends Reaction> getReaction();

    public abstract List<? extends ProtocolApplied> getProtocolApplied();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Performer extends BackboneElement {
        private CodeableConcept function;

        private Reference actor;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Reaction extends BackboneElement {
        private OffsetDateTime date;

        private Boolean reported;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class ProtocolApplied extends BackboneElement {
        private String series;

        private Reference authority;

        private List<CodeableConcept> targetDisease;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Immunization", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "statusReason",
        "vaccineCode",
        "patient",
        "encounter",
        "occurrenceDateTime",
        "occurrenceString",
        "recorded",
        "primarySource",
        "reportOrigin",
        "location",
        "manufacturer",
        "lotNumber",
        "expirationDate",
        "site",
        "route",
        "doseQuantity",
        "performer",
        "note",
        "reasonCode",
        "reasonReference",
        "isSubpotent",
        "subpotentReason",
        "education",
        "programEligibility",
        "fundingSource",
        "reaction",
        "protocolApplied"
    })
    public static class R4 extends Immunization {
        private OffsetDateTime recorded;

        private CodeableConcept reportOrigin;

        private Reference manufacturer;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private List<Education> education;

        private List<CodeableConcept> programEligibility;

        private List<Reaction> reaction;

        private List<ProtocolApplied> protocolApplied;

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
        public R4 setStatusReason(CodeableConcept statusReason) {
            super.setStatusReason(statusReason);
            return this;
        }

        @Override
        public R4 setVaccineCode(CodeableConcept vaccineCode) {
            super.setVaccineCode(vaccineCode);
            return this;
        }

        @Override
        public R4 setLotNumber(String lotNumber) {
            super.setLotNumber(lotNumber);
            return this;
        }

        @Override
        public R4 setExpirationDate(LocalDate expirationDate) {
            super.setExpirationDate(expirationDate);
            return this;
        }

        @Override
        public R4 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R4 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R4 setOccurrenceDateTime(OffsetDateTime occurrenceDateTime) {
            super.setOccurrenceDateTime(occurrenceDateTime);
            return this;
        }

        @Override
        public R4 setOccurrenceString(String occurrenceString) {
            super.setOccurrenceString(occurrenceString);
            return this;
        }

        @Override
        public R4 setPrimarySource(Boolean primarySource) {
            super.setPrimarySource(primarySource);
            return this;
        }

        @Override
        public R4 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R4 setSite(CodeableConcept site) {
            super.setSite(site);
            return this;
        }

        @Override
        public R4 setRoute(CodeableConcept route) {
            super.setRoute(route);
            return this;
        }

        @Override
        public R4 setDoseQuantity(Quantity doseQuantity) {
            super.setDoseQuantity(doseQuantity);
            return this;
        }

        @Override
        public R4 setPerformer(List<Performer> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setIsSubpotent(Boolean isSubpotent) {
            super.setIsSubpotent(isSubpotent);
            return this;
        }

        @Override
        public R4 setSubpotentReason(List<CodeableConcept> subpotentReason) {
            super.setSubpotentReason(subpotentReason);
            return this;
        }

        @Override
        public R4 setFundingSource(CodeableConcept fundingSource) {
            super.setFundingSource(fundingSource);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Education extends BackboneElement {
            private String documentType;

            private String reference;

            private OffsetDateTime publicationDate;

            private OffsetDateTime presentationDate;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"date", "detail", "reported"})
        public static class Reaction extends Immunization.Reaction {
            private Reference detail;

            @Override
            public Reaction setDate(OffsetDateTime date) {
                super.setDate(date);
                return this;
            }

            @Override
            public Reaction setReported(Boolean reported) {
                super.setReported(reported);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "series",
            "authority",
            "targetDisease",
            "doseNumberPositiveInt",
            "doseNumberString",
            "seriesDosesPositiveInt",
            "seriesDosesString"
        })
        public static class ProtocolApplied extends Immunization.ProtocolApplied {
            private Integer doseNumberPositiveInt;

            private String doseNumberString;

            private Integer seriesDosesPositiveInt;

            private String seriesDosesString;

            @Override
            public ProtocolApplied setSeries(String series) {
                super.setSeries(series);
                return this;
            }

            @Override
            public ProtocolApplied setAuthority(Reference authority) {
                super.setAuthority(authority);
                return this;
            }

            @Override
            public ProtocolApplied setTargetDisease(List<CodeableConcept> targetDisease) {
                super.setTargetDisease(targetDisease);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Immunization", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "basedOn",
        "status",
        "statusReason",
        "vaccineCode",
        "administeredProduct",
        "manufacturer",
        "lotNumber",
        "expirationDate",
        "patient",
        "encounter",
        "supportingInformation",
        "occurrenceDateTime",
        "occurrenceString",
        "primarySource",
        "informationSource",
        "location",
        "site",
        "route",
        "doseQuantity",
        "performer",
        "note",
        "reason",
        "isSubpotent",
        "subpotentReason",
        "programEligibility",
        "fundingSource",
        "reaction",
        "protocolApplied"
    })
    public static class R5 extends Immunization {
        private List<Reference> basedOn;

        private CodeableReference administeredProduct;

        private CodeableReference manufacturer;

        private List<Reference> supportingInformation;

        private CodeableReference informationSource;

        private List<CodeableReference> reason;

        private List<ProgramEligibility> programEligibility;

        private List<Reaction> reaction;

        private List<ProtocolApplied> protocolApplied;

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
        public R5 setStatusReason(CodeableConcept statusReason) {
            super.setStatusReason(statusReason);
            return this;
        }

        @Override
        public R5 setVaccineCode(CodeableConcept vaccineCode) {
            super.setVaccineCode(vaccineCode);
            return this;
        }

        @Override
        public R5 setLotNumber(String lotNumber) {
            super.setLotNumber(lotNumber);
            return this;
        }

        @Override
        public R5 setExpirationDate(LocalDate expirationDate) {
            super.setExpirationDate(expirationDate);
            return this;
        }

        @Override
        public R5 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R5 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R5 setOccurrenceDateTime(OffsetDateTime occurrenceDateTime) {
            super.setOccurrenceDateTime(occurrenceDateTime);
            return this;
        }

        @Override
        public R5 setOccurrenceString(String occurrenceString) {
            super.setOccurrenceString(occurrenceString);
            return this;
        }

        @Override
        public R5 setPrimarySource(Boolean primarySource) {
            super.setPrimarySource(primarySource);
            return this;
        }

        @Override
        public R5 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R5 setSite(CodeableConcept site) {
            super.setSite(site);
            return this;
        }

        @Override
        public R5 setRoute(CodeableConcept route) {
            super.setRoute(route);
            return this;
        }

        @Override
        public R5 setDoseQuantity(Quantity doseQuantity) {
            super.setDoseQuantity(doseQuantity);
            return this;
        }

        @Override
        public R5 setPerformer(List<Performer> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setIsSubpotent(Boolean isSubpotent) {
            super.setIsSubpotent(isSubpotent);
            return this;
        }

        @Override
        public R5 setSubpotentReason(List<CodeableConcept> subpotentReason) {
            super.setSubpotentReason(subpotentReason);
            return this;
        }

        @Override
        public R5 setFundingSource(CodeableConcept fundingSource) {
            super.setFundingSource(fundingSource);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ProgramEligibility extends BackboneElement {
            private CodeableConcept program;

            private CodeableConcept programStatus;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"date", "manifestation", "reported"})
        public static class Reaction extends Immunization.Reaction {
            private CodeableReference manifestation;

            @Override
            public Reaction setDate(OffsetDateTime date) {
                super.setDate(date);
                return this;
            }

            @Override
            public Reaction setReported(Boolean reported) {
                super.setReported(reported);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"series", "authority", "targetDisease", "doseNumber", "seriesDoses"})
        public static class ProtocolApplied extends Immunization.ProtocolApplied {
            private String doseNumber;

            private String seriesDoses;

            @Override
            public ProtocolApplied setSeries(String series) {
                super.setSeries(series);
                return this;
            }

            @Override
            public ProtocolApplied setAuthority(Reference authority) {
                super.setAuthority(authority);
                return this;
            }

            @Override
            public ProtocolApplied setTargetDisease(List<CodeableConcept> targetDisease) {
                super.setTargetDisease(targetDisease);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Immunization", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "status",
        "statusReason",
        "vaccineCode",
        "administeredProduct",
        "manufacturer",
        "lotNumber",
        "expirationDate",
        "patient",
        "encounter",
        "supportingInformation",
        "occurrenceDateTime",
        "occurrenceString",
        "primarySource",
        "informationSource",
        "location",
        "site",
        "route",
        "doseQuantity",
        "performer",
        "note",
        "reason",
        "isSubpotent",
        "subpotentReason",
        "programEligibility",
        "fundingSource",
        "reaction",
        "protocolApplied"
    })
    public static class R6 extends Immunization {
        private List<Reference> basedOn;

        private CodeableReference administeredProduct;

        private CodeableReference manufacturer;

        private List<Reference> supportingInformation;

        private CodeableReference informationSource;

        private List<CodeableReference> reason;

        private List<ProgramEligibility> programEligibility;

        private List<Reaction> reaction;

        private List<ProtocolApplied> protocolApplied;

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
        public R6 setStatusReason(CodeableConcept statusReason) {
            super.setStatusReason(statusReason);
            return this;
        }

        @Override
        public R6 setVaccineCode(CodeableConcept vaccineCode) {
            super.setVaccineCode(vaccineCode);
            return this;
        }

        @Override
        public R6 setLotNumber(String lotNumber) {
            super.setLotNumber(lotNumber);
            return this;
        }

        @Override
        public R6 setExpirationDate(LocalDate expirationDate) {
            super.setExpirationDate(expirationDate);
            return this;
        }

        @Override
        public R6 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R6 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R6 setOccurrenceDateTime(OffsetDateTime occurrenceDateTime) {
            super.setOccurrenceDateTime(occurrenceDateTime);
            return this;
        }

        @Override
        public R6 setOccurrenceString(String occurrenceString) {
            super.setOccurrenceString(occurrenceString);
            return this;
        }

        @Override
        public R6 setPrimarySource(Boolean primarySource) {
            super.setPrimarySource(primarySource);
            return this;
        }

        @Override
        public R6 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R6 setSite(CodeableConcept site) {
            super.setSite(site);
            return this;
        }

        @Override
        public R6 setRoute(CodeableConcept route) {
            super.setRoute(route);
            return this;
        }

        @Override
        public R6 setDoseQuantity(Quantity doseQuantity) {
            super.setDoseQuantity(doseQuantity);
            return this;
        }

        @Override
        public R6 setPerformer(List<Performer> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setIsSubpotent(Boolean isSubpotent) {
            super.setIsSubpotent(isSubpotent);
            return this;
        }

        @Override
        public R6 setSubpotentReason(List<CodeableConcept> subpotentReason) {
            super.setSubpotentReason(subpotentReason);
            return this;
        }

        @Override
        public R6 setFundingSource(CodeableConcept fundingSource) {
            super.setFundingSource(fundingSource);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ProgramEligibility extends BackboneElement {
            private CodeableConcept program;

            private CodeableConcept programStatus;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"date", "manifestation", "reported"})
        public static class Reaction extends Immunization.Reaction {
            private CodeableReference manifestation;

            @Override
            public Reaction setDate(OffsetDateTime date) {
                super.setDate(date);
                return this;
            }

            @Override
            public Reaction setReported(Boolean reported) {
                super.setReported(reported);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"series", "authority", "targetDisease", "doseNumber", "seriesDoses"})
        public static class ProtocolApplied extends Immunization.ProtocolApplied {
            private CodeableConcept doseNumber;

            private CodeableConcept seriesDoses;

            @Override
            public ProtocolApplied setSeries(String series) {
                super.setSeries(series);
                return this;
            }

            @Override
            public ProtocolApplied setAuthority(Reference authority) {
                super.setAuthority(authority);
                return this;
            }

            @Override
            public ProtocolApplied setTargetDisease(List<CodeableConcept> targetDisease) {
                super.setTargetDisease(targetDisease);
                return this;
            }
        }
    }
}
