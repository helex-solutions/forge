package org.helex.forge.resource;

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
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Requirements")
public abstract class Requirements extends DomainResource {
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

    private List<String> derivedFrom;

    private List<String> reference;

    public abstract List<? extends Statement> getStatement();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Statement extends BackboneElement {
        private String key;

        private String label;

        private List<String> conformance;

        private Boolean conditionality;

        private String requirement;

        private List<String> satisfiedBy;

        private List<String> reference;

        private List<Reference> source;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Requirements", fhirVersion = "5.0.0")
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
        "derivedFrom",
        "reference",
        "actor",
        "statement"
    })
    public static class R5 extends Requirements {
        private List<String> actor;

        private List<Statement> statement;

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
        public R5 setVersionAlgorithmString(String versionAlgorithmString) {
            super.setVersionAlgorithmString(versionAlgorithmString);
            return this;
        }

        @Override
        public R5 setVersionAlgorithmCoding(Coding versionAlgorithmCoding) {
            super.setVersionAlgorithmCoding(versionAlgorithmCoding);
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
        public R5 setCopyrightLabel(String copyrightLabel) {
            super.setCopyrightLabel(copyrightLabel);
            return this;
        }

        @Override
        public R5 setDerivedFrom(List<String> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Override
        public R5 setReference(List<String> reference) {
            super.setReference(reference);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "key",
            "label",
            "conformance",
            "conditionality",
            "requirement",
            "derivedFrom",
            "parent",
            "satisfiedBy",
            "reference",
            "source"
        })
        public static class Statement extends Requirements.Statement {
            private String derivedFrom;

            private String parent;

            @Override
            public Statement setKey(String key) {
                super.setKey(key);
                return this;
            }

            @Override
            public Statement setLabel(String label) {
                super.setLabel(label);
                return this;
            }

            @Override
            public Statement setConformance(List<String> conformance) {
                super.setConformance(conformance);
                return this;
            }

            @Override
            public Statement setConditionality(Boolean conditionality) {
                super.setConditionality(conditionality);
                return this;
            }

            @Override
            public Statement setRequirement(String requirement) {
                super.setRequirement(requirement);
                return this;
            }

            @Override
            public Statement setSatisfiedBy(List<String> satisfiedBy) {
                super.setSatisfiedBy(satisfiedBy);
                return this;
            }

            @Override
            public Statement setReference(List<String> reference) {
                super.setReference(reference);
                return this;
            }

            @Override
            public Statement setSource(List<Reference> source) {
                super.setSource(source);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Requirements", fhirVersion = "6.0.0-snapshot1")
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
        "derivedFrom",
        "imports",
        "reference",
        "actor",
        "statement"
    })
    public static class R6 extends Requirements {
        private List<Imports> imports;

        private List<Actor> actor;

        private List<Statement> statement;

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
        public R6 setVersionAlgorithmString(String versionAlgorithmString) {
            super.setVersionAlgorithmString(versionAlgorithmString);
            return this;
        }

        @Override
        public R6 setVersionAlgorithmCoding(Coding versionAlgorithmCoding) {
            super.setVersionAlgorithmCoding(versionAlgorithmCoding);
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
        public R6 setCopyrightLabel(String copyrightLabel) {
            super.setCopyrightLabel(copyrightLabel);
            return this;
        }

        @Override
        public R6 setDerivedFrom(List<String> derivedFrom) {
            super.setDerivedFrom(derivedFrom);
            return this;
        }

        @Override
        public R6 setReference(List<String> reference) {
            super.setReference(reference);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Imports extends BackboneElement {
            private String reference;

            private List<String> key;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Actor extends BackboneElement {
            private String reference;

            private String key;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "key",
            "label",
            "conformance",
            "conditionality",
            "requirement",
            "category",
            "derivedFrom",
            "partOf",
            "satisfiedBy",
            "reference",
            "source",
            "actor"
        })
        public static class Statement extends Requirements.Statement {
            private List<Coding> category;

            private DerivedFrom derivedFrom;

            private PartOf partOf;

            private List<String> actor;

            @Override
            public Statement setKey(String key) {
                super.setKey(key);
                return this;
            }

            @Override
            public Statement setLabel(String label) {
                super.setLabel(label);
                return this;
            }

            @Override
            public Statement setConformance(List<String> conformance) {
                super.setConformance(conformance);
                return this;
            }

            @Override
            public Statement setConditionality(Boolean conditionality) {
                super.setConditionality(conditionality);
                return this;
            }

            @Override
            public Statement setRequirement(String requirement) {
                super.setRequirement(requirement);
                return this;
            }

            @Override
            public Statement setSatisfiedBy(List<String> satisfiedBy) {
                super.setSatisfiedBy(satisfiedBy);
                return this;
            }

            @Override
            public Statement setReference(List<String> reference) {
                super.setReference(reference);
                return this;
            }

            @Override
            public Statement setSource(List<Reference> source) {
                super.setSource(source);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class DerivedFrom extends BackboneElement {
                private String reference;

                private String key;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class PartOf extends BackboneElement {
                private String reference;

                private String key;
            }
        }
    }
}
