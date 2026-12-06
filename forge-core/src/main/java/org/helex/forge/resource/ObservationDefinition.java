package org.helex.forge.resource;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ObservationDefinition")
public abstract class ObservationDefinition extends DomainResource {
    private List<CodeableConcept> category;

    private CodeableConcept code;

    private List<String> permittedDataType;

    private Boolean multipleResultsAllowed;

    private CodeableConcept method;

    private String preferredReportName;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ObservationDefinition", fhirVersion = "4.0.1")
    @ElementOrder({
        "category",
        "code",
        "identifier",
        "permittedDataType",
        "multipleResultsAllowed",
        "method",
        "preferredReportName",
        "quantitativeDetails",
        "qualifiedInterval",
        "validCodedValueSet",
        "normalCodedValueSet",
        "abnormalCodedValueSet",
        "criticalCodedValueSet"
    })
    public static class R4 extends ObservationDefinition {
        private List<Identifier> identifier;

        private QuantitativeDetails quantitativeDetails;

        private List<QualifiedInterval> qualifiedInterval;

        private Reference validCodedValueSet;

        private Reference normalCodedValueSet;

        private Reference abnormalCodedValueSet;

        private Reference criticalCodedValueSet;

        @Override
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setPermittedDataType(List<String> permittedDataType) {
            super.setPermittedDataType(permittedDataType);
            return this;
        }

        @Override
        public R4 setMultipleResultsAllowed(Boolean multipleResultsAllowed) {
            super.setMultipleResultsAllowed(multipleResultsAllowed);
            return this;
        }

        @Override
        public R4 setMethod(CodeableConcept method) {
            super.setMethod(method);
            return this;
        }

        @Override
        public R4 setPreferredReportName(String preferredReportName) {
            super.setPreferredReportName(preferredReportName);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class QuantitativeDetails extends BackboneElement {
            private CodeableConcept customaryUnit;

            private CodeableConcept unit;

            private BigDecimal conversionFactor;

            private Integer decimalPrecision;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class QualifiedInterval extends BackboneElement {
            private String category;

            private Range range;

            private CodeableConcept context;

            private List<CodeableConcept> appliesTo;

            private String gender;

            private Range age;

            private Range gestationalAge;

            private String condition;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ObservationDefinition", fhirVersion = "5.0.0")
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
        "derivedFromCanonical",
        "derivedFromUri",
        "subject",
        "performerType",
        "category",
        "code",
        "permittedDataType",
        "multipleResultsAllowed",
        "bodySite",
        "method",
        "specimen",
        "device",
        "preferredReportName",
        "permittedUnit",
        "qualifiedValue",
        "hasMember",
        "component"
    })
    public static class R5 extends ObservationDefinition {
        private String url;

        private Identifier identifier;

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

        private List<String> derivedFromCanonical;

        private List<String> derivedFromUri;

        private List<CodeableConcept> subject;

        private CodeableConcept performerType;

        private CodeableConcept bodySite;

        private List<Reference> specimen;

        private List<Reference> device;

        private List<Coding> permittedUnit;

        private List<QualifiedValue> qualifiedValue;

        private List<Reference> hasMember;

        private List<Component> component;

        @Override
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setPermittedDataType(List<String> permittedDataType) {
            super.setPermittedDataType(permittedDataType);
            return this;
        }

        @Override
        public R5 setMultipleResultsAllowed(Boolean multipleResultsAllowed) {
            super.setMultipleResultsAllowed(multipleResultsAllowed);
            return this;
        }

        @Override
        public R5 setMethod(CodeableConcept method) {
            super.setMethod(method);
            return this;
        }

        @Override
        public R5 setPreferredReportName(String preferredReportName) {
            super.setPreferredReportName(preferredReportName);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class QualifiedValue extends BackboneElement {
            private CodeableConcept context;

            private List<CodeableConcept> appliesTo;

            private String gender;

            private Range age;

            private Range gestationalAge;

            private String condition;

            private String rangeCategory;

            private Range range;

            private String validCodedValueSet;

            private String normalCodedValueSet;

            private String abnormalCodedValueSet;

            private String criticalCodedValueSet;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Component extends BackboneElement {
            private CodeableConcept code;

            private List<String> permittedDataType;

            private List<Coding> permittedUnit;

            private List<QualifiedValue> qualifiedValue;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ObservationDefinition", fhirVersion = "6.0.0-snapshot1")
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
        "derivedFromCanonical",
        "derivedFromUri",
        "subject",
        "performerType",
        "category",
        "code",
        "permittedDataType",
        "multipleResultsAllowed",
        "bodyStructure",
        "method",
        "specimen",
        "deviceReference",
        "deviceCanonical",
        "supportingDevice",
        "preferredReportName",
        "permittedUnit",
        "qualifiedValue",
        "hasMember",
        "component"
    })
    public static class R6 extends ObservationDefinition {
        private String url;

        private List<Identifier> identifier;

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

        private List<String> derivedFromCanonical;

        private List<String> derivedFromUri;

        private List<CodeableConcept> subject;

        private CodeableConcept performerType;

        private List<CodeableReference> bodyStructure;

        private List<Reference> specimen;

        private Reference deviceReference;

        private String deviceCanonical;

        private List<CodeableReference> supportingDevice;

        private List<Coding> permittedUnit;

        private List<QualifiedValue> qualifiedValue;

        private List<Reference> hasMember;

        private List<Component> component;

        @Override
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setPermittedDataType(List<String> permittedDataType) {
            super.setPermittedDataType(permittedDataType);
            return this;
        }

        @Override
        public R6 setMultipleResultsAllowed(Boolean multipleResultsAllowed) {
            super.setMultipleResultsAllowed(multipleResultsAllowed);
            return this;
        }

        @Override
        public R6 setMethod(CodeableConcept method) {
            super.setMethod(method);
            return this;
        }

        @Override
        public R6 setPreferredReportName(String preferredReportName) {
            super.setPreferredReportName(preferredReportName);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class QualifiedValue extends BackboneElement {
            private CodeableConcept context;

            private List<CodeableConcept> appliesTo;

            private String sexParameterForClinicalUse;

            private Range age;

            private Range gestationalAge;

            private String condition;

            private String rangeCategory;

            private Range range;

            private String validCodedValueSet;

            private String normalCodedValueSet;

            private String abnormalCodedValueSet;

            private String criticalCodedValueSet;

            private List<CodeableConcept> interpretation;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Component extends BackboneElement {
            private CodeableConcept code;

            private List<String> permittedDataType;

            private List<Coding> permittedUnit;

            private List<QualifiedValue> qualifiedValue;
        }
    }
}
