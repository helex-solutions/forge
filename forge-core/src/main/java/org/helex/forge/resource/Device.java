package org.helex.forge.resource;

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
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.Count;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Device")
public abstract class Device extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private String manufacturer;

    private OffsetDateTime manufactureDate;

    private OffsetDateTime expirationDate;

    private String lotNumber;

    private String serialNumber;

    private String modelNumber;

    private String partNumber;

    private List<ContactPoint> contact;

    private Reference location;

    private List<Annotation> note;

    private List<CodeableConcept> safety;

    private Reference parent;

    public abstract List<? extends UdiCarrier> getUdiCarrier();

    public abstract List<? extends Property> getProperty();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class UdiCarrier extends BackboneElement {
        private String deviceIdentifier;

        private String issuer;

        private String jurisdiction;

        private String carrierAIDC;

        private String carrierHRF;

        private String entryType;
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Device", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "definition",
        "udiCarrier",
        "status",
        "statusReason",
        "distinctIdentifier",
        "manufacturer",
        "manufactureDate",
        "expirationDate",
        "lotNumber",
        "serialNumber",
        "deviceName",
        "modelNumber",
        "partNumber",
        "type",
        "specialization",
        "version",
        "property",
        "patient",
        "owner",
        "contact",
        "location",
        "url",
        "note",
        "safety",
        "parent"
    })
    public static class R4 extends Device {
        private Reference definition;

        private List<UdiCarrier> udiCarrier;

        private List<CodeableConcept> statusReason;

        private String distinctIdentifier;

        private List<DeviceName> deviceName;

        private CodeableConcept type;

        private List<Specialization> specialization;

        private List<Version> version;

        private List<Property> property;

        private Reference patient;

        private Reference owner;

        private String url;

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
        public R4 setManufacturer(String manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R4 setManufactureDate(OffsetDateTime manufactureDate) {
            super.setManufactureDate(manufactureDate);
            return this;
        }

        @Override
        public R4 setExpirationDate(OffsetDateTime expirationDate) {
            super.setExpirationDate(expirationDate);
            return this;
        }

        @Override
        public R4 setLotNumber(String lotNumber) {
            super.setLotNumber(lotNumber);
            return this;
        }

        @Override
        public R4 setSerialNumber(String serialNumber) {
            super.setSerialNumber(serialNumber);
            return this;
        }

        @Override
        public R4 setModelNumber(String modelNumber) {
            super.setModelNumber(modelNumber);
            return this;
        }

        @Override
        public R4 setPartNumber(String partNumber) {
            super.setPartNumber(partNumber);
            return this;
        }

        @Override
        public R4 setContact(List<ContactPoint> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R4 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R4 setSafety(List<CodeableConcept> safety) {
            super.setSafety(safety);
            return this;
        }

        @Override
        public R4 setParent(Reference parent) {
            super.setParent(parent);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"deviceIdentifier", "issuer", "jurisdiction", "carrierAIDC", "carrierHRF", "entryType"})
        public static class UdiCarrier extends Device.UdiCarrier {
            @Override
            public UdiCarrier setDeviceIdentifier(String deviceIdentifier) {
                super.setDeviceIdentifier(deviceIdentifier);
                return this;
            }

            @Override
            public UdiCarrier setIssuer(String issuer) {
                super.setIssuer(issuer);
                return this;
            }

            @Override
            public UdiCarrier setJurisdiction(String jurisdiction) {
                super.setJurisdiction(jurisdiction);
                return this;
            }

            @Override
            public UdiCarrier setCarrierAIDC(String carrierAIDC) {
                super.setCarrierAIDC(carrierAIDC);
                return this;
            }

            @Override
            public UdiCarrier setCarrierHRF(String carrierHRF) {
                super.setCarrierHRF(carrierHRF);
                return this;
            }

            @Override
            public UdiCarrier setEntryType(String entryType) {
                super.setEntryType(entryType);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class DeviceName extends BackboneElement {
            private String name;

            private String type;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Specialization extends BackboneElement {
            private CodeableConcept systemType;

            private String version;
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
        @ElementOrder({"type", "valueQuantity", "valueCode"})
        public static class Property extends Device.Property {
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Device", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "displayName",
        "definition",
        "udiCarrier",
        "status",
        "availabilityStatus",
        "biologicalSourceEvent",
        "manufacturer",
        "manufactureDate",
        "expirationDate",
        "lotNumber",
        "serialNumber",
        "name",
        "modelNumber",
        "partNumber",
        "category",
        "type",
        "version",
        "conformsTo",
        "property",
        "mode",
        "cycle",
        "duration",
        "owner",
        "contact",
        "location",
        "url",
        "endpoint",
        "gateway",
        "note",
        "safety",
        "parent"
    })
    public static class R5 extends Device {
        private String displayName;

        private CodeableReference definition;

        private List<UdiCarrier> udiCarrier;

        private CodeableConcept availabilityStatus;

        private Identifier biologicalSourceEvent;

        private List<Name> name;

        private List<CodeableConcept> category;

        private List<CodeableConcept> type;

        private List<Version> version;

        private List<ConformsTo> conformsTo;

        private List<Property> property;

        private CodeableConcept mode;

        private Count cycle;

        private Duration duration;

        private Reference owner;

        private String url;

        private List<Reference> endpoint;

        private List<CodeableReference> gateway;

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
        public R5 setManufacturer(String manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R5 setManufactureDate(OffsetDateTime manufactureDate) {
            super.setManufactureDate(manufactureDate);
            return this;
        }

        @Override
        public R5 setExpirationDate(OffsetDateTime expirationDate) {
            super.setExpirationDate(expirationDate);
            return this;
        }

        @Override
        public R5 setLotNumber(String lotNumber) {
            super.setLotNumber(lotNumber);
            return this;
        }

        @Override
        public R5 setSerialNumber(String serialNumber) {
            super.setSerialNumber(serialNumber);
            return this;
        }

        @Override
        public R5 setModelNumber(String modelNumber) {
            super.setModelNumber(modelNumber);
            return this;
        }

        @Override
        public R5 setPartNumber(String partNumber) {
            super.setPartNumber(partNumber);
            return this;
        }

        @Override
        public R5 setContact(List<ContactPoint> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R5 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R5 setSafety(List<CodeableConcept> safety) {
            super.setSafety(safety);
            return this;
        }

        @Override
        public R5 setParent(Reference parent) {
            super.setParent(parent);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"deviceIdentifier", "issuer", "jurisdiction", "carrierAIDC", "carrierHRF", "entryType"})
        public static class UdiCarrier extends Device.UdiCarrier {
            @Override
            public UdiCarrier setDeviceIdentifier(String deviceIdentifier) {
                super.setDeviceIdentifier(deviceIdentifier);
                return this;
            }

            @Override
            public UdiCarrier setIssuer(String issuer) {
                super.setIssuer(issuer);
                return this;
            }

            @Override
            public UdiCarrier setJurisdiction(String jurisdiction) {
                super.setJurisdiction(jurisdiction);
                return this;
            }

            @Override
            public UdiCarrier setCarrierAIDC(String carrierAIDC) {
                super.setCarrierAIDC(carrierAIDC);
                return this;
            }

            @Override
            public UdiCarrier setCarrierHRF(String carrierHRF) {
                super.setCarrierHRF(carrierHRF);
                return this;
            }

            @Override
            public UdiCarrier setEntryType(String entryType) {
                super.setEntryType(entryType);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Name extends BackboneElement {
            private String value;

            private String type;

            private Boolean display;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Version extends BackboneElement {
            private CodeableConcept type;

            private Identifier component;

            private OffsetDateTime installDate;

            private String value;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ConformsTo extends BackboneElement {
            private CodeableConcept category;

            private CodeableConcept specification;

            private String version;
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
        public static class Property extends Device.Property {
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
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Device", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "definition",
        "udiCarrier",
        "status",
        "availabilityStatus",
        "biologicalSourceEvent",
        "manufacturer",
        "manufactureDate",
        "expirationDate",
        "lotNumber",
        "serialNumber",
        "name",
        "modelNumber",
        "partNumber",
        "category",
        "type",
        "deviceVersion",
        "conformsTo",
        "property",
        "additive",
        "contact",
        "location",
        "note",
        "safety",
        "parent"
    })
    public static class R6 extends Device {
        private String definition;

        private List<UdiCarrier> udiCarrier;

        private CodeableConcept availabilityStatus;

        private Identifier biologicalSourceEvent;

        private List<Name> name;

        private List<CodeableConcept> category;

        private List<CodeableConcept> type;

        private List<DeviceVersion> deviceVersion;

        private List<ConformsTo> conformsTo;

        private List<Property> property;

        private List<Additive> additive;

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
        public R6 setManufacturer(String manufacturer) {
            super.setManufacturer(manufacturer);
            return this;
        }

        @Override
        public R6 setManufactureDate(OffsetDateTime manufactureDate) {
            super.setManufactureDate(manufactureDate);
            return this;
        }

        @Override
        public R6 setExpirationDate(OffsetDateTime expirationDate) {
            super.setExpirationDate(expirationDate);
            return this;
        }

        @Override
        public R6 setLotNumber(String lotNumber) {
            super.setLotNumber(lotNumber);
            return this;
        }

        @Override
        public R6 setSerialNumber(String serialNumber) {
            super.setSerialNumber(serialNumber);
            return this;
        }

        @Override
        public R6 setModelNumber(String modelNumber) {
            super.setModelNumber(modelNumber);
            return this;
        }

        @Override
        public R6 setPartNumber(String partNumber) {
            super.setPartNumber(partNumber);
            return this;
        }

        @Override
        public R6 setContact(List<ContactPoint> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R6 setLocation(Reference location) {
            super.setLocation(location);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Override
        public R6 setSafety(List<CodeableConcept> safety) {
            super.setSafety(safety);
            return this;
        }

        @Override
        public R6 setParent(Reference parent) {
            super.setParent(parent);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "deviceIdentifier",
            "deviceIdentifierSystem",
            "issuer",
            "jurisdiction",
            "carrierAIDC",
            "carrierHRF",
            "entryType"
        })
        public static class UdiCarrier extends Device.UdiCarrier {
            private String deviceIdentifierSystem;

            @Override
            public UdiCarrier setDeviceIdentifier(String deviceIdentifier) {
                super.setDeviceIdentifier(deviceIdentifier);
                return this;
            }

            @Override
            public UdiCarrier setIssuer(String issuer) {
                super.setIssuer(issuer);
                return this;
            }

            @Override
            public UdiCarrier setJurisdiction(String jurisdiction) {
                super.setJurisdiction(jurisdiction);
                return this;
            }

            @Override
            public UdiCarrier setCarrierAIDC(String carrierAIDC) {
                super.setCarrierAIDC(carrierAIDC);
                return this;
            }

            @Override
            public UdiCarrier setCarrierHRF(String carrierHRF) {
                super.setCarrierHRF(carrierHRF);
                return this;
            }

            @Override
            public UdiCarrier setEntryType(String entryType) {
                super.setEntryType(entryType);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Name extends BackboneElement {
            private String value;

            private CodeableConcept type;

            private Boolean display;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class DeviceVersion extends BackboneElement {
            private CodeableConcept type;

            private Identifier component;

            private OffsetDateTime installDate;

            private String value;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ConformsTo extends BackboneElement {
            private CodeableConcept category;

            private CodeableConcept specification;

            private String version;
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
        public static class Property extends Device.Property {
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
        public static class Additive extends BackboneElement {
            private CodeableReference type;

            private Quantity quantity;
        }
    }
}
