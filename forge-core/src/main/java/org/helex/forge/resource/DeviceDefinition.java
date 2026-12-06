package org.helex.forge.resource;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.ProdCharacteristic;
import org.helex.forge.datatype.ProductShelfLife;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceDefinition")
public abstract class DeviceDefinition extends DomainResource {
    private List<Identifier> identifier;

    private String modelNumber;

    private List<CodeableConcept> safety;

    private List<ProductShelfLife> shelfLifeStorage;

    private List<Annotation> note;

    private List<Material> material;

    public abstract List<? extends UdiDeviceIdentifier> getUdiDeviceIdentifier();

    public abstract List<? extends DeviceName> getDeviceName();

    public abstract List<? extends Property> getProperty();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Material extends BackboneElement {
        private CodeableConcept substance;

        private Boolean alternate;

        private Boolean allergenicIndicator;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class UdiDeviceIdentifier extends BackboneElement {
        private String deviceIdentifier;

        private String issuer;

        private String jurisdiction;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class DeviceName extends BackboneElement {
        private String name;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Property extends BackboneElement {
        private CodeableConcept type;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceDefinition", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "udiDeviceIdentifier",
        "manufacturerString",
        "manufacturerReference",
        "deviceName",
        "modelNumber",
        "type",
        "specialization",
        "version",
        "safety",
        "shelfLifeStorage",
        "physicalCharacteristics",
        "languageCode",
        "capability",
        "property",
        "owner",
        "contact",
        "url",
        "onlineInformation",
        "note",
        "quantity",
        "parentDevice",
        "material"
    })
    public static class R4 extends DeviceDefinition {
        private List<UdiDeviceIdentifier> udiDeviceIdentifier;

        private String manufacturerString;

        private Reference manufacturerReference;

        private List<DeviceName> deviceName;

        private CodeableConcept type;

        private List<Specialization> specialization;

        private List<String> version;

        private ProdCharacteristic physicalCharacteristics;

        private List<CodeableConcept> languageCode;

        private List<Capability> capability;

        private List<Property> property;

        private Reference owner;

        private List<ContactPoint> contact;

        private String url;

        private String onlineInformation;

        private Quantity quantity;

        private Reference parentDevice;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setModelNumber(String modelNumber) {
            super.setModelNumber(modelNumber);
            return this;
        }

        @Override
        public R4 setSafety(List<CodeableConcept> safety) {
            super.setSafety(safety);
            return this;
        }

        @Override
        public R4 setShelfLifeStorage(List<ProductShelfLife> shelfLifeStorage) {
            super.setShelfLifeStorage(shelfLifeStorage);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setMaterial(List<Material> material) {
            super.setMaterial(material);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"deviceIdentifier", "issuer", "jurisdiction"})
        public static class UdiDeviceIdentifier extends DeviceDefinition.UdiDeviceIdentifier {
            @Override
            public UdiDeviceIdentifier setDeviceIdentifier(String deviceIdentifier) {
                super.setDeviceIdentifier(deviceIdentifier);
                return this;
            }

            @Override
            public UdiDeviceIdentifier setIssuer(String issuer) {
                super.setIssuer(issuer);
                return this;
            }

            @Override
            public UdiDeviceIdentifier setJurisdiction(String jurisdiction) {
                super.setJurisdiction(jurisdiction);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "type"})
        public static class DeviceName extends DeviceDefinition.DeviceName {
            private String type;

            @Override
            public DeviceName setName(String name) {
                super.setName(name);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Specialization extends BackboneElement {
            private String systemType;

            private String version;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Capability extends BackboneElement {
            private CodeableConcept type;

            private List<CodeableConcept> description;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"type", "valueQuantity", "valueCode"})
        public static class Property extends DeviceDefinition.Property {
            private List<Quantity> valueQuantity;

            private List<CodeableConcept> valueCode;

            @Override
            public Property setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "description",
        "identifier",
        "udiDeviceIdentifier",
        "regulatoryIdentifier",
        "partNumber",
        "manufacturer",
        "deviceName",
        "modelNumber",
        "classification",
        "conformsTo",
        "hasPart",
        "packaging",
        "version",
        "safety",
        "shelfLifeStorage",
        "languageCode",
        "property",
        "owner",
        "contact",
        "link",
        "note",
        "material",
        "productionIdentifierInUDI",
        "guideline",
        "correctiveAction",
        "chargeItem"
    })
    public static class R5 extends DeviceDefinition {
        private String description;

        private List<UdiDeviceIdentifier> udiDeviceIdentifier;

        private List<RegulatoryIdentifier> regulatoryIdentifier;

        private String partNumber;

        private Reference manufacturer;

        private List<DeviceName> deviceName;

        private List<Classification> classification;

        private List<ConformsTo> conformsTo;

        private List<HasPart> hasPart;

        private List<Packaging> packaging;

        private List<Version> version;

        private List<CodeableConcept> languageCode;

        private List<Property> property;

        private Reference owner;

        private List<ContactPoint> contact;

        private List<Link> link;

        private List<String> productionIdentifierInUDI;

        private Guideline guideline;

        private CorrectiveAction correctiveAction;

        private List<ChargeItem> chargeItem;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setModelNumber(String modelNumber) {
            super.setModelNumber(modelNumber);
            return this;
        }

        @Override
        public R5 setSafety(List<CodeableConcept> safety) {
            super.setSafety(safety);
            return this;
        }

        @Override
        public R5 setShelfLifeStorage(List<ProductShelfLife> shelfLifeStorage) {
            super.setShelfLifeStorage(shelfLifeStorage);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setMaterial(List<Material> material) {
            super.setMaterial(material);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"deviceIdentifier", "issuer", "jurisdiction", "marketDistribution"})
        public static class UdiDeviceIdentifier extends DeviceDefinition.UdiDeviceIdentifier {
            private List<MarketDistribution> marketDistribution;

            @Override
            public UdiDeviceIdentifier setDeviceIdentifier(String deviceIdentifier) {
                super.setDeviceIdentifier(deviceIdentifier);
                return this;
            }

            @Override
            public UdiDeviceIdentifier setIssuer(String issuer) {
                super.setIssuer(issuer);
                return this;
            }

            @Override
            public UdiDeviceIdentifier setJurisdiction(String jurisdiction) {
                super.setJurisdiction(jurisdiction);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class MarketDistribution extends BackboneElement {
                private Period marketPeriod;

                private String subJurisdiction;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class RegulatoryIdentifier extends BackboneElement {
            private String type;

            private String deviceIdentifier;

            private String issuer;

            private String jurisdiction;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "type"})
        public static class DeviceName extends DeviceDefinition.DeviceName {
            private String type;

            @Override
            public DeviceName setName(String name) {
                super.setName(name);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Classification extends BackboneElement {
            private CodeableConcept type;

            private List<RelatedArtifact> justification;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ConformsTo extends BackboneElement {
            private CodeableConcept category;

            private CodeableConcept specification;

            private List<String> version;

            private List<RelatedArtifact> source;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class HasPart extends BackboneElement {
            private Reference reference;

            private Integer count;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Packaging extends BackboneElement {
            private Identifier identifier;

            private CodeableConcept type;

            private Integer count;

            private List<Distributor> distributor;

            private List<UdiDeviceIdentifier> udiDeviceIdentifier;

            private List<Packaging> packaging;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Distributor extends BackboneElement {
                private String name;

                private List<Reference> organizationReference;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Version extends BackboneElement {
            private CodeableConcept type;

            private Identifier component;

            private String value;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueQuantity",
            "valueCodeableConcept",
            "valueString",
            "valueBoolean",
            "valueInteger",
            "valueRange",
            "valueAttachment"
        })
        public static class Property extends DeviceDefinition.Property {
            private Quantity valueQuantity;

            private CodeableConcept valueCodeableConcept;

            private String valueString;

            private Boolean valueBoolean;

            private Integer valueInteger;

            private Range valueRange;

            private Attachment valueAttachment;

            @Override
            public Property setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Link extends BackboneElement {
            private Coding relation;

            private CodeableReference relatedDevice;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Guideline extends BackboneElement {
            private List<UsageContext> useContext;

            private String usageInstruction;

            private List<RelatedArtifact> relatedArtifact;

            private List<CodeableConcept> indication;

            private List<CodeableConcept> contraindication;

            private List<CodeableConcept> warning;

            private String intendedUse;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class CorrectiveAction extends BackboneElement {
            private Boolean recall;

            private String scope;

            private Period period;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ChargeItem extends BackboneElement {
            private CodeableReference chargeItemCode;

            private Quantity count;

            private Period effectivePeriod;

            private List<UsageContext> useContext;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DeviceDefinition", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "copyright",
        "copyrightLabel",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "partNumber",
        "manufacturer",
        "modelNumber",
        "udiDeviceIdentifier",
        "regulatoryIdentifier",
        "deviceName",
        "classification",
        "conformsTo",
        "hasPart",
        "packaging",
        "deviceVersion",
        "safety",
        "shelfLifeStorage",
        "outputLanguage",
        "property",
        "link",
        "note",
        "material",
        "additive",
        "productionIdentifierInUDI",
        "guideline",
        "correctiveAction",
        "chargeItem"
    })
    public static class R6 extends DeviceDefinition {
        private String url;

        private String version;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String name;

        private String title;

        private String status;

        private Boolean experimental;

        private OffsetDateTime date;

        private String publisher;

        private List<ContactDetail> contact;

        private String description;

        private List<UsageContext> useContext;

        private List<CodeableConcept> jurisdiction;

        private String purpose;

        private String copyright;

        private String copyrightLabel;

        private LocalDate approvalDate;

        private LocalDate lastReviewDate;

        private Period effectivePeriod;

        private String partNumber;

        private Reference manufacturer;

        private List<UdiDeviceIdentifier> udiDeviceIdentifier;

        private List<RegulatoryIdentifier> regulatoryIdentifier;

        private List<DeviceName> deviceName;

        private List<Classification> classification;

        private List<ConformsTo> conformsTo;

        private List<HasPart> hasPart;

        private List<Packaging> packaging;

        private List<DeviceVersion> deviceVersion;

        private List<String> outputLanguage;

        private List<Property> property;

        private List<Link> link;

        private List<Additive> additive;

        private List<CodeableConcept> productionIdentifierInUDI;

        private Guideline guideline;

        private CorrectiveAction correctiveAction;

        private List<ChargeItem> chargeItem;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setModelNumber(String modelNumber) {
            super.setModelNumber(modelNumber);
            return this;
        }

        @Override
        public R6 setSafety(List<CodeableConcept> safety) {
            super.setSafety(safety);
            return this;
        }

        @Override
        public R6 setShelfLifeStorage(List<ProductShelfLife> shelfLifeStorage) {
            super.setShelfLifeStorage(shelfLifeStorage);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setMaterial(List<Material> material) {
            super.setMaterial(material);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"deviceIdentifier", "issuer", "jurisdiction", "marketDistribution", "deviceIdentifierSystem"})
        public static class UdiDeviceIdentifier extends DeviceDefinition.UdiDeviceIdentifier {
            private List<MarketDistribution> marketDistribution;

            private String deviceIdentifierSystem;

            @Override
            public UdiDeviceIdentifier setDeviceIdentifier(String deviceIdentifier) {
                super.setDeviceIdentifier(deviceIdentifier);
                return this;
            }

            @Override
            public UdiDeviceIdentifier setIssuer(String issuer) {
                super.setIssuer(issuer);
                return this;
            }

            @Override
            public UdiDeviceIdentifier setJurisdiction(String jurisdiction) {
                super.setJurisdiction(jurisdiction);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class MarketDistribution extends BackboneElement {
                private Period marketPeriod;

                private String subJurisdiction;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class RegulatoryIdentifier extends BackboneElement {
            private CodeableConcept type;

            private String identifier;

            private String issuer;

            private String jurisdiction;

            private String identifierSystem;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "type"})
        public static class DeviceName extends DeviceDefinition.DeviceName {
            private CodeableConcept type;

            @Override
            public DeviceName setName(String name) {
                super.setName(name);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Classification extends BackboneElement {
            private CodeableConcept type;

            private List<RelatedArtifact> justification;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ConformsTo extends BackboneElement {
            private CodeableConcept category;

            private CodeableConcept specification;

            private List<String> version;

            private List<RelatedArtifact> source;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class HasPart extends BackboneElement {
            private String definitionCanonical;

            private CodeableConcept definitionCodeableConcept;

            private Integer count;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Packaging extends BackboneElement {
            private List<Identifier> identifier;

            private CodeableConcept type;

            private Integer count;

            private List<Distributor> distributor;

            private List<UdiDeviceIdentifier> udiDeviceIdentifier;

            private List<Packaging> packaging;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Distributor extends BackboneElement {
                private String name;

                private List<Reference> organizationReference;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class DeviceVersion extends BackboneElement {
            private CodeableConcept type;

            private Identifier component;

            private String value;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "type",
            "valueQuantity",
            "valueCodeableConcept",
            "valueString",
            "valueBoolean",
            "valueInteger",
            "valueRange",
            "valueAttachment"
        })
        public static class Property extends DeviceDefinition.Property {
            private Quantity valueQuantity;

            private CodeableConcept valueCodeableConcept;

            private String valueString;

            private Boolean valueBoolean;

            private Integer valueInteger;

            private Range valueRange;

            private Attachment valueAttachment;

            @Override
            public Property setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Link extends BackboneElement {
            private Coding relation;

            private String relatedDeviceCanonical;

            private CodeableConcept relatedDeviceCodeableConcept;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Additive extends BackboneElement {
            private CodeableReference type;

            private Quantity quantity;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Guideline extends BackboneElement {
            private List<UsageContext> useContext;

            private String usageInstruction;

            private List<RelatedArtifact> relatedArtifact;

            private List<CodeableConcept> indication;

            private List<CodeableConcept> contraindication;

            private List<CodeableConcept> warning;

            private String intendedUse;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class CorrectiveAction extends BackboneElement {
            private Boolean recall;

            private String scope;

            private Period period;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ChargeItem extends BackboneElement {
            private CodeableReference chargeItemCode;

            private Quantity count;

            private Period effectivePeriod;

            private List<UsageContext> useContext;
        }
    }
}
