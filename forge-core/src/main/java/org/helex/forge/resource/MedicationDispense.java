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
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationDispense")
public abstract class MedicationDispense extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> partOf;

    private String status;

    private Reference subject;

    private List<Reference> supportingInformation;

    private List<Performer> performer;

    private Reference location;

    private List<Reference> authorizingPrescription;

    private CodeableConcept type;

    private Quantity quantity;

    private Quantity daysSupply;

    private OffsetDateTime whenPrepared;

    private OffsetDateTime whenHandedOver;

    private Reference destination;

    private List<Reference> receiver;

    private List<Annotation> note;

    private List<Reference> eventHistory;

    public abstract Substitution getSubstitution();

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
    public abstract static class Substitution extends BackboneElement {
        private Boolean wasSubstituted;

        private CodeableConcept type;

        private List<CodeableConcept> reason;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationDispense", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "partOf",
        "status",
        "statusReasonCodeableConcept",
        "statusReasonReference",
        "category",
        "medicationCodeableConcept",
        "medicationReference",
        "subject",
        "context",
        "supportingInformation",
        "performer",
        "location",
        "authorizingPrescription",
        "type",
        "quantity",
        "daysSupply",
        "whenPrepared",
        "whenHandedOver",
        "destination",
        "receiver",
        "note",
        "dosageInstruction",
        "substitution",
        "detectedIssue",
        "eventHistory"
    })
    public static class R4 extends MedicationDispense {
        private CodeableConcept statusReasonCodeableConcept;

        private Reference statusReasonReference;

        private CodeableConcept category;

        private CodeableConcept medicationCodeableConcept;

        private Reference medicationReference;

        private Reference context;

        private List<Dosage.R4> dosageInstruction;

        private Substitution substitution;

        private List<Reference> detectedIssue;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
            return this;
        }

        @Override
        public R4 setPerformer(List<Performer> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R4 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R4 setAuthorizingPrescription(List<Reference> authorizingPrescription) {
            super.setAuthorizingPrescription(authorizingPrescription);
            return this;
        }

        @Override
        public R4 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setQuantity(Quantity quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R4 setDaysSupply(Quantity daysSupply) {
            super.setDaysSupply(daysSupply);
            return this;
        }

        @Override
        public R4 setWhenPrepared(OffsetDateTime whenPrepared) {
            super.setWhenPrepared(whenPrepared);
            return this;
        }

        @Override
        public R4 setWhenHandedOver(OffsetDateTime whenHandedOver) {
            super.setWhenHandedOver(whenHandedOver);
            return this;
        }

        @Override
        public R4 setDestination(Reference destination) {
            super.setDestination(destination);
            return this;
        }

        @Override
        public R4 setReceiver(List<Reference> receiver) {
            super.setReceiver(receiver);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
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
        @ElementOrder({"wasSubstituted", "type", "reason", "responsibleParty"})
        public static class Substitution extends MedicationDispense.Substitution {
            private List<Reference> responsibleParty;

            @Override
            public Substitution setWasSubstituted(Boolean wasSubstituted) {
                super.setWasSubstituted(wasSubstituted);
                return this;
            }

            @Override
            public Substitution setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Substitution setReason(List<CodeableConcept> reason) {
                super.setReason(reason);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationDispense", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "status",
        "notPerformedReason",
        "statusChanged",
        "category",
        "medication",
        "subject",
        "encounter",
        "supportingInformation",
        "performer",
        "location",
        "authorizingPrescription",
        "type",
        "quantity",
        "daysSupply",
        "recorded",
        "whenPrepared",
        "whenHandedOver",
        "destination",
        "receiver",
        "note",
        "renderedDosageInstruction",
        "dosageInstruction",
        "substitution",
        "eventHistory"
    })
    public static class R5 extends MedicationDispense {
        private List<Reference> basedOn;

        private CodeableReference notPerformedReason;

        private OffsetDateTime statusChanged;

        private List<CodeableConcept> category;

        private CodeableReference medication;

        private Reference encounter;

        private OffsetDateTime recorded;

        private String renderedDosageInstruction;

        private List<Dosage> dosageInstruction;

        private Substitution substitution;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
            return this;
        }

        @Override
        public R5 setPerformer(List<Performer> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R5 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R5 setAuthorizingPrescription(List<Reference> authorizingPrescription) {
            super.setAuthorizingPrescription(authorizingPrescription);
            return this;
        }

        @Override
        public R5 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setQuantity(Quantity quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R5 setDaysSupply(Quantity daysSupply) {
            super.setDaysSupply(daysSupply);
            return this;
        }

        @Override
        public R5 setWhenPrepared(OffsetDateTime whenPrepared) {
            super.setWhenPrepared(whenPrepared);
            return this;
        }

        @Override
        public R5 setWhenHandedOver(OffsetDateTime whenHandedOver) {
            super.setWhenHandedOver(whenHandedOver);
            return this;
        }

        @Override
        public R5 setDestination(Reference destination) {
            super.setDestination(destination);
            return this;
        }

        @Override
        public R5 setReceiver(List<Reference> receiver) {
            super.setReceiver(receiver);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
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
        @ElementOrder({"wasSubstituted", "type", "reason", "responsibleParty"})
        public static class Substitution extends MedicationDispense.Substitution {
            private Reference responsibleParty;

            @Override
            public Substitution setWasSubstituted(Boolean wasSubstituted) {
                super.setWasSubstituted(wasSubstituted);
                return this;
            }

            @Override
            public Substitution setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Substitution setReason(List<CodeableConcept> reason) {
                super.setReason(reason);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MedicationDispense", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "status",
        "notPerformedReason",
        "statusChanged",
        "category",
        "medication",
        "subject",
        "encounter",
        "supportingInformation",
        "performer",
        "location",
        "authorizingPrescription",
        "type",
        "quantity",
        "daysSupply",
        "fillNumber",
        "recorded",
        "whenPrepared",
        "whenHandedOver",
        "destination",
        "receiver",
        "note",
        "dosageInstruction",
        "doseAdministrationAid",
        "substitution",
        "eventHistory"
    })
    public static class R6 extends MedicationDispense {
        private List<Reference> basedOn;

        private CodeableReference notPerformedReason;

        private OffsetDateTime statusChanged;

        private List<CodeableConcept> category;

        private CodeableReference medication;

        private Reference encounter;

        private Integer fillNumber;

        private OffsetDateTime recorded;

        private DosageDetails dosageInstruction;

        private CodeableConcept doseAdministrationAid;

        private Substitution substitution;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setSupportingInformation(List<Reference> supportingInformation) {
            super.setSupportingInformation(supportingInformation);
            return this;
        }

        @Override
        public R6 setPerformer(List<Performer> performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R6 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R6 setAuthorizingPrescription(List<Reference> authorizingPrescription) {
            super.setAuthorizingPrescription(authorizingPrescription);
            return this;
        }

        @Override
        public R6 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setQuantity(Quantity quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R6 setDaysSupply(Quantity daysSupply) {
            super.setDaysSupply(daysSupply);
            return this;
        }

        @Override
        public R6 setWhenPrepared(OffsetDateTime whenPrepared) {
            super.setWhenPrepared(whenPrepared);
            return this;
        }

        @Override
        public R6 setWhenHandedOver(OffsetDateTime whenHandedOver) {
            super.setWhenHandedOver(whenHandedOver);
            return this;
        }

        @Override
        public R6 setDestination(Reference destination) {
            super.setDestination(destination);
            return this;
        }

        @Override
        public R6 setReceiver(List<Reference> receiver) {
            super.setReceiver(receiver);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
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
        @ElementOrder({"wasSubstituted", "type", "reason", "responsibleParty"})
        public static class Substitution extends MedicationDispense.Substitution {
            private Reference responsibleParty;

            @Override
            public Substitution setWasSubstituted(Boolean wasSubstituted) {
                super.setWasSubstituted(wasSubstituted);
                return this;
            }

            @Override
            public Substitution setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Override
            public Substitution setReason(List<CodeableConcept> reason) {
                super.setReason(reason);
                return this;
            }
        }
    }
}
