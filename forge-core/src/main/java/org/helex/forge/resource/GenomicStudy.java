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
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/GenomicStudy")
public abstract class GenomicStudy extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private List<CodeableConcept> type;

    private Reference subject;

    private Reference encounter;

    private OffsetDateTime startDate;

    private List<Reference> basedOn;

    private Reference referrer;

    private List<Reference> interpreter;

    private List<CodeableReference> reason;

    private String instantiatesCanonical;

    private String instantiatesUri;

    private List<Annotation> note;

    private String description;

    private List<Analysis> analysis;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Analysis extends BackboneElement {
        private List<Identifier> identifier;

        private List<CodeableConcept> methodType;

        private List<CodeableConcept> changeType;

        private CodeableConcept genomeBuild;

        private String instantiatesCanonical;

        private String instantiatesUri;

        private String title;

        private List<Reference> focus;

        private List<Reference> specimen;

        private OffsetDateTime date;

        private List<Annotation> note;

        private Reference protocolPerformed;

        private List<Reference> regionsStudied;

        private List<Reference> regionsCalled;

        private List<Input> input;

        private List<Output> output;

        private List<Performer> performer;

        private List<Device> device;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Input extends BackboneElement {
            private Reference file;

            private CodeableConcept type;

            private Identifier generatedByIdentifier;

            private Reference generatedByReference;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Output extends BackboneElement {
            private Reference file;

            private CodeableConcept type;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Performer extends BackboneElement {
            private Reference actor;

            private CodeableConcept role;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Device extends BackboneElement {
            private Reference device;

            private CodeableConcept function;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/GenomicStudy", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "type",
        "subject",
        "encounter",
        "startDate",
        "basedOn",
        "referrer",
        "interpreter",
        "reason",
        "instantiatesCanonical",
        "instantiatesUri",
        "note",
        "description",
        "analysis"
    })
    public static class R5 extends GenomicStudy {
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
        public R5 setType(List<CodeableConcept> type) {
            super.setType(type);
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
        public R5 setStartDate(OffsetDateTime startDate) {
            super.setStartDate(startDate);
            return this;
        }

        @Override
        public R5 setBasedOn(List<Reference> basedOn) {
            super.setBasedOn(basedOn);
            return this;
        }

        @Override
        public R5 setReferrer(Reference referrer) {
            super.setReferrer(referrer);
            return this;
        }

        @Override
        public R5 setInterpreter(List<Reference> interpreter) {
            super.setInterpreter(interpreter);
            return this;
        }

        @Override
        public R5 setReason(List<CodeableReference> reason) {
            super.setReason(reason);
            return this;
        }

        @Override
        public R5 setInstantiatesCanonical(String instantiatesCanonical) {
            super.setInstantiatesCanonical(instantiatesCanonical);
            return this;
        }

        @Override
        public R5 setInstantiatesUri(String instantiatesUri) {
            super.setInstantiatesUri(instantiatesUri);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setAnalysis(List<Analysis> analysis) {
            super.setAnalysis(analysis);
            return this;
        }
    }
}
