package org.helex.forge.resource;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Signature;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/VerificationResult")
public abstract class VerificationResult extends DomainResource {
    private List<Reference> target;

    private List<String> targetLocation;

    private CodeableConcept need;

    private String status;

    private OffsetDateTime statusDate;

    private CodeableConcept validationType;

    private List<CodeableConcept> validationProcess;

    private Timing frequency;

    private OffsetDateTime lastPerformed;

    private LocalDate nextScheduled;

    private CodeableConcept failureAction;

    private List<PrimarySource> primarySource;

    private Attestation attestation;

    private List<Validator> validator;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class PrimarySource extends BackboneElement {
        private Reference who;

        private List<CodeableConcept> type;

        private List<CodeableConcept> communicationMethod;

        private CodeableConcept validationStatus;

        private OffsetDateTime validationDate;

        private CodeableConcept canPushUpdates;

        private List<CodeableConcept> pushTypeAvailable;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Attestation extends BackboneElement {
        private Reference who;

        private Reference onBehalfOf;

        private CodeableConcept communicationMethod;

        private LocalDate date;

        private String sourceIdentityCertificate;

        private String proxyIdentityCertificate;

        private Signature proxySignature;

        private Signature sourceSignature;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Validator extends BackboneElement {
        private Reference organization;

        private String identityCertificate;

        private Signature attestationSignature;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/VerificationResult", fhirVersion = "4.0.1")
    @ElementOrder({
        "target",
        "targetLocation",
        "need",
        "status",
        "statusDate",
        "validationType",
        "validationProcess",
        "frequency",
        "lastPerformed",
        "nextScheduled",
        "failureAction",
        "primarySource",
        "attestation",
        "validator"
    })
    public static class R4 extends VerificationResult {
        @Override
        public R4 setTarget(List<Reference> target) {
            super.setTarget(target);
            return this;
        }

        @Override
        public R4 setTargetLocation(List<String> targetLocation) {
            super.setTargetLocation(targetLocation);
            return this;
        }

        @Override
        public R4 setNeed(CodeableConcept need) {
            super.setNeed(need);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setStatusDate(OffsetDateTime statusDate) {
            super.setStatusDate(statusDate);
            return this;
        }

        @Override
        public R4 setValidationType(CodeableConcept validationType) {
            super.setValidationType(validationType);
            return this;
        }

        @Override
        public R4 setValidationProcess(List<CodeableConcept> validationProcess) {
            super.setValidationProcess(validationProcess);
            return this;
        }

        @Override
        public R4 setFrequency(Timing frequency) {
            super.setFrequency(frequency);
            return this;
        }

        @Override
        public R4 setLastPerformed(OffsetDateTime lastPerformed) {
            super.setLastPerformed(lastPerformed);
            return this;
        }

        @Override
        public R4 setNextScheduled(LocalDate nextScheduled) {
            super.setNextScheduled(nextScheduled);
            return this;
        }

        @Override
        public R4 setFailureAction(CodeableConcept failureAction) {
            super.setFailureAction(failureAction);
            return this;
        }

        @Override
        public R4 setPrimarySource(List<PrimarySource> primarySource) {
            super.setPrimarySource(primarySource);
            return this;
        }

        @Override
        public R4 setAttestation(Attestation attestation) {
            super.setAttestation(attestation);
            return this;
        }

        @Override
        public R4 setValidator(List<Validator> validator) {
            super.setValidator(validator);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/VerificationResult", fhirVersion = "5.0.0")
    @ElementOrder({
        "target",
        "targetLocation",
        "need",
        "status",
        "statusDate",
        "validationType",
        "validationProcess",
        "frequency",
        "lastPerformed",
        "nextScheduled",
        "failureAction",
        "primarySource",
        "attestation",
        "validator"
    })
    public static class R5 extends VerificationResult {
        @Override
        public R5 setTarget(List<Reference> target) {
            super.setTarget(target);
            return this;
        }

        @Override
        public R5 setTargetLocation(List<String> targetLocation) {
            super.setTargetLocation(targetLocation);
            return this;
        }

        @Override
        public R5 setNeed(CodeableConcept need) {
            super.setNeed(need);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setStatusDate(OffsetDateTime statusDate) {
            super.setStatusDate(statusDate);
            return this;
        }

        @Override
        public R5 setValidationType(CodeableConcept validationType) {
            super.setValidationType(validationType);
            return this;
        }

        @Override
        public R5 setValidationProcess(List<CodeableConcept> validationProcess) {
            super.setValidationProcess(validationProcess);
            return this;
        }

        @Override
        public R5 setFrequency(Timing frequency) {
            super.setFrequency(frequency);
            return this;
        }

        @Override
        public R5 setLastPerformed(OffsetDateTime lastPerformed) {
            super.setLastPerformed(lastPerformed);
            return this;
        }

        @Override
        public R5 setNextScheduled(LocalDate nextScheduled) {
            super.setNextScheduled(nextScheduled);
            return this;
        }

        @Override
        public R5 setFailureAction(CodeableConcept failureAction) {
            super.setFailureAction(failureAction);
            return this;
        }

        @Override
        public R5 setPrimarySource(List<PrimarySource> primarySource) {
            super.setPrimarySource(primarySource);
            return this;
        }

        @Override
        public R5 setAttestation(Attestation attestation) {
            super.setAttestation(attestation);
            return this;
        }

        @Override
        public R5 setValidator(List<Validator> validator) {
            super.setValidator(validator);
            return this;
        }
    }
}
