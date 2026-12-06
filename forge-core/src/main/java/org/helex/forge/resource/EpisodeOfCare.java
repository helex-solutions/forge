package org.helex.forge.resource;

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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EpisodeOfCare")
public abstract class EpisodeOfCare extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private List<StatusHistory> statusHistory;

    private List<CodeableConcept> type;

    private Reference managingOrganization;

    private Period period;

    private List<Reference> referralRequest;

    private Reference careManager;

    private List<Reference> account;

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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EpisodeOfCare", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "statusHistory",
        "type",
        "diagnosis",
        "patient",
        "managingOrganization",
        "period",
        "referralRequest",
        "careManager",
        "team",
        "account"
    })
    public static class R4 extends EpisodeOfCare {
        private List<Diagnosis> diagnosis;

        private Reference patient;

        private List<Reference> team;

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
        public R4 setStatusHistory(List<StatusHistory> statusHistory) {
            super.setStatusHistory(statusHistory);
            return this;
        }

        @Override
        public R4 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R4 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R4 setReferralRequest(List<Reference> referralRequest) {
            super.setReferralRequest(referralRequest);
            return this;
        }

        @Override
        public R4 setCareManager(Reference careManager) {
            super.setCareManager(careManager);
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
        public static class Diagnosis extends BackboneElement {
            private Reference condition;

            private CodeableConcept role;

            private Integer rank;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EpisodeOfCare", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "statusHistory",
        "type",
        "reason",
        "diagnosis",
        "patient",
        "managingOrganization",
        "period",
        "referralRequest",
        "careManager",
        "careTeam",
        "account"
    })
    public static class R5 extends EpisodeOfCare {
        private List<Reason> reason;

        private List<Diagnosis> diagnosis;

        private Reference patient;

        private List<Reference> careTeam;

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
        public R5 setStatusHistory(List<StatusHistory> statusHistory) {
            super.setStatusHistory(statusHistory);
            return this;
        }

        @Override
        public R5 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R5 setReferralRequest(List<Reference> referralRequest) {
            super.setReferralRequest(referralRequest);
            return this;
        }

        @Override
        public R5 setCareManager(Reference careManager) {
            super.setCareManager(careManager);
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
        public static class Reason extends BackboneElement {
            private CodeableConcept use;

            private List<CodeableReference> value;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Diagnosis extends BackboneElement {
            private List<CodeableReference> condition;

            private CodeableConcept use;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/EpisodeOfCare", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "statusHistory",
        "type",
        "reason",
        "diagnosis",
        "subject",
        "managingOrganization",
        "period",
        "referralRequest",
        "careManager",
        "careTeam",
        "account"
    })
    public static class R6 extends EpisodeOfCare {
        private List<Reason> reason;

        private List<Diagnosis> diagnosis;

        private Reference subject;

        private List<Reference> careTeam;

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
        public R6 setStatusHistory(List<StatusHistory> statusHistory) {
            super.setStatusHistory(statusHistory);
            return this;
        }

        @Override
        public R6 setType(List<CodeableConcept> type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setManagingOrganization(Reference managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R6 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R6 setReferralRequest(List<Reference> referralRequest) {
            super.setReferralRequest(referralRequest);
            return this;
        }

        @Override
        public R6 setCareManager(Reference careManager) {
            super.setCareManager(careManager);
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
    }
}
