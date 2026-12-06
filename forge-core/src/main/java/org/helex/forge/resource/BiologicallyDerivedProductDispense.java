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
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/BiologicallyDerivedProductDispense")
public abstract class BiologicallyDerivedProductDispense extends DomainResource {
    private List<Identifier> identifier;

    private List<Reference> basedOn;

    private List<Reference> partOf;

    private String status;

    private CodeableConcept originRelationshipType;

    private Reference product;

    private Reference patient;

    private CodeableConcept matchStatus;

    private List<Performer> performer;

    private Reference location;

    private Quantity quantity;

    private OffsetDateTime preparedDate;

    private OffsetDateTime whenHandedOver;

    private Reference destination;

    private List<Annotation> note;

    private String usageInstruction;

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
    @TypeForged(
            url = "http://hl7.org/fhir/StructureDefinition/BiologicallyDerivedProductDispense",
            fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "basedOn",
        "partOf",
        "status",
        "originRelationshipType",
        "product",
        "patient",
        "matchStatus",
        "performer",
        "location",
        "quantity",
        "preparedDate",
        "whenHandedOver",
        "destination",
        "note",
        "usageInstruction"
    })
    public static class R5 extends BiologicallyDerivedProductDispense {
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
        public R5 setOriginRelationshipType(CodeableConcept originRelationshipType) {
            super.setOriginRelationshipType(originRelationshipType);
            return this;
        }

        @Override
        public R5 setProduct(Reference product) {
            super.setProduct(product);
            return this;
        }

        @Override
        public R5 setPatient(Reference patient) {
            super.setPatient(patient);
            return this;
        }

        @Override
        public R5 setMatchStatus(CodeableConcept matchStatus) {
            super.setMatchStatus(matchStatus);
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
        public R5 setQuantity(Quantity quantity) {
            super.setQuantity(quantity);
            return this;
        }

        @Override
        public R5 setPreparedDate(OffsetDateTime preparedDate) {
            super.setPreparedDate(preparedDate);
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
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setUsageInstruction(String usageInstruction) {
            super.setUsageInstruction(usageInstruction);
            return this;
        }
    }
}
