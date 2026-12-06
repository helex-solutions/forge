package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.ElementDefinition;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR StructureDefinition — the definition of a data type or resource, including profile
 * constraints. HelexEMR uses this to store authored profiles.
 *
 * <p>The {@code snapshot} and {@code differential} backbones both hold lists of
 * {@link ElementDefinition}.
 *
 * <p>See https://hl7.org/fhir/structuredefinition.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/StructureDefinition")
public abstract class StructureDefinition extends DomainResource {

    private String url;
    private List<Identifier> identifier;
    private String version;
    private String name;
    private String title;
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
    private String copyright;

    private List<Coding> keyword;
    private String fhirVersion;
    private List<Mapping> mapping;
    private String kind; // primitive-type | complex-type | resource | logical

    @JsonProperty("abstract")
    private Boolean abstract_;

    private List<Context> context;
    private List<String> contextInvariant;
    private String type;
    private String baseDefinition;
    private String derivation; // specialization | constraint

    private Snapshot snapshot;
    private Differential differential;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Mapping extends BackboneElement {
        private String identity;
        private String uri;
        private String name;
        private String comment;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Context extends BackboneElement {
        private String type; // fhirpath | element | extension
        private String expression;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Snapshot extends BackboneElement {
        private List<ElementDefinition> element;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Differential extends BackboneElement {
        private List<ElementDefinition> element;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/StructureDefinition", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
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
        "keyword",
        "fhirVersion",
        "mapping",
        "kind",
        "abstract",
        "context",
        "contextInvariant",
        "type",
        "baseDefinition",
        "derivation",
        "snapshot",
        "differential"
    })
    public static class R4 extends StructureDefinition {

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
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setTitle(String title) {
            super.setTitle(title);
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
        public R4 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R4 setKeyword(List<Coding> keyword) {
            super.setKeyword(keyword);
            return this;
        }

        @Override
        public R4 setFhirVersion(String fhirVersion) {
            super.setFhirVersion(fhirVersion);
            return this;
        }

        @Override
        public R4 setMapping(List<Mapping> mapping) {
            super.setMapping(mapping);
            return this;
        }

        @Override
        public R4 setKind(String kind) {
            super.setKind(kind);
            return this;
        }

        @Override
        public R4 setAbstract_(Boolean abstract_) {
            super.setAbstract_(abstract_);
            return this;
        }

        @Override
        public R4 setContext(List<Context> context) {
            super.setContext(context);
            return this;
        }

        @Override
        public R4 setContextInvariant(List<String> contextInvariant) {
            super.setContextInvariant(contextInvariant);
            return this;
        }

        @Override
        public R4 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setBaseDefinition(String baseDefinition) {
            super.setBaseDefinition(baseDefinition);
            return this;
        }

        @Override
        public R4 setDerivation(String derivation) {
            super.setDerivation(derivation);
            return this;
        }

        @Override
        public R4 setSnapshot(Snapshot snapshot) {
            super.setSnapshot(snapshot);
            return this;
        }

        @Override
        public R4 setDifferential(Differential differential) {
            super.setDifferential(differential);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/StructureDefinition", fhirVersion = "5.0.0")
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
        "keyword",
        "fhirVersion",
        "mapping",
        "kind",
        "abstract",
        "context",
        "contextInvariant",
        "type",
        "baseDefinition",
        "derivation",
        "snapshot",
        "differential"
    })
    public static class R5 extends StructureDefinition {
        private String versionAlgorithmString;
        private Coding versionAlgorithmCoding;
        private String copyrightLabel;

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
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setTitle(String title) {
            super.setTitle(title);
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
        public R5 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R5 setKeyword(List<Coding> keyword) {
            super.setKeyword(keyword);
            return this;
        }

        @Override
        public R5 setFhirVersion(String fhirVersion) {
            super.setFhirVersion(fhirVersion);
            return this;
        }

        @Override
        public R5 setMapping(List<Mapping> mapping) {
            super.setMapping(mapping);
            return this;
        }

        @Override
        public R5 setKind(String kind) {
            super.setKind(kind);
            return this;
        }

        @Override
        public R5 setAbstract_(Boolean abstract_) {
            super.setAbstract_(abstract_);
            return this;
        }

        @Override
        public R5 setContext(List<Context> context) {
            super.setContext(context);
            return this;
        }

        @Override
        public R5 setContextInvariant(List<String> contextInvariant) {
            super.setContextInvariant(contextInvariant);
            return this;
        }

        @Override
        public R5 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setBaseDefinition(String baseDefinition) {
            super.setBaseDefinition(baseDefinition);
            return this;
        }

        @Override
        public R5 setDerivation(String derivation) {
            super.setDerivation(derivation);
            return this;
        }

        @Override
        public R5 setSnapshot(Snapshot snapshot) {
            super.setSnapshot(snapshot);
            return this;
        }

        @Override
        public R5 setDifferential(Differential differential) {
            super.setDifferential(differential);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/StructureDefinition", fhirVersion = "6.0.0-snapshot1")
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
        "keyword",
        "fhirVersion",
        "mapping",
        "kind",
        "abstract",
        "context",
        "contextInvariant",
        "type",
        "baseDefinition",
        "derivation",
        "snapshot",
        "differential"
    })
    public static class R6 extends StructureDefinition {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String copyrightLabel;

        @Override
        public R6 setUrl(String url) {
            super.setUrl(url);
            return this;
        }

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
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
        public R6 setTitle(String title) {
            super.setTitle(title);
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
        public R6 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R6 setKeyword(List<Coding> keyword) {
            super.setKeyword(keyword);
            return this;
        }

        @Override
        public R6 setFhirVersion(String fhirVersion) {
            super.setFhirVersion(fhirVersion);
            return this;
        }

        @Override
        public R6 setMapping(List<Mapping> mapping) {
            super.setMapping(mapping);
            return this;
        }

        @Override
        public R6 setKind(String kind) {
            super.setKind(kind);
            return this;
        }

        @Override
        public R6 setAbstract_(Boolean abstract_) {
            super.setAbstract_(abstract_);
            return this;
        }

        @Override
        public R6 setContext(List<Context> context) {
            super.setContext(context);
            return this;
        }

        @Override
        public R6 setContextInvariant(List<String> contextInvariant) {
            super.setContextInvariant(contextInvariant);
            return this;
        }

        @Override
        public R6 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setBaseDefinition(String baseDefinition) {
            super.setBaseDefinition(baseDefinition);
            return this;
        }

        @Override
        public R6 setDerivation(String derivation) {
            super.setDerivation(derivation);
            return this;
        }

        @Override
        public R6 setSnapshot(Snapshot snapshot) {
            super.setSnapshot(snapshot);
            return this;
        }

        @Override
        public R6 setDifferential(Differential differential) {
            super.setDifferential(differential);
            return this;
        }
    }
}
