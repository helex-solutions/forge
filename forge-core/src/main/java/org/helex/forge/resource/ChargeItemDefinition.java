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
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.MonetaryComponent;
import org.helex.forge.datatype.Money;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ChargeItemDefinition")
public abstract class ChargeItemDefinition extends DomainResource {
    private String url;

    private List<Identifier> identifier;

    private String version;

    private String title;

    private List<String> derivedFromUri;

    private List<String> partOf;

    private List<String> replaces;

    private String status;

    private Boolean experimental;

    private OffsetDateTime date;

    private String publisher;

    private List<ContactDetail> contact;

    private String description;

    private List<UsageContext> useContext;

    private List<CodeableConcept> jurisdiction;

    private String copyright;

    private LocalDate approvalDate;

    private LocalDate lastReviewDate;

    private CodeableConcept code;

    private List<Reference> instance;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ChargeItemDefinition", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "title",
        "derivedFromUri",
        "partOf",
        "replaces",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "copyright",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "code",
        "instance",
        "applicability",
        "propertyGroup"
    })
    public static class R4 extends ChargeItemDefinition {
        private Period effectivePeriod;

        private List<Applicability> applicability;

        private List<PropertyGroup> propertyGroup;

        @Override
        public R4 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R4 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R4 setDerivedFromUri(List<String> derivedFromUri) {
            super.setDerivedFromUri(derivedFromUri);
            return this;
        }

        @Override
        public R4 setPartOf(List<String> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R4 setReplaces(List<String> replaces) {
            super.setReplaces(replaces);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setExperimental(Boolean experimental) {
            super.setExperimental(experimental);
            return this;
        }

        @Override
        public R4 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R4 setPublisher(String publisher) {
            super.setPublisher(publisher);
            return this;
        }

        @Override
        public R4 setContact(List<ContactDetail> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R4 setJurisdiction(List<CodeableConcept> jurisdiction) {
            super.setJurisdiction(jurisdiction);
            return this;
        }

        @Override
        public R4 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R4 setApprovalDate(LocalDate approvalDate) {
            super.setApprovalDate(approvalDate);
            return this;
        }

        @Override
        public R4 setLastReviewDate(LocalDate lastReviewDate) {
            super.setLastReviewDate(lastReviewDate);
            return this;
        }

        @Override
        public R4 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setInstance(List<Reference> instance) {
            super.setInstance(instance);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Applicability extends BackboneElement {
            private String description;

            private String language;

            private String expression;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class PropertyGroup extends BackboneElement {
            private List<Applicability> applicability;

            private List<PriceComponent> priceComponent;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class PriceComponent extends BackboneElement {
                private String type;

                private CodeableConcept code;

                private BigDecimal factor;

                private Money amount;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ChargeItemDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "derivedFromUri",
        "partOf",
        "replaces",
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
        "code",
        "instance",
        "applicability",
        "propertyGroup"
    })
    public static class R5 extends ChargeItemDefinition {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String name;

        private String purpose;

        private String copyrightLabel;

        private List<Applicability> applicability;

        private List<PropertyGroup> propertyGroup;

        @Override
        public R5 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R5 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R5 setDerivedFromUri(List<String> derivedFromUri) {
            super.setDerivedFromUri(derivedFromUri);
            return this;
        }

        @Override
        public R5 setPartOf(List<String> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R5 setReplaces(List<String> replaces) {
            super.setReplaces(replaces);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setExperimental(Boolean experimental) {
            super.setExperimental(experimental);
            return this;
        }

        @Override
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R5 setPublisher(String publisher) {
            super.setPublisher(publisher);
            return this;
        }

        @Override
        public R5 setContact(List<ContactDetail> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R5 setJurisdiction(List<CodeableConcept> jurisdiction) {
            super.setJurisdiction(jurisdiction);
            return this;
        }

        @Override
        public R5 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R5 setApprovalDate(LocalDate approvalDate) {
            super.setApprovalDate(approvalDate);
            return this;
        }

        @Override
        public R5 setLastReviewDate(LocalDate lastReviewDate) {
            super.setLastReviewDate(lastReviewDate);
            return this;
        }

        @Override
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setInstance(List<Reference> instance) {
            super.setInstance(instance);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Applicability extends BackboneElement {
            private Expression condition;

            private Period effectivePeriod;

            private RelatedArtifact relatedArtifact;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class PropertyGroup extends BackboneElement {
            private List<Applicability> applicability;

            private List<MonetaryComponent> priceComponent;
        }
    }
}
