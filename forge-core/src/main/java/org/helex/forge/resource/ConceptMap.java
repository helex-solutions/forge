package org.helex.forge.resource;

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
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR ConceptMap — a mapping of concepts from one code system to another.
 *
 * <p>The nested {@code Group}/{@code Element}/{@code Target}/{@code DependsOn} backbone is typed.
 *
 * <p>See https://hl7.org/fhir/conceptmap.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ConceptMap")
public abstract class ConceptMap extends DomainResource {
    private String url;

    private String version;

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

    public abstract List<? extends Group> getGroup();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Group extends BackboneElement {
        private String source;

        private String target;

        public abstract List<? extends Element> getElement();

        public abstract Unmapped getUnmapped();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Element extends BackboneElement {
            private String code;

            private String display;

            public abstract List<? extends Target> getTarget();

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class Target extends BackboneElement {
                private String code;

                private String display;

                private String comment;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Unmapped extends BackboneElement {
            private String mode;

            private String code;

            private String display;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ConceptMap", fhirVersion = "4.0.1")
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
        "sourceUri",
        "sourceCanonical",
        "targetUri",
        "targetCanonical",
        "group"
    })
    public static class R4 extends ConceptMap {
        private Identifier identifier;

        private String sourceUri;

        private String sourceCanonical;

        private String targetUri;

        private String targetCanonical;

        private List<Group> group;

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

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"source", "sourceVersion", "target", "targetVersion", "element", "unmapped"})
        public static class Group extends ConceptMap.Group {
            private String sourceVersion;

            private String targetVersion;

            private List<Element> element;

            private Unmapped unmapped;

            @Override
            public Group setSource(String source) {
                super.setSource(source);
                return this;
            }

            @Override
            public Group setTarget(String target) {
                super.setTarget(target);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "display", "target"})
            public static class Element extends ConceptMap.Group.Element {
                private List<Target> target;

                @Override
                public Element setCode(String code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Element setDisplay(String display) {
                    super.setDisplay(display);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"code", "display", "equivalence", "comment", "dependsOn", "product"})
                public static class Target extends ConceptMap.Group.Element.Target {
                    private String equivalence;

                    private List<DependsOn> dependsOn;

                    private List<DependsOn> product;

                    @Override
                    public Target setCode(String code) {
                        super.setCode(code);
                        return this;
                    }

                    @Override
                    public Target setDisplay(String display) {
                        super.setDisplay(display);
                        return this;
                    }

                    @Override
                    public Target setComment(String comment) {
                        super.setComment(comment);
                        return this;
                    }

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    public static class DependsOn extends BackboneElement {
                        private String property;

                        private String system;

                        private String value;

                        private String display;
                    }
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"mode", "code", "display", "url"})
            public static class Unmapped extends ConceptMap.Group.Unmapped {
                private String url;

                @Override
                public Unmapped setMode(String mode) {
                    super.setMode(mode);
                    return this;
                }

                @Override
                public Unmapped setCode(String code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Unmapped setDisplay(String display) {
                    super.setDisplay(display);
                    return this;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ConceptMap", fhirVersion = "5.0.0")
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
        "property",
        "additionalAttribute",
        "sourceScopeUri",
        "sourceScopeCanonical",
        "targetScopeUri",
        "targetScopeCanonical",
        "group"
    })
    public static class R5 extends ConceptMap {
        private List<Identifier> identifier;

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

        private List<Property> property;

        private List<AdditionalAttribute> additionalAttribute;

        private String sourceScopeUri;

        private String sourceScopeCanonical;

        private String targetScopeUri;

        private String targetScopeCanonical;

        private List<Group> group;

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

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Property extends BackboneElement {
            private String code;

            private String uri;

            private String description;

            private String type;

            private String system;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class AdditionalAttribute extends BackboneElement {
            private String code;

            private String uri;

            private String description;

            private String type;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"source", "target", "element", "unmapped"})
        public static class Group extends ConceptMap.Group {
            private List<Element> element;

            private Unmapped unmapped;

            @Override
            public Group setSource(String source) {
                super.setSource(source);
                return this;
            }

            @Override
            public Group setTarget(String target) {
                super.setTarget(target);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "display", "valueSet", "noMap", "target"})
            public static class Element extends ConceptMap.Group.Element {
                private String valueSet;

                private Boolean noMap;

                private List<Target> target;

                @Override
                public Element setCode(String code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Element setDisplay(String display) {
                    super.setDisplay(display);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "code",
                    "display",
                    "valueSet",
                    "relationship",
                    "comment",
                    "property",
                    "dependsOn",
                    "product"
                })
                public static class Target extends ConceptMap.Group.Element.Target {
                    private String valueSet;

                    private String relationship;

                    private List<Property> property;

                    private List<DependsOn> dependsOn;

                    private List<DependsOn> product;

                    @Override
                    public Target setCode(String code) {
                        super.setCode(code);
                        return this;
                    }

                    @Override
                    public Target setDisplay(String display) {
                        super.setDisplay(display);
                        return this;
                    }

                    @Override
                    public Target setComment(String comment) {
                        super.setComment(comment);
                        return this;
                    }

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    public static class Property extends BackboneElement {
                        private String code;

                        private Coding valueCoding;

                        private String valueString;

                        private Integer valueInteger;

                        private Boolean valueBoolean;

                        private OffsetDateTime valueDateTime;

                        private BigDecimal valueDecimal;

                        private String valueCode;
                    }

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    public static class DependsOn extends BackboneElement {
                        private String attribute;

                        private String valueCode;

                        private Coding valueCoding;

                        private String valueString;

                        private Boolean valueBoolean;

                        private Quantity valueQuantity;

                        private String valueSet;
                    }
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"mode", "code", "display", "valueSet", "relationship", "otherMap"})
            public static class Unmapped extends ConceptMap.Group.Unmapped {
                private String valueSet;

                private String relationship;

                private String otherMap;

                @Override
                public Unmapped setMode(String mode) {
                    super.setMode(mode);
                    return this;
                }

                @Override
                public Unmapped setCode(String code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Unmapped setDisplay(String display) {
                    super.setDisplay(display);
                    return this;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ConceptMap", fhirVersion = "6.0.0-snapshot1")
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
        "property",
        "additionalAttribute",
        "allowedRelationship",
        "sourceScopeUri",
        "sourceScopeCanonical",
        "targetScopeUri",
        "targetScopeCanonical",
        "group"
    })
    public static class R6 extends ConceptMap {
        private List<Identifier> identifier;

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

        private List<Property> property;

        private List<AdditionalAttribute> additionalAttribute;

        private List<String> allowedRelationship;

        private String sourceScopeUri;

        private String sourceScopeCanonical;

        private String targetScopeUri;

        private String targetScopeCanonical;

        private List<Group> group;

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

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Property extends BackboneElement {
            private String code;

            private String uri;

            private String description;

            private String type;

            private String system;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class AdditionalAttribute extends BackboneElement {
            private String code;

            private String uri;

            private String description;

            private String type;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"source", "target", "element", "unmapped"})
        public static class Group extends ConceptMap.Group {
            private List<Element> element;

            private Unmapped unmapped;

            @Override
            public Group setSource(String source) {
                super.setSource(source);
                return this;
            }

            @Override
            public Group setTarget(String target) {
                super.setTarget(target);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "display", "valueSet", "noMap", "comment", "target"})
            public static class Element extends ConceptMap.Group.Element {
                private String valueSet;

                private Boolean noMap;

                private String comment;

                private List<Target> target;

                @Override
                public Element setCode(String code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Element setDisplay(String display) {
                    super.setDisplay(display);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "code",
                    "display",
                    "valueSet",
                    "relationship",
                    "comment",
                    "property",
                    "dependsOn",
                    "product"
                })
                public static class Target extends ConceptMap.Group.Element.Target {
                    private String valueSet;

                    private String relationship;

                    private List<Property> property;

                    private List<DependsOn> dependsOn;

                    private List<DependsOn> product;

                    @Override
                    public Target setCode(String code) {
                        super.setCode(code);
                        return this;
                    }

                    @Override
                    public Target setDisplay(String display) {
                        super.setDisplay(display);
                        return this;
                    }

                    @Override
                    public Target setComment(String comment) {
                        super.setComment(comment);
                        return this;
                    }

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    public static class Property extends BackboneElement {
                        private String code;

                        private Coding valueCoding;

                        private String valueString;

                        private Integer valueInteger;

                        private Boolean valueBoolean;

                        private OffsetDateTime valueDateTime;

                        private BigDecimal valueDecimal;

                        private String valueCode;
                    }

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    public static class DependsOn extends BackboneElement {
                        private String attribute;

                        private String valueCode;

                        private Coding valueCoding;

                        private String valueString;

                        private Boolean valueBoolean;

                        private Quantity valueQuantity;

                        private String valueSet;
                    }
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"mode", "code", "display", "comment", "valueSet", "relationship", "otherMap"})
            public static class Unmapped extends ConceptMap.Group.Unmapped {
                private String comment;

                private String valueSet;

                private String relationship;

                private String otherMap;

                @Override
                public Unmapped setMode(String mode) {
                    super.setMode(mode);
                    return this;
                }

                @Override
                public Unmapped setCode(String code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Unmapped setDisplay(String display) {
                    super.setDisplay(display);
                    return this;
                }
            }
        }
    }
}
