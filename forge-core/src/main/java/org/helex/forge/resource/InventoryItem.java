package org.helex.forge.resource;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Address;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/InventoryItem")
public abstract class InventoryItem extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private List<CodeableConcept> category;

    private List<CodeableConcept> code;

    private List<Name> name;

    private List<ResponsibleOrganization> responsibleOrganization;

    private Description description;

    private List<CodeableConcept> inventoryStatus;

    private CodeableConcept baseUnit;

    private Quantity netContent;

    private List<Association> association;

    private List<Characteristic> characteristic;

    private Instance instance;

    private Reference productReference;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Name extends BackboneElement {
        private Coding nameType;

        private String language;

        private String name;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ResponsibleOrganization extends BackboneElement {
        private CodeableConcept role;

        private Reference organization;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Description extends BackboneElement {
        private String language;

        private String description;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Association extends BackboneElement {
        private CodeableConcept associationType;

        private Reference relatedItem;

        private Ratio quantity;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Characteristic extends BackboneElement {
        private CodeableConcept characteristicType;

        private String valueString;

        private Integer valueInteger;

        private BigDecimal valueDecimal;

        private Boolean valueBoolean;

        private String valueUrl;

        private OffsetDateTime valueDateTime;

        private Quantity valueQuantity;

        private Range valueRange;

        private Ratio valueRatio;

        private Annotation valueAnnotation;

        private Address valueAddress;

        private Duration valueDuration;

        private CodeableConcept valueCodeableConcept;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Instance extends BackboneElement {
        private List<Identifier> identifier;

        private String lotNumber;

        private OffsetDateTime expiry;

        private Reference subject;

        private Reference location;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/InventoryItem", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "category",
        "code",
        "name",
        "responsibleOrganization",
        "description",
        "inventoryStatus",
        "baseUnit",
        "netContent",
        "association",
        "characteristic",
        "instance",
        "productReference"
    })
    public static class R5 extends InventoryItem {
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
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setCode(List<CodeableConcept> code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setName(List<Name> name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setResponsibleOrganization(List<ResponsibleOrganization> responsibleOrganization) {
            super.setResponsibleOrganization(responsibleOrganization);
            return this;
        }

        @Override
        public R5 setDescription(Description description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setInventoryStatus(List<CodeableConcept> inventoryStatus) {
            super.setInventoryStatus(inventoryStatus);
            return this;
        }

        @Override
        public R5 setBaseUnit(CodeableConcept baseUnit) {
            super.setBaseUnit(baseUnit);
            return this;
        }

        @Override
        public R5 setNetContent(Quantity netContent) {
            super.setNetContent(netContent);
            return this;
        }

        @Override
        public R5 setAssociation(List<Association> association) {
            super.setAssociation(association);
            return this;
        }

        @Override
        public R5 setCharacteristic(List<Characteristic> characteristic) {
            super.setCharacteristic(characteristic);
            return this;
        }

        @Override
        public R5 setInstance(Instance instance) {
            super.setInstance(instance);
            return this;
        }

        @Override
        public R5 setProductReference(Reference productReference) {
            super.setProductReference(productReference);
            return this;
        }
    }
}
