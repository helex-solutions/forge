package org.helex.forge.resource;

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
import org.helex.forge.datatype.Dosage;
import org.helex.forge.datatype.DosageDetails;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationRequest")
public abstract class MedicationRequest extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private Reference priorPrescription;

    private Identifier groupIdentifier;

    private String status;

    private CodeableConcept statusReason;

    private String intent;

    private List<CodeableConcept> category;

    private String priority;

    private Boolean doNotPerform;

    private Reference subject;

    private Reference encounter;

    private List<Reference> supportingInformation;

    private OffsetDateTime authoredOn;

    private Reference requester;

    private CodeableConcept performerType;

    private Reference recorder;

    private CodeableConcept courseOfTherapyType;

    private List<Reference> insurance;

    private List<Annotation> note;

    private Substitution substitution;

    private List<Reference> eventHistory;

    public abstract DispenseRequest getDispenseRequest();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Substitution extends BackboneElement {
        private Boolean allowedBoolean;

        private CodeableConcept allowedCodeableConcept;

        private CodeableConcept reason;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class DispenseRequest extends BackboneElement {
        private InitialFill initialFill;

        private Duration dispenseInterval;

        private Period validityPeriod;

        private Integer numberOfRepeatsAllowed;

        private Quantity quantity;

        private Duration expectedSupplyDuration;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class InitialFill extends BackboneElement {
            private Quantity quantity;

            private Duration duration;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationRequest", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "statusReason",
        "intent",
        "category",
        "priority",
        "doNotPerform",
        "reportedBoolean",
        "reportedReference",
        "medicationCodeableConcept",
        "medicationReference",
        "subject",
        "encounter",
        "supportingInformation",
        "authoredOn",
        "requester",
        "performer",
        "performerType",
        "recorder",
        "reasonCode",
        "reasonReference",
        "instantiatesCanonical",
        "instantiatesUri",
        "basedOn",
        "groupIdentifier",
        "courseOfTherapyType",
        "insurance",
        "note",
        "dosageInstruction",
        "dispenseRequest",
        "substitution",
        "priorPrescription",
        "detectedIssue",
        "eventHistory"
    })
    public static class R4 extends MedicationRequest {
        private Boolean reportedBoolean;

        private Reference reportedReference;

        private CodeableConcept medicationCodeableConcept;

        private Reference medicationReference;

        private Reference performer;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private List<String> instantiatesCanonical;

        private List<String> instantiatesUri;

        private List<Dosage.R4> dosageInstruction;

        private DispenseRequest dispenseRequest;

        private List<Reference> detectedIssue;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R4 setPriorPrescription(Reference priorPrescription) {
            super.setPriorPrescription(priorPrescription);
            return this;
        }

        @Override
        public R4 setGroupIdentifier(Identifier groupIdentifier) {
            super.setGroupIdentifier(groupIdentifier);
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
        public R4 setIntent(String intent) {
            super.setIntent(intent);
            return this;
        }

        @Override
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setPriority(String priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R4 setDoNotPerform(Boolean doNotPerform) {
            super.setDoNotPerform(doNotPerform);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R4 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
            return this;
        }

        @Override
        public R4 setAuthoredOn(OffsetDateTime authoredOn) {
            super.setAuthoredOn(authoredOn);
            return this;
        }

        @Override
        public R4 setRequester(Reference requester) {
            super.setRequester(requester);
            return this;
        }

        @Override
        public R4 setPerformerType(CodeableConcept performerType) {
            super.setPerformerType(performerType);
            return this;
        }

        @Override
        public R4 setRecorder(Reference recorder) {
            super.setRecorder(recorder);
            return this;
        }

        @Override
        public R4 setCourseOfTherapyType(CodeableConcept courseOfTherapyType) {
            super.setCourseOfTherapyType(courseOfTherapyType);
            return this;
        }

        @Override
        public R4 setInsurance(List<Reference> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setSubstitution(Substitution substitution) {
            super.setSubstitution(substitution);
            return this;
        }

        @Override
        public R4 setEventHistory(List<Reference> eventHistory) {
            super.setEventHistory(eventHistory);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "initialFill",
            "dispenseInterval",
            "validityPeriod",
            "numberOfRepeatsAllowed",
            "quantity",
            "expectedSupplyDuration",
            "performer"
        })
        public static class DispenseRequest extends MedicationRequest.DispenseRequest {
            private Reference performer;

            @Override
            public DispenseRequest setInitialFill(MedicationRequest.DispenseRequest.InitialFill initialFill) {
                super.setInitialFill(initialFill);
                return this;
            }

            @Override
            public DispenseRequest setDispenseInterval(Duration dispenseInterval) {
                super.setDispenseInterval(dispenseInterval);
                return this;
            }

            @Override
            public DispenseRequest setValidityPeriod(Period validityPeriod) {
                super.setValidityPeriod(validityPeriod);
                return this;
            }

            @Override
            public DispenseRequest setNumberOfRepeatsAllowed(Integer numberOfRepeatsAllowed) {
                super.setNumberOfRepeatsAllowed(numberOfRepeatsAllowed);
                return this;
            }

            @Override
            public DispenseRequest setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public DispenseRequest setExpectedSupplyDuration(Duration expectedSupplyDuration) {
                super.setExpectedSupplyDuration(expectedSupplyDuration);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationRequest", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "basedOn",
        "priorPrescription",
        "groupIdentifier",
        "status",
        "statusReason",
        "statusChanged",
        "intent",
        "category",
        "priority",
        "doNotPerform",
        "medication",
        "subject",
        "informationSource",
        "encounter",
        "supportingInformation",
        "authoredOn",
        "requester",
        "reported",
        "performerType",
        "performer",
        "device",
        "recorder",
        "reason",
        "courseOfTherapyType",
        "insurance",
        "note",
        "renderedDosageInstruction",
        "effectiveDosePeriod",
        "dosageInstruction",
        "dispenseRequest",
        "substitution",
        "eventHistory"
    })
    public static class R5 extends MedicationRequest {
        private OffsetDateTime statusChanged;

        private CodeableReference medication;

        private List<Reference> informationSource;

        private Boolean reported;

        private List<Reference> performer;

        private List<CodeableReference> device;

        private List<CodeableReference> reason;

        private String renderedDosageInstruction;

        private Period effectiveDosePeriod;

        private List<Dosage> dosageInstruction;

        private DispenseRequest dispenseRequest;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R5 setPriorPrescription(Reference priorPrescription) {
            super.setPriorPrescription(priorPrescription);
            return this;
        }

        @Override
        public R5 setGroupIdentifier(Identifier groupIdentifier) {
            super.setGroupIdentifier(groupIdentifier);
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
        public R5 setIntent(String intent) {
            super.setIntent(intent);
            return this;
        }

        @Override
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setPriority(String priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R5 setDoNotPerform(Boolean doNotPerform) {
            super.setDoNotPerform(doNotPerform);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R5 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
            return this;
        }

        @Override
        public R5 setAuthoredOn(OffsetDateTime authoredOn) {
            super.setAuthoredOn(authoredOn);
            return this;
        }

        @Override
        public R5 setRequester(Reference requester) {
            super.setRequester(requester);
            return this;
        }

        @Override
        public R5 setPerformerType(CodeableConcept performerType) {
            super.setPerformerType(performerType);
            return this;
        }

        @Override
        public R5 setRecorder(Reference recorder) {
            super.setRecorder(recorder);
            return this;
        }

        @Override
        public R5 setCourseOfTherapyType(CodeableConcept courseOfTherapyType) {
            super.setCourseOfTherapyType(courseOfTherapyType);
            return this;
        }

        @Override
        public R5 setInsurance(List<Reference> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setSubstitution(Substitution substitution) {
            super.setSubstitution(substitution);
            return this;
        }

        @Override
        public R5 setEventHistory(List<Reference> eventHistory) {
            super.setEventHistory(eventHistory);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "initialFill",
            "dispenseInterval",
            "validityPeriod",
            "numberOfRepeatsAllowed",
            "quantity",
            "expectedSupplyDuration",
            "dispenser",
            "dispenserInstruction",
            "doseAdministrationAid"
        })
        public static class DispenseRequest extends MedicationRequest.DispenseRequest {
            private Reference dispenser;

            private List<Annotation> dispenserInstruction;

            private CodeableConcept doseAdministrationAid;

            @Override
            public DispenseRequest setInitialFill(MedicationRequest.DispenseRequest.InitialFill initialFill) {
                super.setInitialFill(initialFill);
                return this;
            }

            @Override
            public DispenseRequest setDispenseInterval(Duration dispenseInterval) {
                super.setDispenseInterval(dispenseInterval);
                return this;
            }

            @Override
            public DispenseRequest setValidityPeriod(Period validityPeriod) {
                super.setValidityPeriod(validityPeriod);
                return this;
            }

            @Override
            public DispenseRequest setNumberOfRepeatsAllowed(Integer numberOfRepeatsAllowed) {
                super.setNumberOfRepeatsAllowed(numberOfRepeatsAllowed);
                return this;
            }

            @Override
            public DispenseRequest setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public DispenseRequest setExpectedSupplyDuration(Duration expectedSupplyDuration) {
                super.setExpectedSupplyDuration(expectedSupplyDuration);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationRequest", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "priorPrescription",
        "groupIdentifier",
        "status",
        "statusReason",
        "statusChanged",
        "intent",
        "category",
        "priority",
        "doNotPerform",
        "medication",
        "subject",
        "informationSource",
        "encounter",
        "supportingInformation",
        "authoredOn",
        "requester",
        "isRecordOfRequest",
        "performerType",
        "performer",
        "device",
        "recorder",
        "reason",
        "courseOfTherapyType",
        "insurance",
        "note",
        "effectiveTimingDuration",
        "effectiveTimingRange",
        "effectiveTimingPeriod",
        "dosageInstruction",
        "dispenseRequest",
        "substitution",
        "eventHistory"
    })
    public static class R6 extends MedicationRequest {
        private OffsetDateTime statusChanged;

        private CodeableReference medication;

        private List<Reference> informationSource;

        private Boolean isRecordOfRequest;

        private List<Reference> performer;

        private List<CodeableReference> device;

        private List<CodeableReference> reason;

        private Duration effectiveTimingDuration;

        private Range effectiveTimingRange;

        private Period effectiveTimingPeriod;

        private DosageDetails dosageInstruction;

        private DispenseRequest dispenseRequest;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R6 setPriorPrescription(Reference priorPrescription) {
            super.setPriorPrescription(priorPrescription);
            return this;
        }

        @Override
        public R6 setGroupIdentifier(Identifier groupIdentifier) {
            super.setGroupIdentifier(groupIdentifier);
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
        public R6 setIntent(String intent) {
            super.setIntent(intent);
            return this;
        }

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setPriority(String priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R6 setDoNotPerform(Boolean doNotPerform) {
            super.setDoNotPerform(doNotPerform);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R6 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
            return this;
        }

        @Override
        public R6 setAuthoredOn(OffsetDateTime authoredOn) {
            super.setAuthoredOn(authoredOn);
            return this;
        }

        @Override
        public R6 setRequester(Reference requester) {
            super.setRequester(requester);
            return this;
        }

        @Override
        public R6 setPerformerType(CodeableConcept performerType) {
            super.setPerformerType(performerType);
            return this;
        }

        @Override
        public R6 setRecorder(Reference recorder) {
            super.setRecorder(recorder);
            return this;
        }

        @Override
        public R6 setCourseOfTherapyType(CodeableConcept courseOfTherapyType) {
            super.setCourseOfTherapyType(courseOfTherapyType);
            return this;
        }

        @Override
        public R6 setInsurance(List<Reference> insurance) {
            super.setInsurance(insurance);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setSubstitution(Substitution substitution) {
            super.setSubstitution(substitution);
            return this;
        }

        @Override
        public R6 setEventHistory(List<Reference> eventHistory) {
            super.setEventHistory(eventHistory);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "initialFill",
            "dispenseInterval",
            "validityPeriod",
            "numberOfRepeatsAllowed",
            "quantity",
            "expectedSupplyDuration",
            "dispenser",
            "dispenserInstruction",
            "doseAdministrationAid",
            "destination"
        })
        public static class DispenseRequest extends MedicationRequest.DispenseRequest {
            private Reference dispenser;

            private List<CodeableConcept> dispenserInstruction;

            private CodeableConcept doseAdministrationAid;

            private Reference destination;

            @Override
            public DispenseRequest setInitialFill(MedicationRequest.DispenseRequest.InitialFill initialFill) {
                super.setInitialFill(initialFill);
                return this;
            }

            @Override
            public DispenseRequest setDispenseInterval(Duration dispenseInterval) {
                super.setDispenseInterval(dispenseInterval);
                return this;
            }

            @Override
            public DispenseRequest setValidityPeriod(Period validityPeriod) {
                super.setValidityPeriod(validityPeriod);
                return this;
            }

            @Override
            public DispenseRequest setNumberOfRepeatsAllowed(Integer numberOfRepeatsAllowed) {
                super.setNumberOfRepeatsAllowed(numberOfRepeatsAllowed);
                return this;
            }

            @Override
            public DispenseRequest setQuantity(Quantity quantity) {
                super.setQuantity(quantity);
                return this;
            }

            @Override
            public DispenseRequest setExpectedSupplyDuration(Duration expectedSupplyDuration) {
                super.setExpectedSupplyDuration(expectedSupplyDuration);
                return this;
            }
        }
    }
}
