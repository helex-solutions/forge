package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceAlert")
public abstract class DeviceAlert extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> procedure;

    private String status;

    private List<CodeableConcept> category;

    private CodeableConcept type;

    private CodeableConcept priority;

    private CodeableConcept code;

    private Reference subject;

    private Reference encounter;

    private Period occurrence;

    private Reference device;

    private Boolean acknowledged;

    private Reference acknowledgedBy;

    private Reference location;

    private List<DerivedFrom> derivedFrom;

    private String label;

    private List<Signal> signal;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class DerivedFrom extends BackboneElement {
        private Reference observation;

        private Coding component;

        private Range limit;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Signal extends BackboneElement {
        private List<Identifier> identifier;

        private CodeableConcept activationState;

        private CodeableConcept presence;

        private CodeableReference annunciator;

        private CodeableConcept manifestation;

        private List<CodeableConcept> type;

        private Period period;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceAlert", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "procedure",
        "status",
        "category",
        "type",
        "priority",
        "code",
        "subject",
        "encounter",
        "occurrence",
        "device",
        "acknowledged",
        "acknowledgedBy",
        "location",
        "derivedFrom",
        "label",
        "signal"
    })
    public static class R6 extends DeviceAlert {
        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setProcedure(List<Reference> procedure) {
            super.setProcedure(procedure);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setPriority(CodeableConcept priority) {
            super.setPriority(priority);
            return this;
        }

        @Override
        public R6 setCode(CodeableConcept code) {
            super.setCode(code);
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
        public R6 setOccurrence(Period occurrence) {
            super.setOccurrence(occurrence);
            return this;
        }

        @Override
        public R6 setDevice(Reference device) {
            super.setDevice(device);
            return this;
        }

        @Override
        public R6 setAcknowledged(Boolean acknowledged) {
            super.setAcknowledged(acknowledged);
            return this;
        }

        @Override
        public R6 setAcknowledgedBy(Reference acknowledgedBy) {
            super.setAcknowledgedBy(acknowledgedBy);
            return this;
        }

        @Override
        public R6 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R6 setDerivedFrom(List<DerivedFrom> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Override
        public R6 setLabel(String label) {
            super.setLabel(label);
            return this;
        }

        @Override
        public R6 setSignal(List<Signal> signal) {
            super.setSignal(signal);
            return this;
        }
    }
}
