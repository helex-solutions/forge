package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.DataRequirement;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/GuidanceResponse")
public abstract class GuidanceResponse extends DomainResource {
    private Identifier requestIdentifier;

    private List<Identifier> identifier;

    private String moduleUri;

    private String moduleCanonical;

    private CodeableConcept moduleCodeableConcept;

    private String status;

    private Reference subject;

    private Reference encounter;

    private OffsetDateTime occurrenceDateTime;

    private Reference performer;

    private List<Annotation> note;

    private Reference outputParameters;

    private List<DataRequirement> dataRequirement;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/GuidanceResponse", fhirVersion = "4.0.1")
    @ElementOrder({
        "requestIdentifier",
        "identifier",
        "moduleUri",
        "moduleCanonical",
        "moduleCodeableConcept",
        "status",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "performer",
        "reasonCode",
        "reasonReference",
        "note",
        "evaluationMessage",
        "outputParameters",
        "result",
        "dataRequirement"
    })
    public static class R4 extends GuidanceResponse {
        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

        private List<Reference> evaluationMessage;

        private Reference result;

        @Override
        public R4 setRequestIdentifier(Identifier requestIdentifier) {
            super.setRequestIdentifier(requestIdentifier);
            return this;
        }

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setModuleUri(String moduleUri) {
            super.setModuleUri(moduleUri);
            return this;
        }

        @Override
        public R4 setModuleCanonical(String moduleCanonical) {
            super.setModuleCanonical(moduleCanonical);
            return this;
        }

        @Override
        public R4 setModuleCodeableConcept(CodeableConcept moduleCodeableConcept) {
            super.setModuleCodeableConcept(moduleCodeableConcept);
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
        public R4 setPerformer(Reference performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setOutputParameters(Reference outputParameters) {
            super.setOutputParameters(outputParameters);
            return this;
        }

        @Override
        public R4 setDataRequirement(List<DataRequirement> dataRequirement) {
            super.setDataRequirement(dataRequirement);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/GuidanceResponse", fhirVersion = "5.0.0")
    @ElementOrder({
        "requestIdentifier",
        "identifier",
        "moduleUri",
        "moduleCanonical",
        "moduleCodeableConcept",
        "status",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "performer",
        "reason",
        "note",
        "evaluationMessage",
        "outputParameters",
        "result",
        "dataRequirement"
    })
    public static class R5 extends GuidanceResponse {
        private List<CodeableReference> reason;

        private Reference evaluationMessage;

        private List<Reference> result;

        @Override
        public R5 setRequestIdentifier(Identifier requestIdentifier) {
            super.setRequestIdentifier(requestIdentifier);
            return this;
        }

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setModuleUri(String moduleUri) {
            super.setModuleUri(moduleUri);
            return this;
        }

        @Override
        public R5 setModuleCanonical(String moduleCanonical) {
            super.setModuleCanonical(moduleCanonical);
            return this;
        }

        @Override
        public R5 setModuleCodeableConcept(CodeableConcept moduleCodeableConcept) {
            super.setModuleCodeableConcept(moduleCodeableConcept);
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
        public R5 setPerformer(Reference performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setOutputParameters(Reference outputParameters) {
            super.setOutputParameters(outputParameters);
            return this;
        }

        @Override
        public R5 setDataRequirement(List<DataRequirement> dataRequirement) {
            super.setDataRequirement(dataRequirement);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/GuidanceResponse", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "requestIdentifier",
        "identifier",
        "moduleUri",
        "moduleCanonical",
        "moduleCodeableConcept",
        "topic",
        "status",
        "subject",
        "encounter",
        "occurrenceDateTime",
        "performer",
        "location",
        "reason",
        "note",
        "evaluationMessage",
        "inputParameters",
        "outputParameters",
        "indicator",
        "result",
        "dataRequirement"
    })
    public static class R6 extends GuidanceResponse {
        private List<CodeableConcept> topic;

        private Reference location;

        private List<CodeableReference> reason;

        private List<Reference> evaluationMessage;

        private Reference inputParameters;

        private CodeableConcept indicator;

        private List<Reference> result;

        @Override
        public R6 setRequestIdentifier(Identifier requestIdentifier) {
            super.setRequestIdentifier(requestIdentifier);
            return this;
        }

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setModuleUri(String moduleUri) {
            super.setModuleUri(moduleUri);
            return this;
        }

        @Override
        public R6 setModuleCanonical(String moduleCanonical) {
            super.setModuleCanonical(moduleCanonical);
            return this;
        }

        @Override
        public R6 setModuleCodeableConcept(CodeableConcept moduleCodeableConcept) {
            super.setModuleCodeableConcept(moduleCodeableConcept);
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
        public R6 setPerformer(Reference performer) {
            super.setPerformer(performer);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setOutputParameters(Reference outputParameters) {
            super.setOutputParameters(outputParameters);
            return this;
        }

        @Override
        public R6 setDataRequirement(List<DataRequirement> dataRequirement) {
            super.setDataRequirement(dataRequirement);
            return this;
        }
    }
}
