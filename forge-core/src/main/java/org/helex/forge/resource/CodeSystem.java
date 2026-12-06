package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.LocalDate;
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
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR CodeSystem — a set of coded concepts as a terminology system.
 *
 * <p>Extended backbone elements ({@code Property.Property}, {@code Concept.Concept}, {@code Filter.Filter}) are
 * represented as typed inner classes.
 *
 * <p>See https://hl7.org/fhir/codesystem.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CodeSystem")
public abstract class CodeSystem extends DomainResource {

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

    private Boolean caseSensitive;
    private String valueSet;
    private String hierarchyMeaning; // grouped-by | is-a | part-of | classified-with
    private Boolean compositional;
    private Boolean versionNeeded;
    private String content; // not-present | example | fragment | complete | supplement
    private String supplements;
    private Integer count;
    private List<Filter> filter;
    private List<Property> property;

    public abstract List<? extends Concept> getConcept();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Filter extends BackboneElement {
        private String code;
        private String description;
        private List<String> operator;
        private String value;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Property extends BackboneElement {
        private String code;
        private String uri;
        private String description;
        private String type;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Concept extends BackboneElement {
        private String code;
        private String display;
        private String definition;
        private List<ConceptProperty> property;

        public abstract List<? extends Designation> getDesignation();

        public abstract List<? extends Concept> getConcept();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Property extends BackboneElement {
            private String code;

            private String valueCode;

            private Coding valueCoding;

            private String valueString;

            private Integer valueInteger;

            private Boolean valueBoolean;

            private OffsetDateTime valueDateTime;

            private BigDecimal valueDecimal;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Designation extends BackboneElement {
            private String language;

            private Coding use;

            private String value;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Designation extends BackboneElement {
        private String language;
        private org.helex.forge.datatype.Coding use;
        private List<Coding> additionalUse;
        private String value;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ConceptProperty extends BackboneElement {
        private String code;
        private String valueCode;
        private String valueString;
        private Integer valueInteger;
        private Boolean valueBoolean;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime valueDateTime;

        private java.math.BigDecimal valueDecimal;
        private org.helex.forge.datatype.Coding valueCoding;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CodeSystem", fhirVersion = "4.0.1")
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
        "caseSensitive",
        "valueSet",
        "hierarchyMeaning",
        "compositional",
        "versionNeeded",
        "content",
        "supplements",
        "count",
        "filter",
        "property",
        "concept"
    })
    public static class R4 extends CodeSystem {
        private List<Concept> concept;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "display", "definition", "designation", "property", "concept"})
        public static class Concept extends CodeSystem.Concept {
            private List<Designation> designation;

            private List<Concept> concept;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"language", "use", "value"})
            public static class Designation extends CodeSystem.Concept.Designation {

                @Override
                public Designation setLanguage(String language) {
                    super.setLanguage(language);
                    return this;
                }

                @Override
                public Designation setUse(Coding use) {
                    super.setUse(use);
                    return this;
                }

                @Override
                public Designation setValue(String value) {
                    super.setValue(value);
                    return this;
                }
            }

            @Override
            public Concept setCode(String code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Concept setDisplay(String display) {
                super.setDisplay(display);
                return this;
            }

            @Override
            public Concept setDefinition(String definition) {
                super.setDefinition(definition);
                return this;
            }

            @Override
            public Concept setProperty(List<ConceptProperty> property) {
                super.setProperty(property);
                return this;
            }
        }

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
        public R4 setCaseSensitive(Boolean caseSensitive) {
            super.setCaseSensitive(caseSensitive);
            return this;
        }

        @Override
        public R4 setValueSet(String valueSet) {
            super.setValueSet(valueSet);
            return this;
        }

        @Override
        public R4 setHierarchyMeaning(String hierarchyMeaning) {
            super.setHierarchyMeaning(hierarchyMeaning);
            return this;
        }

        @Override
        public R4 setCompositional(Boolean compositional) {
            super.setCompositional(compositional);
            return this;
        }

        @Override
        public R4 setVersionNeeded(Boolean versionNeeded) {
            super.setVersionNeeded(versionNeeded);
            return this;
        }

        @Override
        public R4 setContent(String content) {
            super.setContent(content);
            return this;
        }

        @Override
        public R4 setSupplements(String supplements) {
            super.setSupplements(supplements);
            return this;
        }

        @Override
        public R4 setCount(Integer count) {
            super.setCount(count);
            return this;
        }

        @Override
        public R4 setFilter(List<Filter> filter) {
            super.setFilter(filter);
            return this;
        }

        @Override
        public R4 setProperty(List<Property> property) {
            super.setProperty(property);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CodeSystem", fhirVersion = "5.0.0")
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
        "topic",
        "author",
        "editor",
        "reviewer",
        "endorser",
        "relatedArtifact",
        "caseSensitive",
        "valueSet",
        "hierarchyMeaning",
        "compositional",
        "versionNeeded",
        "content",
        "supplements",
        "count",
        "filter",
        "property",
        "concept"
    })
    public static class R5 extends CodeSystem {
        private String versionAlgorithmString;
        private Coding versionAlgorithmCoding;
        private String copyrightLabel;
        private LocalDate approvalDate;
        private LocalDate lastReviewDate;
        private Period effectivePeriod;
        private List<CodeableConcept> topic;
        private List<ContactDetail> author;
        private List<ContactDetail> editor;
        private List<ContactDetail> reviewer;
        private List<ContactDetail> endorser;
        private List<RelatedArtifact> relatedArtifact;
        private List<Concept> concept;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "display", "definition", "designation", "property", "concept"})
        public static class Concept extends CodeSystem.Concept {
            private List<Designation> designation;
            private List<Concept> concept;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"language", "use", "additionalUse", "value"})
            public static class Designation extends CodeSystem.Concept.Designation {
                private List<Coding> additionalUse;

