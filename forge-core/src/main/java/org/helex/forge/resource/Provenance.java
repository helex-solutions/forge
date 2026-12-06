package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Signature;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Provenance — tracks the source and processing history of a resource. Every write in
 * HelexEMR should emit a Provenance entry.
 *
 * <p>See https://hl7.org/fhir/provenance.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Provenance")
public abstract class Provenance extends DomainResource {

    private List<Reference> target;
    private Period occurredPeriod;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime occurredDateTime;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime recorded;

    private List<String> policy;
    private Reference location;
    private CodeableConcept activity;
    private List<Agent> agent;
    private List<Entity> entity;
    private List<Signature> signature;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Agent extends BackboneElement {
        private CodeableConcept type;
        private List<CodeableConcept> role;
        private Reference who;
        private Reference onBehalfOf;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Entity extends BackboneElement {
        private String role; // derivation | revision | quotation | source | removal
        private Reference what;
        private List<Agent> agent;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Provenance", fhirVersion = "4.0.1")
    @ElementOrder({
        "target",
        "occurredPeriod",
        "occurredDateTime",
        "recorded",
        "policy",
        "location",
        "reason",
        "activity",
        "agent",
        "entity",
        "signature"
    })
    public static class R4 extends Provenance {
        private List<CodeableConcept> reason;

        @Override
        public R4 setTarget(List<Reference> target) {
            super.setTarget(target);
            return this;
        }

        @Override
        public R4 setOccurredPeriod(Period occurredPeriod) {
            super.setOccurredPeriod(occurredPeriod);
            return this;
        }

        @Override
        public R4 setOccurredDateTime(OffsetDateTime occurredDateTime) {
            super.setOccurredDateTime(occurredDateTime);
            return this;
        }

        @Override
        public R4 setRecorded(OffsetDateTime recorded) {
            super.setRecorded(recorded);
            return this;
        }

        @Override
        public R4 setPolicy(List<String> policy) {
            super.setPolicy(policy);
            return this;
        }

        @Override
        public R4 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R4 setActivity(CodeableConcept activity) {
            super.setActivity(activity);
            return this;
        }

        @Override
        public R4 setAgent(List<Agent> agent) {
            super.setAgent(agent);
            return this;
        }

        @Override
        public R4 setEntity(List<Entity> entity) {
            super.setEntity(entity);
            return this;
        }

        @Override
        public R4 setSignature(List<Signature> signature) {
            super.setSignature(signature);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Provenance", fhirVersion = "5.0.0")
    @ElementOrder({
        "target",
        "occurredPeriod",
        "occurredDateTime",
        "recorded",
        "policy",
        "location",
        "authorization",
        "activity",
        "basedOn",
        "patient",
        "encounter",
        "agent",
        "entity",
        "signature"
    })
    public static class R5 extends Provenance {
        private List<CodeableReference> authorization;
        private List<Reference> basedOn;
        private Reference patient;
        private Reference encounter;

        @Override
        public R5 setTarget(List<Reference> target) {
            super.setTarget(target);
            return this;
        }

        @Override
        public R5 setOccurredPeriod(Period occurredPeriod) {
            super.setOccurredPeriod(occurredPeriod);
            return this;
        }

        @Override
        public R5 setOccurredDateTime(OffsetDateTime occurredDateTime) {
            super.setOccurredDateTime(occurredDateTime);
            return this;
        }

        @Override
        public R5 setRecorded(OffsetDateTime recorded) {
            super.setRecorded(recorded);
            return this;
        }

        @Override
        public R5 setPolicy(List<String> policy) {
            super.setPolicy(policy);
            return this;
        }

        @Override
        public R5 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R5 setActivity(CodeableConcept activity) {
            super.setActivity(activity);
            return this;
        }

        @Override
        public R5 setAgent(List<Agent> agent) {
            super.setAgent(agent);
            return this;
        }

        @Override
        public R5 setEntity(List<Entity> entity) {
            super.setEntity(entity);
            return this;
        }

        @Override
        public R5 setSignature(List<Signature> signature) {
            super.setSignature(signature);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Provenance", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "target",
        "occurredPeriod",
        "occurredDateTime",
        "recorded",
        "policy",
        "location",
        "authorization",
        "why",
        "activity",
        "basedOn",
        "patient",
        "encounter",
        "agent",
        "entity",
        "signature"
    })
    public static class R6 extends Provenance {
        private List<CodeableConcept> authorization;

        private String why;

        private List<Reference> basedOn;

        private Reference patient;

        private Reference encounter;

        @Override
        public R6 setTarget(List<Reference> target) {
            super.setTarget(target);
            return this;
        }

        @Override
        public R6 setOccurredPeriod(Period occurredPeriod) {
            super.setOccurredPeriod(occurredPeriod);
            return this;
        }

        @Override
        public R6 setOccurredDateTime(OffsetDateTime occurredDateTime) {
            super.setOccurredDateTime(occurredDateTime);
            return this;
        }

        @Override
        public R6 setRecorded(OffsetDateTime recorded) {
            super.setRecorded(recorded);
            return this;
        }

        @Override
        public R6 setPolicy(List<String> policy) {
            super.setPolicy(policy);
            return this;
        }

        @Override
        public R6 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R6 setActivity(CodeableConcept activity) {
            super.setActivity(activity);
            return this;
        }

        @Override
        public R6 setAgent(List<Agent> agent) {
            super.setAgent(agent);
            return this;
        }

        @Override
        public R6 setEntity(List<Entity> entity) {
            super.setEntity(entity);
            return this;
        }

        @Override
        public R6 setSignature(List<Signature> signature) {
            super.setSignature(signature);
            return this;
        }
    }
}
