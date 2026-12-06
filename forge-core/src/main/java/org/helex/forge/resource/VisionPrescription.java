package org.helex.forge.resource;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/VisionPrescription")
public abstract class VisionPrescription extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private OffsetDateTime created;

    private Reference patient;

    private Reference encounter;

    private OffsetDateTime dateWritten;

    private Reference prescriber;

    private List<LensSpecification> lensSpecification;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class LensSpecification extends BackboneElement {
        private CodeableConcept product;

        private String eye;

        private BigDecimal sphere;

        private BigDecimal cylinder;

        private Integer axis;

        private List<Prism> prism;

        private BigDecimal add;

        private BigDecimal power;

        private BigDecimal backCurve;

        private BigDecimal diameter;

        private Quantity duration;

        private String color;

        private String brand;

        private List<Annotation> note;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Prism extends BackboneElement {
            private BigDecimal amount;

            private String base;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/VisionPrescription", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "created",
        "patient",
        "encounter",
        "dateWritten",
        "prescriber",
        "lensSpecification"
    })
    public static class R4 extends VisionPrescription {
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
        public R4 setCreated(OffsetDateTime created) {
            super.setCreated(created);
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
        public R4 setDateWritten(OffsetDateTime dateWritten) {
            super.setDateWritten(dateWritten);
            return this;
        }

        @Override
        public R4 setPrescriber(Reference prescriber) {
            super.setPrescriber(prescriber);
            return this;
        }

        @Override
        public R4 setLensSpecification(List<LensSpecification> lensSpecification) {
            super.setLensSpecification(lensSpecification);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/VisionPrescription", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "created",
        "patient",
        "encounter",
        "dateWritten",
        "prescriber",
        "lensSpecification"
    })
    public static class R5 extends VisionPrescription {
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
        public R5 setCreated(OffsetDateTime created) {
            super.setCreated(created);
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
        public R5 setDateWritten(OffsetDateTime dateWritten) {
            super.setDateWritten(dateWritten);
            return this;
        }

        @Override
        public R5 setPrescriber(Reference prescriber) {
            super.setPrescriber(prescriber);
            return this;
        }

        @Override
        public R5 setLensSpecification(List<LensSpecification> lensSpecification) {
            super.setLensSpecification(lensSpecification);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/VisionPrescription", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "basedOn",
        "groupIdentifier",
        "status",
        "intent",
        "priority",
        "created",
        "patient",
        "encounter",
        "dateWritten",
        "effectiveEndDate",
        "prescriber",
        "lensSpecification"
    })
    public static class R6 extends VisionPrescription {
        private List<Reference> basedOn;

        private Identifier groupIdentifier;

        private String intent;

        private String priority;

        private OffsetDateTime effectiveEndDate;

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
        public R6 setCreated(OffsetDateTime created) {
            super.setCreated(created);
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
        public R6 setDateWritten(OffsetDateTime dateWritten) {
            super.setDateWritten(dateWritten);
            return this;
        }

        @Override
        public R6 setPrescriber(Reference prescriber) {
            super.setPrescriber(prescriber);
            return this;
        }

        @Override
        public R6 setLensSpecification(List<LensSpecification> lensSpecification) {
            super.setLensSpecification(lensSpecification);
            return this;
        }
    }
}
