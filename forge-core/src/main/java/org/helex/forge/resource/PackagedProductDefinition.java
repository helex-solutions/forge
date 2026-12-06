package org.helex.forge.resource;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.MarketingStatus;
import org.helex.forge.datatype.ProductShelfLife;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PackagedProductDefinition")
public abstract class PackagedProductDefinition extends DomainResource {
    private List<Identifier> identifier;

    private String name;

    private CodeableConcept type;

    private List<Reference> packageFor;

    private CodeableConcept status;

    private OffsetDateTime statusDate;

    private List<Quantity> containedItemQuantity;

    private String description;

    private List<LegalStatusOfSupply> legalStatusOfSupply;

    private List<MarketingStatus> marketingStatus;

    private Boolean copackagedIndicator;

    private List<Reference> manufacturer;

    private List<Reference> attachedDocument;

    private Packaging packaging;

    private List<Packaging.Property> characteristic;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class LegalStatusOfSupply extends BackboneElement {
        private CodeableConcept code;

        private CodeableConcept jurisdiction;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Packaging extends BackboneElement {
        private List<Identifier> identifier;

        private CodeableConcept type;

        private Boolean componentPart;

        private Integer quantity;

        private List<CodeableConcept> material;

        private List<CodeableConcept> alternateMaterial;

        private List<ProductShelfLife> shelfLifeStorage;

        private List<Reference> manufacturer;

        private List<Property> property;

        private List<ContainedItem> containedItem;

        private List<Packaging> packaging;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Property extends BackboneElement {
            private CodeableConcept type;

            private CodeableConcept valueCodeableConcept;

            private Quantity valueQuantity;

            private LocalDate valueDate;

            private Boolean valueBoolean;

            private Attachment valueAttachment;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ContainedItem extends BackboneElement {
            private CodeableReference item;

            private Quantity amount;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/PackagedProductDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "name",
        "type",
        "packageFor",
        "status",
        "statusDate",
        "containedItemQuantity",
        "description",
        "legalStatusOfSupply",
        "marketingStatus",
        "copackagedIndicator",
        "manufacturer",
        "attachedDocument",
        "packaging",
        "characteristic"
    })
    public static class R5 extends PackagedProductDefinition {
        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setPackageFor(List<Reference> packageFor) {
            super.setPackageFor(packageFor);
            return this;
        }

        @Override
        public R5 setStatus(CodeableConcept status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setStatusDate(OffsetDateTime statusDate) {
            super.setStatusDate(statusDate);
            return this;
        }

        @Override
        public R5 setContainedItemQuantity(List<Quantity> containedItemQuantity) {
            super.setContainedItemQuantity(containedItemQuantity);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setLegalStatusOfSupply(List<LegalStatusOfSupply> legalStatusOfSupply) {
            super.setLegalStatusOfSupply(legalStatusOfSupply);
            return this;
        }

        @Override
        public R5 setMarketingStatus(List<MarketingStatus> marketingStatus) {
            super.setMarketingStatus(marketingStatus);
            return this;
        }

        @Override
        public R5 setCopackagedIndicator(Boolean copackagedIndicator) {
            super.setCopackagedIndicator(copackagedIndicator);
            return this;
        }

        @Override
        public R5 setManufacturer(List<Reference> manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R5 setAttachedDocument(List<Reference> attachedDocument) {
            super.setAttachedDocument(attachedDocument);
            return this;
        }

        @Override
        public R5 setPackaging(Packaging packaging) {
            super.setPackaging(packaging);
            return this;
        }

        @Override
        public R5 setCharacteristic(List<Packaging.Property> characteristic) {
            super.setCharacteristic(characteristic);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(
            url = "http://hl7.org/fhir/StructureDefinition/PackagedProductDefinition",
            fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "name",
        "type",
        "packageFor",
        "status",
        "statusDate",
        "containedItemQuantity",
        "description",
        "legalStatusOfSupply",
        "marketingStatus",
        "copackagedIndicator",
        "manufacturer",
        "attachedDocument",
        "packaging",
        "characteristic"
    })
    public static class R6 extends PackagedProductDefinition {
        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setType(CodeableConcept type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setPackageFor(List<Reference> packageFor) {
            super.setPackageFor(packageFor);
            return this;
        }

        @Override
        public R6 setStatus(CodeableConcept status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setStatusDate(OffsetDateTime statusDate) {
            super.setStatusDate(statusDate);
            return this;
        }

        @Override
        public R6 setContainedItemQuantity(List<Quantity> containedItemQuantity) {
            super.setContainedItemQuantity(containedItemQuantity);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setLegalStatusOfSupply(List<LegalStatusOfSupply> legalStatusOfSupply) {
            super.setLegalStatusOfSupply(legalStatusOfSupply);
            return this;
        }

        @Override
        public R6 setMarketingStatus(List<MarketingStatus> marketingStatus) {
            super.setMarketingStatus(marketingStatus);
            return this;
        }

        @Override
        public R6 setCopackagedIndicator(Boolean copackagedIndicator) {
            super.setCopackagedIndicator(copackagedIndicator);
            return this;
        }

        @Override
        public R6 setManufacturer(List<Reference> manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R6 setAttachedDocument(List<Reference> attachedDocument) {
            super.setAttachedDocument(attachedDocument);
            return this;
        }

        @Override
        public R6 setPackaging(Packaging packaging) {
            super.setPackaging(packaging);
            return this;
        }

        @Override
        public R6 setCharacteristic(List<Packaging.Property> characteristic) {
            super.setCharacteristic(characteristic);
            return this;
        }
    }
}
