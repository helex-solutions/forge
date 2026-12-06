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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceAssociation")
public abstract class DeviceAssociation extends DomainResource {
    private List<Identifier> identifier;

    private Reference device;

    private Reference subject;

    private Period period;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceAssociation", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "device",
        "category",
        "status",
        "statusReason",
        "subject",
        "bodyStructure",
        "period",
        "operation"
    })
    public static class R5 extends DeviceAssociation {
        private List<CodeableConcept> category;

        private CodeableConcept status;

        private List<CodeableConcept> statusReason;

        private Reference bodyStructure;

        private List<Operation> operation;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setDevice(Reference device) {
            super.setDevice(device);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Operation extends BackboneElement {
            private CodeableConcept status;

            private List<Reference> operator;

            private Period period;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceAssociation", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "device",
        "relationship",
        "status",
        "statusReason",
        "relationshipStatus",
        "subject",
        "focus",
        "bodyStructure",
        "period"
    })
    public static class R6 extends DeviceAssociation {
        private CodeableConcept relationship;

        private String status;

        private CodeableConcept statusReason;

        private CodeableConcept relationshipStatus;

        private Reference focus;

        private List<CodeableReference> bodyStructure;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setDevice(Reference device) {
            super.setDevice(device);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }
    }
}