                @Override
                public Designation setLanguage(String language) {
                    super.setLanguage(language);
                    return this;
                }

                @Override
                public Designation setUse(Coding use) {
                    super.setUse(use);
                    return this;
                }

                @Override
                public Designation setValue(String value) {
                    super.setValue(value);
                    return this;
                }
            }

            @Override
            public Concept setCode(String code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Concept setDisplay(String display) {
                super.setDisplay(display);
                return this;
            }

            @Override
            public Concept setDefinition(String definition) {
                super.setDefinition(definition);
                return this;
            }

            @Override
            public Concept setProperty(List<ConceptProperty> property) {
                super.setProperty(property);
                return this;
            }
        }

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
        public R5 setCaseSensitive(Boolean caseSensitive) {
            super.setCaseSensitive(caseSensitive);
            return this;
        }

        @Override
        public R5 setValueSet(String valueSet) {
            super.setValueSet(valueSet);
            return this;
        }

        @Override
        public R5 setHierarchyMeaning(String hierarchyMeaning) {
            super.setHierarchyMeaning(hierarchyMeaning);
            return this;
        }

        @Override
        public R5 setCompositional(Boolean compositional) {
            super.setCompositional(compositional);
            return this;
        }

        @Override
        public R5 setVersionNeeded(Boolean versionNeeded) {
            super.setVersionNeeded(versionNeeded);
            return this;
        }

        @Override
        public R5 setContent(String content) {
            super.setContent(content);
            return this;
        }

        @Override
        public R5 setSupplements(String supplements) {
            super.setSupplements(supplements);
            return this;
        }

        @Override
        public R5 setCount(Integer count) {
            super.setCount(count);
            return this;
        }

        @Override
        public R5 setFilter(List<Filter> filter) {
            super.setFilter(filter);
            return this;
        }

        @Override
        public R5 setProperty(List<Property> property) {
            super.setProperty(property);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CodeSystem", fhirVersion = "6.0.0-snapshot1")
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
        "topic",
        "author",
        "editor",
        "reviewer",
        "endorser",
        "relatedArtifact",
        "caseSensitive",
        "valueSet",
        "hierarchyMeaning",
        "compositional",
        "versionNeeded",
        "content",
        "supplements",
        "count",
        "filter",
        "property",
        "concept"
    })
    public static class R6 extends CodeSystem {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String copyrightLabel;

        private LocalDate approvalDate;

        private LocalDate lastReviewDate;

        private Period effectivePeriod;

        private List<CodeableConcept> topic;

        private List<ContactDetail> author;

        private List<ContactDetail> editor;

        private List<ContactDetail> reviewer;

        private List<ContactDetail> endorser;

        private List<RelatedArtifact> relatedArtifact;

        private List<Concept> concept;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "display", "definition", "designation", "property", "concept"})
        public static class Concept extends CodeSystem.Concept {
            private List<Designation> designation;

            private List<Concept> concept;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"language", "use", "additionalUse", "value"})
            public static class Designation extends CodeSystem.Concept.Designation {
                private List<Coding> additionalUse;

                @Override
                public Designation setLanguage(String language) {
                    super.setLanguage(language);
                    return this;
                }

                @Override
                public Designation setUse(Coding use) {
                    super.setUse(use);
                    return this;
                }

                @Override
                public Designation setValue(String value) {
                    super.setValue(value);
                    return this;
                }
            }

            @Override
            public Concept setCode(String code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Concept setDisplay(String display) {
                super.setDisplay(display);
                return this;
            }

            @Override
            public Concept setDefinition(String definition) {
                super.setDefinition(definition);
                return this;
            }

            @Override
            public Concept setProperty(List<ConceptProperty> property) {
                super.setProperty(property);
                return this;
            }
        }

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
        public R6 setCaseSensitive(Boolean caseSensitive) {
            super.setCaseSensitive(caseSensitive);
            return this;
        }

        @Override
        public R6 setValueSet(String valueSet) {
            super.setValueSet(valueSet);
            return this;
        }

        @Override
        public R6 setHierarchyMeaning(String hierarchyMeaning) {
            super.setHierarchyMeaning(hierarchyMeaning);
            return this;
        }

        @Override
        public R6 setCompositional(Boolean compositional) {
            super.setCompositional(compositional);
            return this;
        }

        @Override
        public R6 setVersionNeeded(Boolean versionNeeded) {
            super.setVersionNeeded(versionNeeded);
            return this;
        }

        @Override
        public R6 setContent(String content) {
            super.setContent(content);
            return this;
        }

        @Override
        public R6 setSupplements(String supplements) {
            super.setSupplements(supplements);
            return this;
        }

        @Override
        public R6 setCount(Integer count) {
            super.setCount(count);
            return this;
        }

        @Override
        public R6 setFilter(List<Filter> filter) {
            super.setFilter(filter);
            return this;
        }

        @Override
        public R6 setProperty(List<Property> property) {
            super.setProperty(property);
            return this;
        }
    }
}
