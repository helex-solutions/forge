package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR SearchParameter — describes a parameter to a server's search interface.
 *
 * <p>See https://hl7.org/fhir/searchparameter.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SearchParameter")
public abstract class SearchParameter extends DomainResource {

    private String url;
    private String version;
    private String name;
    private String derivedFrom;
    private String status;
    private Boolean experimental;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    private String publisher;
    private List<ContactDetail> contact;
    private String description;
    private List<UsageContext> useContext;
    private List<CodeableConcept> jurisdiction;
    private String purpose;
    private String code;
    private List<String> base;
    private String type; // number | date | string | token | reference | composite | quantity | uri | special
    private String expression;
    private List<String> target;
    private Boolean multipleOr;
    private Boolean multipleAnd;
    private List<String> comparator;
    private List<String> modifier;
    private List<String> chain;
    private List<Component> component;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Component extends BackboneElement {
        private String definition;
        private String expression;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SearchParameter", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "version",
        "name",
        "derivedFrom",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "code",
        "base",
        "type",
        "expression",
        "xpath",
        "xpathUsage",
        "target",
        "multipleOr",
        "multipleAnd",
        "comparator",
        "modifier",
        "chain",
        "component"
    })
    public static class R4 extends SearchParameter {
        private String xpath;

        private String xpathUsage;

        @Override
        public R4 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R4 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setDerivedFrom(String derivedFrom) {
            super.setDerivedFrom(derivedFrom);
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
        public R4 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R4 setCode(String code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setBase(List<String> base) {
            super.setBase(base);
            return this;
        }

        @Override
        public R4 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setExpression(String expression) {
            super.setExpression(expression);
            return this;
        }

        @Override
        public R4 setTarget(List<String> target) {
            super.setTarget(target);
            return this;
        }

        @Override
        public R4 setMultipleOr(Boolean multipleOr) {
            super.setMultipleOr(multipleOr);
            return this;
        }

        @Override
        public R4 setMultipleAnd(Boolean multipleAnd) {
            super.setMultipleAnd(multipleAnd);
            return this;
        }

        @Override
        public R4 setComparator(List<String> comparator) {
            super.setComparator(comparator);
            return this;
        }

        @Override
        public R4 setModifier(List<String> modifier) {
            super.setModifier(modifier);
            return this;
        }

        @Override
        public R4 setChain(List<String> chain) {
            super.setChain(chain);
            return this;
        }

        @Override
        public R4 setComponent(List<Component> component) {
            super.setComponent(component);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SearchParameter", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "derivedFrom",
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
        "code",
        "base",
        "type",
        "expression",
        "processingMode",
        "constraint",
        "target",
        "multipleOr",
        "multipleAnd",
        "comparator",
        "modifier",
        "chain",
        "component"
    })
    public static class R5 extends SearchParameter {
        private List<Identifier> identifier;
        private String versionAlgorithmString;
        private Coding versionAlgorithmCoding;
        private String title;
        private String copyright;
        private String copyrightLabel;
        private String processingMode;
        private String constraint;

        @Override
        public R5 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R5 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setDerivedFrom(String derivedFrom) {
            super.setDerivedFrom(derivedFrom);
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
        public R5 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R5 setCode(String code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setBase(List<String> base) {
            super.setBase(base);
            return this;
        }

        @Override
        public R5 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setExpression(String expression) {
            super.setExpression(expression);
            return this;
        }

        @Override
        public R5 setTarget(List<String> target) {
            super.setTarget(target);
            return this;
        }

        @Override
        public R5 setMultipleOr(Boolean multipleOr) {
            super.setMultipleOr(multipleOr);
            return this;
        }

        @Override
        public R5 setMultipleAnd(Boolean multipleAnd) {
            super.setMultipleAnd(multipleAnd);
            return this;
        }

        @Override
        public R5 setComparator(List<String> comparator) {
            super.setComparator(comparator);
            return this;
        }

        @Override
        public R5 setModifier(List<String> modifier) {
            super.setModifier(modifier);
            return this;
        }

        @Override
        public R5 setChain(List<String> chain) {
            super.setChain(chain);
            return this;
        }

        @Override
        public R5 setComponent(List<Component> component) {
            super.setComponent(component);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/SearchParameter", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "derivedFrom",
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
        "code",
        "aliasCode",
        "base",
        "type",
        "expression",
        "processingMode",
        "constraint",
        "target",
        "multipleOr",
        "multipleAnd",
        "comparator",
        "modifier",
        "chain",
        "component"
    })
    public static class R6 extends SearchParameter {
        private List<Identifier> identifier;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String title;

        private String copyright;

        private String copyrightLabel;

        private List<String> aliasCode;

        private String processingMode;

        private String constraint;

        @Override
        public R6 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R6 setVersion(String version) {
            super.setVersion(version);
            return this;
        }

        @Override
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setDerivedFrom(String derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setExperimental(Boolean experimental) {
            super.setExperimental(experimental);
            return this;
        }

        @Override
        public R6 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R6 setPublisher(String publisher) {
            super.setPublisher(publisher);
            return this;
        }

        @Override
        public R6 setContact(List<ContactDetail> contact) {
            super.setContact(contact);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setUseContext(List<UsageContext> useContext) {
            super.setUseContext(useContext);
            return this;
        }

        @Override
        public R6 setJurisdiction(List<CodeableConcept> jurisdiction) {
            super.setJurisdiction(jurisdiction);
            return this;
        }

        @Override
        public R6 setPurpose(String purpose) {
            super.setPurpose(purpose);
            return this;
        }

        @Override
        public R6 setCode(String code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setBase(List<String> base) {
            super.setBase(base);
            return this;
        }

        @Override
        public R6 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setExpression(String expression) {
            super.setExpression(expression);
            return this;
        }

        @Override
        public R6 setTarget(List<String> target) {
            super.setTarget(target);
            return this;
        }

        @Override
        public R6 setMultipleOr(Boolean multipleOr) {
            super.setMultipleOr(multipleOr);
            return this;
        }

        @Override
        public R6 setMultipleAnd(Boolean multipleAnd) {
            super.setMultipleAnd(multipleAnd);
            return this;
        }

        @Override
        public R6 setComparator(List<String> comparator) {
            super.setComparator(comparator);
            return this;
        }

        @Override
        public R6 setModifier(List<String> modifier) {
            super.setModifier(modifier);
            return this;
        }

        @Override
        public R6 setChain(List<String> chain) {
            super.setChain(chain);
            return this;
        }

        @Override
        public R6 setComponent(List<Component> component) {
            super.setComponent(component);
            return this;
        }
    }
}
