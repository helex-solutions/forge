package org.helex.forge.resource;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/BiologicallyDerivedProduct")
public abstract class BiologicallyDerivedProduct extends DomainResource {
    private CodeableConcept productCode;

    private List<Reference> parent;

    private List<Reference> request;

    private List<Identifier> identifier;

    public abstract Collection getCollection();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Collection extends BackboneElement {
        private Reference collector;

        private OffsetDateTime collectedDateTime;

        private Period collectedPeriod;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/BiologicallyDerivedProduct", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "productCategory",
        "productCode",
        "status",
        "request",
        "quantity",
        "parent",
        "collection",
        "processing",
        "manipulation",
        "storage"
    })
    public static class R4 extends BiologicallyDerivedProduct {
        private String productCategory;

        private String status;

        private Integer quantity;

        private Collection collection;

        private List<Processing> processing;

        private Manipulation manipulation;

        private List<Storage> storage;

        @Override
        public R4 setProductCode(CodeableConcept productCode) {
            super.setProductCode(productCode);
            return this;
        }

        @Override
        public R4 setParent(List<Reference> parent) {
            super.setParent(parent);
            return this;
        }

        @Override
        public R4 setRequest(List<Reference> request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"collector", "source", "collectedDateTime", "collectedPeriod"})
        public static class Collection extends BiologicallyDerivedProduct.Collection {
            private Reference source;

            @Override
            public Collection setCollector(Reference collector) {
                super.setCollector(collector);
                return this;
            }

            @Override
            public Collection setCollectedDateTime(OffsetDateTime collectedDateTime) {
                super.setCollectedDateTime(collectedDateTime);
                return this;
            }

            @Override
            public Collection setCollectedPeriod(Period collectedPeriod) {
                super.setCollectedPeriod(collectedPeriod);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Processing extends BackboneElement {
            private String description;

            private CodeableConcept procedure;

            private Reference additive;

            private OffsetDateTime timeDateTime;

            private Period timePeriod;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Manipulation extends BackboneElement {
            private String description;

            private OffsetDateTime timeDateTime;

            private Period timePeriod;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Storage extends BackboneElement {
            private String description;

            private BigDecimal temperature;

            private String scale;

            private Period duration;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/BiologicallyDerivedProduct", fhirVersion = "5.0.0")
    @ElementOrder({
        "productCategory",
        "productCode",
        "parent",
        "request",
        "identifier",
        "biologicalSourceEvent",
        "processingFacility",
        "division",
        "productStatus",
        "expirationDate",
        "collection",
        "storageTempRequirements",
        "property"
    })
    public static class R5 extends BiologicallyDerivedProduct {
        private Coding productCategory;

        private Identifier biologicalSourceEvent;

        private List<Reference> processingFacility;

        private String division;

        private Coding productStatus;

        private OffsetDateTime expirationDate;

        private Collection collection;

        private Range storageTempRequirements;

        private List<Property> property;

        @Override
        public R5 setProductCode(CodeableConcept productCode) {
            super.setProductCode(productCode);
            return this;
        }

        @Override
        public R5 setParent(List<Reference> parent) {
            super.setParent(parent);
            return this;
        }

        @Override
        public R5 setRequest(List<Reference> request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"collector", "source", "collectedDateTime", "collectedPeriod"})
        public static class Collection extends BiologicallyDerivedProduct.Collection {
            private Reference source;

            @Override
            public Collection setCollector(Reference collector) {
                super.setCollector(collector);
                return this;
            }

            @Override
            public Collection setCollectedDateTime(OffsetDateTime collectedDateTime) {
                super.setCollectedDateTime(collectedDateTime);
                return this;
            }

            @Override
            public Collection setCollectedPeriod(Period collectedPeriod) {
                super.setCollectedPeriod(collectedPeriod);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Property extends BackboneElement {
            private CodeableConcept type;

            private Boolean valueBoolean;

            private Integer valueInteger;

            private CodeableConcept valueCodeableConcept;

            private Period valuePeriod;

            private Quantity valueQuantity;

            private Range valueRange;

            private Ratio valueRatio;

            private String valueString;

            private Attachment valueAttachment;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(
            url = "http://hl7.org/fhir/StructureDefinition/BiologicallyDerivedProduct",
            fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "productCategory",
        "productCode",
        "parent",
        "request",
        "identifier",
        "therapyIdentifier",
        "biologicalSourceEvent",
        "processingFacility",
        "division",
        "productStatus",
        "expirationDate",
        "collection",
        "storageTempRequirements",
        "property"
    })
    public static class R6 extends BiologicallyDerivedProduct {
        private List<CodeableConcept> productCategory;

        private List<Identifier> therapyIdentifier;

        private Identifier biologicalSourceEvent;

        private List<Reference> processingFacility;

        private String division;

        private Coding productStatus;

        private OffsetDateTime expirationDate;

        private Collection collection;

        private Range storageTempRequirements;

        private List<Property> property;

        @Override
        public R6 setProductCode(CodeableConcept productCode) {
            super.setProductCode(productCode);
            return this;
        }

        @Override
        public R6 setParent(List<Reference> parent) {
            super.setParent(parent);
            return this;
        }

        @Override
        public R6 setRequest(List<Reference> request) {
            super.setRequest(request);
            return this;
        }

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "collector",
            "sourcePatient",
            "sourceOrganization",
            "collectedDateTime",
            "collectedPeriod",
            "procedure"
        })
        public static class Collection extends BiologicallyDerivedProduct.Collection {
            private Reference sourcePatient;

            private Reference sourceOrganization;

            private Reference procedure;

            @Override
            public Collection setCollector(Reference collector) {
                super.setCollector(collector);
                return this;
            }

            @Override
            public Collection setCollectedDateTime(OffsetDateTime collectedDateTime) {
                super.setCollectedDateTime(collectedDateTime);
                return this;
            }

            @Override
            public Collection setCollectedPeriod(Period collectedPeriod) {
                super.setCollectedPeriod(collectedPeriod);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Property extends BackboneElement {
            private CodeableConcept type;

            private Boolean valueBoolean;

            private Integer valueInteger;

            private CodeableConcept valueCodeableConcept;

            private Period valuePeriod;

            private Quantity valueQuantity;

            private Range valueRange;

            private Ratio valueRatio;

            private String valueString;

            private Attachment valueAttachment;
        }
    }
}
