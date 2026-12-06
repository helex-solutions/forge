package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Schedule")
public abstract class Schedule extends DomainResource {
    private List<Identifier> identifier;

    private Boolean active;

    private List<CodeableConcept> serviceCategory;

    private List<CodeableConcept> specialty;

    private List<Reference> actor;

    private Period planningHorizon;

    private String comment;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Schedule", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "active",
        "serviceCategory",
        "serviceType",
        "specialty",
        "actor",
        "planningHorizon",
        "comment"
    })
    public static class R4 extends Schedule {
        private List<CodeableConcept> serviceType;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R4 setServiceCategory(List<CodeableConcept> serviceCategory) {
            super.setServiceCategory(serviceCategory);
            return this;
        }

        @Override
        public R4 setSpecialty(List<CodeableConcept> specialty) {
            super.setSpecialty(specialty);
            return this;
        }

        @Override
        public R4 setActor(List<Reference> actor) {
            super.setActor(actor);
            return this;
        }

        @Override
        public R4 setPlanningHorizon(Period planningHorizon) {
            super.setPlanningHorizon(planningHorizon);
            return this;
        }

        @Override
        public R4 setComment(String comment) {
            super.setComment(comment);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Schedule", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "active",
        "serviceCategory",
        "serviceType",
        "specialty",
        "name",
        "actor",
        "planningHorizon",
        "comment"
    })
    public static class R5 extends Schedule {
        private List<CodeableReference> serviceType;

        private String name;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R5 setServiceCategory(List<CodeableConcept> serviceCategory) {
            super.setServiceCategory(serviceCategory);
            return this;
        }

        @Override
        public R5 setSpecialty(List<CodeableConcept> specialty) {
            super.setSpecialty(specialty);
            return this;
        }

        @Override
        public R5 setActor(List<Reference> actor) {
            super.setActor(actor);
            return this;
        }

        @Override
        public R5 setPlanningHorizon(Period planningHorizon) {
            super.setPlanningHorizon(planningHorizon);
            return this;
        }

        @Override
        public R5 setComment(String comment) {
            super.setComment(comment);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Schedule", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "active",
        "serviceCategory",
        "serviceType",
        "specialty",
        "name",
        "actor",
        "planningHorizon",
        "comment"
    })
    public static class R6 extends Schedule {
        private List<CodeableReference> serviceType;

        private String name;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setActive(Boolean active) {
            super.setActive(active);
            return this;
        }

        @Override
        public R6 setServiceCategory(List<CodeableConcept> serviceCategory) {
            super.setServiceCategory(serviceCategory);
            return this;
        }

        @Override
        public R6 setSpecialty(List<CodeableConcept> specialty) {
            super.setSpecialty(specialty);
            return this;
        }

        @Override
        public R6 setActor(List<Reference> actor) {
            super.setActor(actor);
            return this;
        }

        @Override
        public R6 setPlanningHorizon(Period planningHorizon) {
            super.setPlanningHorizon(planningHorizon);
            return this;
        }

        @Override
        public R6 setComment(String comment) {
            super.setComment(comment);
            return this;
        }
    }
}
