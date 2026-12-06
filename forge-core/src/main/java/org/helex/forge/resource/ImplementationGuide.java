package org.helex.forge.resource;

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
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR ImplementationGuide — a set of rules about how FHIR resources are used together to
 * solve a particular problem. HelexEMR uses this for its own IG and the national IGs it implements.
 *
 * <p>See https://hl7.org/fhir/implementationguide.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImplementationGuide")
public abstract class ImplementationGuide extends DomainResource {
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

    private String copyright;

    private String packageId;

    private String license;

    private List<String> fhirVersion;

    private List<Global> global;

    public abstract List<? extends DependsOn> getDependsOn();

    public abstract Definition getDefinition();

    public abstract Manifest getManifest();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Global extends BackboneElement {
        private String type;

        private String profile;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class DependsOn extends BackboneElement {
        private String uri;

        private String packageId;

        private String version;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Definition extends BackboneElement {
        private List<Grouping> grouping;

        private List<Template> template;

        public abstract List<? extends Resource> getResource();

        public abstract Page getPage();

        public abstract List<? extends Parameter> getParameter();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Grouping extends BackboneElement {
            private String name;

            private String description;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Template extends BackboneElement {
            private String code;

            private String source;

            private String scope;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Resource extends BackboneElement {
            private Reference reference;

            private List<String> fhirVersion;

            private String name;

            private String description;

            private String groupingId;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Page extends BackboneElement {
            private String title;

            private String generation;

            public abstract List<? extends Page> getPage();
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Parameter extends BackboneElement {
            private String value;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Manifest extends BackboneElement {
        private String rendering;

        private List<Page> page;

        private List<String> image;

        private List<String> other;

        public abstract List<? extends Resource> getResource();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Page extends BackboneElement {
            private String name;

            private String title;

            private List<String> anchor;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Resource extends BackboneElement {
            private Reference reference;

            private String relativePath;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImplementationGuide", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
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
        "copyright",
        "packageId",
        "license",
        "fhirVersion",
        "dependsOn",
        "global",
        "definition",
        "manifest"
    })
    public static class R4 extends ImplementationGuide {
        private List<DependsOn> dependsOn;

        private Definition definition;

        private Manifest manifest;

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
        public R4 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R4 setPackageId(String packageId) {
            super.setPackageId(packageId);
            return this;
        }

        @Override
        public R4 setLicense(String license) {
            super.setLicense(license);
            return this;
        }

        @Override
        public R4 setFhirVersion(List<String> fhirVersion) {
            super.setFhirVersion(fhirVersion);
            return this;
        }

        @Override
        public R4 setGlobal(List<Global> global) {
            super.setGlobal(global);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"uri", "packageId", "version"})
        public static class DependsOn extends ImplementationGuide.DependsOn {
            @Override
            public DependsOn setUri(String uri) {
                super.setUri(uri);
                return this;
            }

            @Override
            public DependsOn setPackageId(String packageId) {
                super.setPackageId(packageId);
                return this;
            }

            @Override
            public DependsOn setVersion(String version) {
                super.setVersion(version);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"grouping", "resource", "page", "parameter", "template"})
        public static class Definition extends ImplementationGuide.Definition {
            private List<Resource> resource;

            private Page page;

            private List<Parameter> parameter;

            @Override
            public Definition setGrouping(List<ImplementationGuide.Definition.Grouping> grouping) {
                super.setGrouping(grouping);
                return this;
            }

            @Override
            public Definition setTemplate(List<ImplementationGuide.Definition.Template> template) {
                super.setTemplate(template);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "reference",
                "fhirVersion",
                "name",
                "description",
                "exampleBoolean",
                "exampleCanonical",
                "groupingId"
            })
            public static class Resource extends ImplementationGuide.Definition.Resource {
                private Boolean exampleBoolean;

                private String exampleCanonical;

                @Override
                public Resource setReference(Reference reference) {
                    super.setReference(reference);
                    return this;
                }

                @Override
                public Resource setFhirVersion(List<String> fhirVersion) {
                    super.setFhirVersion(fhirVersion);
                    return this;
                }

                @Override
                public Resource setName(String name) {
                    super.setName(name);
                    return this;
                }

                @Override
                public Resource setDescription(String description) {
                    super.setDescription(description);
                    return this;
                }

                @Override
                public Resource setGroupingId(String groupingId) {
                    super.setGroupingId(groupingId);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"nameUrl", "nameReference", "title", "generation", "page"})
            public static class Page extends ImplementationGuide.Definition.Page {
                private String nameUrl;

                private Reference nameReference;

                private List<Page> page;

                @Override
                public Page setTitle(String title) {
                    super.setTitle(title);
                    return this;
                }

                @Override
                public Page setGeneration(String generation) {
                    super.setGeneration(generation);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "value"})
            public static class Parameter extends ImplementationGuide.Definition.Parameter {
                private String code;

                @Override
                public Parameter setValue(String value) {
                    super.setValue(value);
                    return this;
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"rendering", "resource", "page", "image", "other"})
        public static class Manifest extends ImplementationGuide.Manifest {
            private List<Resource> resource;

            @Override
            public Manifest setRendering(String rendering) {
                super.setRendering(rendering);
                return this;
            }

            @Override
            public Manifest setPage(List<ImplementationGuide.Manifest.Page> page) {
                super.setPage(page);
                return this;
            }

            @Override
            public Manifest setImage(List<String> image) {
                super.setImage(image);
                return this;
            }

            @Override
            public Manifest setOther(List<String> other) {
                super.setOther(other);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"reference", "exampleBoolean", "exampleCanonical", "relativePath"})
            public static class Resource extends ImplementationGuide.Manifest.Resource {
                private Boolean exampleBoolean;

                private String exampleCanonical;

                @Override
                public Resource setReference(Reference reference) {
                    super.setReference(reference);
                    return this;
                }

                @Override
                public Resource setRelativePath(String relativePath) {
                    super.setRelativePath(relativePath);
                    return this;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImplementationGuide", fhirVersion = "5.0.0")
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
        "packageId",
        "license",
        "fhirVersion",
        "dependsOn",
        "global",
        "definition",
        "manifest"
    })
    public static class R5 extends ImplementationGuide {
        private List<Identifier> identifier;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String purpose;

        private String copyrightLabel;

        private List<DependsOn> dependsOn;

        private Definition definition;

        private Manifest manifest;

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
        public R5 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R5 setPackageId(String packageId) {
            super.setPackageId(packageId);
            return this;
        }

        @Override
        public R5 setLicense(String license) {
            super.setLicense(license);
            return this;
        }

        @Override
        public R5 setFhirVersion(List<String> fhirVersion) {
            super.setFhirVersion(fhirVersion);
            return this;
        }

        @Override
        public R5 setGlobal(List<Global> global) {
            super.setGlobal(global);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"uri", "packageId", "version", "reason"})
        public static class DependsOn extends ImplementationGuide.DependsOn {
            private String reason;

            @Override
            public DependsOn setUri(String uri) {
                super.setUri(uri);
                return this;
            }

            @Override
            public DependsOn setPackageId(String packageId) {
                super.setPackageId(packageId);
                return this;
            }

            @Override
            public DependsOn setVersion(String version) {
                super.setVersion(version);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"grouping", "resource", "page", "parameter", "template"})
        public static class Definition extends ImplementationGuide.Definition {
            private List<Resource> resource;

            private Page page;

            private List<Parameter> parameter;

            @Override
            public Definition setGrouping(List<ImplementationGuide.Definition.Grouping> grouping) {
                super.setGrouping(grouping);
                return this;
            }

            @Override
            public Definition setTemplate(List<ImplementationGuide.Definition.Template> template) {
                super.setTemplate(template);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"reference", "fhirVersion", "name", "description", "isExample", "profile", "groupingId"})
            public static class Resource extends ImplementationGuide.Definition.Resource {
                private Boolean isExample;

                private List<String> profile;

                @Override
                public Resource setReference(Reference reference) {
                    super.setReference(reference);
                    return this;
                }

                @Override
                public Resource setFhirVersion(List<String> fhirVersion) {
                    super.setFhirVersion(fhirVersion);
                    return this;
                }

                @Override
                public Resource setName(String name) {
                    super.setName(name);
                    return this;
                }

                @Override
                public Resource setDescription(String description) {
                    super.setDescription(description);
                    return this;
                }

                @Override
                public Resource setGroupingId(String groupingId) {
                    super.setGroupingId(groupingId);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"sourceUrl", "sourceString", "sourceMarkdown", "name", "title", "generation", "page"})
            public static class Page extends ImplementationGuide.Definition.Page {
                private String sourceUrl;

                private String sourceString;

                private String sourceMarkdown;

                private String name;

                private List<Page> page;

                @Override
                public Page setTitle(String title) {
                    super.setTitle(title);
                    return this;
                }

                @Override
                public Page setGeneration(String generation) {
                    super.setGeneration(generation);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "value"})
            public static class Parameter extends ImplementationGuide.Definition.Parameter {
                private Coding code;

                @Override
                public Parameter setValue(String value) {
                    super.setValue(value);
                    return this;
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"rendering", "resource", "page", "image", "other"})
        public static class Manifest extends ImplementationGuide.Manifest {
            private List<Resource> resource;

            @Override
            public Manifest setRendering(String rendering) {
                super.setRendering(rendering);
                return this;
            }

            @Override
            public Manifest setPage(List<ImplementationGuide.Manifest.Page> page) {
                super.setPage(page);
                return this;
            }

            @Override
            public Manifest setImage(List<String> image) {
                super.setImage(image);
                return this;
            }

            @Override
            public Manifest setOther(List<String> other) {
                super.setOther(other);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"reference", "isExample", "profile", "relativePath"})
            public static class Resource extends ImplementationGuide.Manifest.Resource {
                private Boolean isExample;

                private List<String> profile;

                @Override
                public Resource setReference(Reference reference) {
                    super.setReference(reference);
                    return this;
                }

                @Override
                public Resource setRelativePath(String relativePath) {
                    super.setRelativePath(relativePath);
                    return this;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ImplementationGuide", fhirVersion = "6.0.0-snapshot1")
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
        "packageId",
        "license",
        "fhirVersion",
        "dependsOn",
        "global",
        "definition",
        "manifest"
    })
    public static class R6 extends ImplementationGuide {
        private List<Identifier> identifier;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String purpose;

        private String copyrightLabel;

        private List<DependsOn> dependsOn;

        private Definition definition;

        private Manifest manifest;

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
        public R6 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R6 setPackageId(String packageId) {
            super.setPackageId(packageId);
            return this;
        }

        @Override
        public R6 setLicense(String license) {
            super.setLicense(license);
            return this;
        }

        @Override
        public R6 setFhirVersion(List<String> fhirVersion) {
            super.setFhirVersion(fhirVersion);
            return this;
        }

        @Override
        public R6 setGlobal(List<Global> global) {
            super.setGlobal(global);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"uri", "packageId", "version", "reason"})
        public static class DependsOn extends ImplementationGuide.DependsOn {
            private String reason;

            @Override
            public DependsOn setUri(String uri) {
                super.setUri(uri);
                return this;
            }

            @Override
            public DependsOn setPackageId(String packageId) {
                super.setPackageId(packageId);
                return this;
            }

            @Override
            public DependsOn setVersion(String version) {
                super.setVersion(version);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"grouping", "resource", "page", "parameter", "template"})
        public static class Definition extends ImplementationGuide.Definition {
            private List<Resource> resource;

            private Page page;

            private List<Parameter> parameter;

            @Override
            public Definition setGrouping(List<ImplementationGuide.Definition.Grouping> grouping) {
                super.setGrouping(grouping);
                return this;
            }

            @Override
            public Definition setTemplate(List<ImplementationGuide.Definition.Template> template) {
                super.setTemplate(template);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"reference", "fhirVersion", "name", "description", "isExample", "profile", "groupingId"})
            public static class Resource extends ImplementationGuide.Definition.Resource {
                private Boolean isExample;

                private List<String> profile;

                @Override
                public Resource setReference(Reference reference) {
                    super.setReference(reference);
                    return this;
                }

                @Override
                public Resource setFhirVersion(List<String> fhirVersion) {
                    super.setFhirVersion(fhirVersion);
                    return this;
                }

                @Override
                public Resource setName(String name) {
                    super.setName(name);
                    return this;
                }

                @Override
                public Resource setDescription(String description) {
                    super.setDescription(description);
                    return this;
                }

                @Override
                public Resource setGroupingId(String groupingId) {
                    super.setGroupingId(groupingId);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"sourceUrl", "sourceString", "sourceMarkdown", "name", "title", "generation", "page"})
            public static class Page extends ImplementationGuide.Definition.Page {
                private String sourceUrl;

                private String sourceString;

                private String sourceMarkdown;

                private String name;

                private List<Page> page;

                @Override
                public Page setTitle(String title) {
                    super.setTitle(title);
                    return this;
                }

                @Override
                public Page setGeneration(String generation) {
                    super.setGeneration(generation);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "value"})
            public static class Parameter extends ImplementationGuide.Definition.Parameter {
                private Coding code;

                @Override
                public Parameter setValue(String value) {
                    super.setValue(value);
                    return this;
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"rendering", "resource", "page", "image", "other"})
        public static class Manifest extends ImplementationGuide.Manifest {
            private List<Resource> resource;

            @Override
            public Manifest setRendering(String rendering) {
                super.setRendering(rendering);
                return this;
            }

            @Override
            public Manifest setPage(List<ImplementationGuide.Manifest.Page> page) {
                super.setPage(page);
                return this;
            }

            @Override
            public Manifest setImage(List<String> image) {
                super.setImage(image);
                return this;
            }

            @Override
            public Manifest setOther(List<String> other) {
                super.setOther(other);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"reference", "isExample", "profile", "relativePath"})
            public static class Resource extends ImplementationGuide.Manifest.Resource {
                private Boolean isExample;

                private List<String> profile;

                @Override
                public Resource setReference(Reference reference) {
                    super.setReference(reference);
                    return this;
                }

                @Override
                public Resource setRelativePath(String relativePath) {
                    super.setRelativePath(relativePath);
                    return this;
                }
            }
        }
    }
}
