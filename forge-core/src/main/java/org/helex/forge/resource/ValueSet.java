package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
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
 * FHIR ValueSet — a curated set of codes drawn from one or more CodeSystems, optionally with
 * an expansion snapshot.
 *
 * <p>See https://hl7.org/fhir/valueset.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ValueSet")
public abstract class ValueSet extends DomainResource {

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
    private Boolean immutable;
    private String purpose;
    private String copyright;

    public abstract Compose getCompose();

    public abstract Expansion getExpansion();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Compose extends BackboneElement {

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private java.time.LocalDate lockedDate;

        private Boolean inactive;

        public abstract List<? extends Include> getInclude();

        public abstract List<? extends Include> getExclude();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Include extends BackboneElement {
            private String system;

            private String version;

            private List<String> valueSet;

            public abstract List<? extends Concept> getConcept();

            public abstract List<? extends Filter> getFilter();

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class Concept extends BackboneElement {
                private String code;

                private String display;

                public abstract List<? extends Designation> getDesignation();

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
            public abstract static class Filter extends BackboneElement {
                private String property;

                private String op;

                private String value;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Expansion extends BackboneElement {
        private String identifier;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime timestamp;

        private Integer total;
        private Integer offset;
        private List<Parameter> parameter;

        public abstract List<? extends Contains> getContains();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Parameter extends BackboneElement {
            private String name;

            private String valueString;

            private Boolean valueBoolean;

            private Integer valueInteger;

            private BigDecimal valueDecimal;

            private String valueUri;

            private String valueCode;

            private OffsetDateTime valueDateTime;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Contains extends BackboneElement {
            private String system;

            @JsonProperty("abstract")
            private Boolean abstract_;

            private Boolean inactive;

            private String version;

            private String code;

            private String display;

            public abstract List<? extends Compose.Include.Concept.Designation> getDesignation();

            public abstract List<? extends Contains> getContains();
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Include extends BackboneElement {
        private String system;
        private String version;
        private List<Concept> concept;
        private List<Filter> filter;
        private List<String> valueSet;
        private String copyright;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Concept extends BackboneElement {
        private String code;
        private String display;
        private List<Designation> designation;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Designation extends BackboneElement {
        private String language;
        private Coding use;
        private List<Coding> additionalUse;
        private String value;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Filter extends BackboneElement {
        private String property;
        private String op;
        private String value;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Parameter extends BackboneElement {
        private String name;
        private String valueString;
        private Boolean valueBoolean;
        private Integer valueInteger;
        private BigDecimal valueDecimal;
        private String valueUri;
        private String valueCode;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime valueDateTime;
    }

    /** {@code ValueSet.expansion.property} — a property the expansion's concepts carry. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ExpansionProperty extends BackboneElement {
        private String code;
        private String uri;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Contains extends BackboneElement {
        private String system;

        @JsonProperty("abstract")
        private Boolean abstract_;

        private Boolean inactive;
        private String version;
        private String code;
        private String display;
        private List<Designation> designation;
        private List<ContainsProperty> property;
        private List<Contains> contains;
    }

    /** {@code ValueSet.expansion.contains.property} — a property value of an expanded concept. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ContainsProperty extends BackboneElement {
        private String code;
        private String valueCode;
        private Coding valueCoding;
        private String valueString;
        private Integer valueInteger;
        private Boolean valueBoolean;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime valueDateTime;

        private BigDecimal valueDecimal;
        private List<ContainsSubProperty> subProperty;
    }

    /** {@code ValueSet.expansion.contains.property.subProperty}. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ContainsSubProperty extends BackboneElement {
        private String code;
        private String valueCode;
        private Coding valueCoding;
        private String valueString;
        private Integer valueInteger;
        private Boolean valueBoolean;

        @JsonFormat(shape = JsonFormat.Shape.STRING)
        private OffsetDateTime valueDateTime;

        private BigDecimal valueDecimal;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ValueSet", fhirVersion = "4.0.1")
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
        "immutable",
        "purpose",
        "copyright",
        "compose",
        "expansion"
    })
    public static class R4 extends ValueSet {
        private Compose compose;

        private Expansion expansion;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"lockedDate", "inactive", "include", "exclude"})
        public static class Compose extends ValueSet.Compose {
            private List<Include> include;

            private List<Include> exclude;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"system", "version", "concept", "filter", "valueSet"})
            public static class Include extends ValueSet.Compose.Include {
                private List<Concept> concept;

                private List<Filter> filter;

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"code", "display", "designation"})
                public static class Concept extends ValueSet.Compose.Include.Concept {
                    private List<Designation> designation;

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    @ElementOrder({"language", "use", "value"})
                    public static class Designation extends ValueSet.Compose.Include.Concept.Designation {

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
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"property", "op", "value"})
                public static class Filter extends ValueSet.Compose.Include.Filter {

                    @Override
                    public Filter setProperty(String property) {
                        super.setProperty(property);
                        return this;
                    }

                    @Override
                    public Filter setOp(String op) {
                        super.setOp(op);
                        return this;
                    }

                    @Override
                    public Filter setValue(String value) {
                        super.setValue(value);
                        return this;
                    }
                }

                @Override
                public Include setSystem(String system) {
                    super.setSystem(system);
                    return this;
                }

                @Override
                public Include setVersion(String version) {
                    super.setVersion(version);
                    return this;
                }

                @Override
                public Include setValueSet(List<String> valueSet) {
                    super.setValueSet(valueSet);
                    return this;
                }
            }

            @Override
            public Compose setLockedDate(java.time.LocalDate lockedDate) {
                super.setLockedDate(lockedDate);
                return this;
            }

            @Override
            public Compose setInactive(Boolean inactive) {
                super.setInactive(inactive);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"identifier", "timestamp", "total", "offset", "parameter", "contains"})
        public static class Expansion extends ValueSet.Expansion {
            private List<Contains> contains;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"system", "abstract", "inactive", "version", "code", "display", "designation", "contains"})
            public static class Contains extends ValueSet.Expansion.Contains {
                private List<Compose.Include.Concept.Designation> designation;

                private List<Contains> contains;

                @Override
                public Contains setSystem(String system) {
                    super.setSystem(system);
                    return this;
                }

                @Override
                public Contains setAbstract_(Boolean abstract_) {
                    super.setAbstract_(abstract_);
                    return this;
                }

                @Override
                public Contains setInactive(Boolean inactive) {
                    super.setInactive(inactive);
                    return this;
                }

                @Override
                public Contains setVersion(String version) {
                    super.setVersion(version);
                    return this;
                }

                @Override
                public Contains setCode(String code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Contains setDisplay(String display) {
                    super.setDisplay(display);
                    return this;
                }
            }

            @Override
            public Expansion setIdentifier(String identifier) {
                super.setIdentifier(identifier);
                return this;
            }

            @Override
            public Expansion setTimestamp(OffsetDateTime timestamp) {
                super.setTimestamp(timestamp);
                return this;
            }

            @Override
            public Expansion setTotal(Integer total) {
                super.setTotal(total);
                return this;
            }

            @Override
            public Expansion setOffset(Integer offset) {
                super.setOffset(offset);
                return this;
            }

            @Override
            public Expansion setParameter(List<Parameter> parameter) {
                super.setParameter(parameter);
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
        public R4 setImmutable(Boolean immutable) {
            super.setImmutable(immutable);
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
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ValueSet", fhirVersion = "5.0.0")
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
        "immutable",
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
        "compose",
        "expansion",
        "scope"
    })
    public static class R5 extends ValueSet {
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

        private Compose compose;
        private Expansion expansion;
        private Scope scope;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"lockedDate", "inactive", "include", "exclude", "property"})
        public static class Compose extends ValueSet.Compose {
            private List<Include> include;
            private List<Include> exclude;
            private List<String> property;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"system", "version", "concept", "filter", "valueSet", "copyright"})
            public static class Include extends ValueSet.Compose.Include {
                private List<Concept> concept;

                private List<Filter> filter;

                private String copyright;

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"code", "display", "designation"})
                public static class Concept extends ValueSet.Compose.Include.Concept {
                    private List<Designation> designation;

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    @ElementOrder({"language", "use", "additionalUse", "value"})
                    public static class Designation extends ValueSet.Compose.Include.Concept.Designation {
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
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"property", "op", "value"})
                public static class Filter extends ValueSet.Compose.Include.Filter {

                    @Override
                    public Filter setProperty(String property) {
                        super.setProperty(property);
                        return this;
                    }

                    @Override
                    public Filter setOp(String op) {
                        super.setOp(op);
                        return this;
                    }

                    @Override
                    public Filter setValue(String value) {
                        super.setValue(value);
                        return this;
                    }
                }

                @Override
                public Include setSystem(String system) {
                    super.setSystem(system);
                    return this;
                }

                @Override
                public Include setVersion(String version) {
                    super.setVersion(version);
                    return this;
                }

                @Override
                public Include setValueSet(List<String> valueSet) {
                    super.setValueSet(valueSet);
                    return this;
                }
            }

            @Override
            public Compose setLockedDate(java.time.LocalDate lockedDate) {
                super.setLockedDate(lockedDate);
                return this;
            }

            @Override
            public Compose setInactive(Boolean inactive) {
                super.setInactive(inactive);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"identifier", "next", "timestamp", "total", "offset", "parameter", "property", "contains"})
        public static class Expansion extends ValueSet.Expansion {
            private String next;
            private List<ExpansionProperty> property;
            private List<Contains> contains;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Property extends BackboneElement {
                private String code;

                private String uri;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "system",
                "abstract",
                "inactive",
                "version",
                "code",
                "display",
                "designation",
                "property",
                "contains"
            })
            public static class Contains extends ValueSet.Expansion.Contains {
                private List<Compose.Include.Concept.Designation> designation;

                private List<Property> property;

                private List<Contains> contains;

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

                    private List<SubProperty> subProperty;

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    public static class SubProperty extends BackboneElement {
                        private String code;

                        private String valueCode;

                        private Coding valueCoding;

                        private String valueString;

                        private Integer valueInteger;

                        private Boolean valueBoolean;

                        private OffsetDateTime valueDateTime;

                        private BigDecimal valueDecimal;
                    }
                }

                @Override
                public Contains setSystem(String system) {
                    super.setSystem(system);
                    return this;
                }

                @Override
                public Contains setAbstract_(Boolean abstract_) {
                    super.setAbstract_(abstract_);
                    return this;
                }

                @Override
                public Contains setInactive(Boolean inactive) {
                    super.setInactive(inactive);
                    return this;
                }

                @Override
                public Contains setVersion(String version) {
                    super.setVersion(version);
                    return this;
                }

                @Override
                public Contains setCode(String code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Contains setDisplay(String display) {
                    super.setDisplay(display);
                    return this;
                }
            }

            @Override
            public Expansion setIdentifier(String identifier) {
                super.setIdentifier(identifier);
                return this;
            }

            @Override
            public Expansion setTimestamp(OffsetDateTime timestamp) {
                super.setTimestamp(timestamp);
                return this;
            }

            @Override
            public Expansion setTotal(Integer total) {
                super.setTotal(total);
                return this;
            }

            @Override
            public Expansion setOffset(Integer offset) {
                super.setOffset(offset);
                return this;
            }

            @Override
            public Expansion setParameter(List<Parameter> parameter) {
                super.setParameter(parameter);
                return this;
            }
        }

        /** {@code ValueSet.scope} — a description of the criteria used to define the value set. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Scope extends BackboneElement {
            private String inclusionCriteria;
            private String exclusionCriteria;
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
        public R5 setImmutable(Boolean immutable) {
            super.setImmutable(immutable);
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
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ValueSet", fhirVersion = "6.0.0-snapshot1")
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
        "immutable",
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
        "compose",
        "expansion"
    })
    public static class R6 extends ValueSet {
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

        private Compose compose;

        private Expansion expansion;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"lockedDate", "inactive", "include", "exclude", "property"})
        public static class Compose extends ValueSet.Compose {
            private List<Include> include;

            private List<Include> exclude;

            private List<String> property;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"system", "version", "concept", "filter", "valueSet", "copyright"})
            public static class Include extends ValueSet.Compose.Include {
                private List<Concept> concept;

                private List<Filter> filter;

                private String copyright;

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"code", "display", "designation"})
                public static class Concept extends ValueSet.Compose.Include.Concept {
                    private List<Designation> designation;

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    @ElementOrder({"language", "use", "additionalUse", "value"})
                    public static class Designation extends ValueSet.Compose.Include.Concept.Designation {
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
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"property", "op", "value", "filter"})
                public static class Filter extends ValueSet.Compose.Include.Filter {
                    private List<Filter> filter;

                    @Override
                    public Filter setProperty(String property) {
                        super.setProperty(property);
                        return this;
                    }

                    @Override
                    public Filter setOp(String op) {
                        super.setOp(op);
                        return this;
                    }

                    @Override
                    public Filter setValue(String value) {
                        super.setValue(value);
                        return this;
                    }
                }

                @Override
                public Include setSystem(String system) {
                    super.setSystem(system);
                    return this;
                }

                @Override
                public Include setVersion(String version) {
                    super.setVersion(version);
                    return this;
                }

                @Override
                public Include setValueSet(List<String> valueSet) {
                    super.setValueSet(valueSet);
                    return this;
                }
            }

            @Override
            public Compose setLockedDate(java.time.LocalDate lockedDate) {
                super.setLockedDate(lockedDate);
                return this;
            }

            @Override
            public Compose setInactive(Boolean inactive) {
                super.setInactive(inactive);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"identifier", "next", "timestamp", "total", "offset", "parameter", "property", "contains"})
        public static class Expansion extends ValueSet.Expansion {
            private String next;

            private List<Property> property;

            private List<Contains> contains;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Property extends BackboneElement {
                private String code;

                private String uri;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "system",
                "abstract",
                "inactive",
                "version",
                "code",
                "display",
                "designation",
                "property",
                "contains"
            })
            public static class Contains extends ValueSet.Expansion.Contains {
                private List<Compose.Include.Concept.Designation> designation;

                private List<Property> property;

                private List<Contains> contains;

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

                    private List<SubProperty> subProperty;

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    public static class SubProperty extends BackboneElement {
                        private String code;

                        private String valueCode;

                        private Coding valueCoding;

                        private String valueString;

                        private Integer valueInteger;

                        private Boolean valueBoolean;

                        private OffsetDateTime valueDateTime;

                        private BigDecimal valueDecimal;
                    }
                }

                @Override
                public Contains setSystem(String system) {
                    super.setSystem(system);
                    return this;
                }

                @Override
                public Contains setAbstract_(Boolean abstract_) {
                    super.setAbstract_(abstract_);
                    return this;
                }

                @Override
                public Contains setInactive(Boolean inactive) {
                    super.setInactive(inactive);
                    return this;
                }

                @Override
                public Contains setVersion(String version) {
                    super.setVersion(version);
                    return this;
                }

                @Override
                public Contains setCode(String code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Contains setDisplay(String display) {
                    super.setDisplay(display);
                    return this;
                }
            }

            @Override
            public Expansion setIdentifier(String identifier) {
                super.setIdentifier(identifier);
                return this;
            }

            @Override
            public Expansion setTimestamp(OffsetDateTime timestamp) {
                super.setTimestamp(timestamp);
                return this;
            }

            @Override
            public Expansion setTotal(Integer total) {
                super.setTotal(total);
                return this;
            }

            @Override
            public Expansion setOffset(Integer offset) {
                super.setOffset(offset);
                return this;
            }

            @Override
            public Expansion setParameter(List<Parameter> parameter) {
                super.setParameter(parameter);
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
        public R6 setImmutable(Boolean immutable) {
            super.setImmutable(immutable);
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
    }
}
