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
 * FHIR CapabilityStatement — documents a set of capabilities of a FHIR server, client, or
 * similar implementation.
 *
 * <p>This Forge port covers the top-level metadata plus the {@code rest} backbone with
 * {@code resource}/{@code operation}/{@code searchParam} inner classes — enough for a FHIR
 * server to publish its capabilities.
 *
 * <p>See https://hl7.org/fhir/capabilitystatement.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CapabilityStatement")
public abstract class CapabilityStatement extends DomainResource {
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

    private String kind;

    private List<String> instantiates;

    private List<String> imports;

    private Software software;

    private Implementation implementation;

    private String fhirVersion;

    private List<String> format;

    private List<String> patchFormat;

    private List<String> implementationGuide;

    private List<Messaging> messaging;

    private List<Document> document;

    public abstract List<? extends Rest> getRest();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Software extends BackboneElement {
        private String name;

        private String version;

        private OffsetDateTime releaseDate;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Implementation extends BackboneElement {
        private String description;

        private String url;

        private Reference custodian;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Messaging extends BackboneElement {
        private List<Endpoint> endpoint;

        private Integer reliableCache;

        private String documentation;

        private List<SupportedMessage> supportedMessage;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Endpoint extends BackboneElement {
            private Coding protocol;

            private String address;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SupportedMessage extends BackboneElement {
            private String mode;

            private String definition;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Document extends BackboneElement {
        private String mode;

        private String documentation;

        private String profile;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Rest extends BackboneElement {
        private String mode;

        private String documentation;

        private Security security;

        private List<Interaction> interaction;

        private List<Resource.SearchParam> searchParam;

        private List<Resource.Operation> operation;

        private List<String> compartment;

        public abstract List<? extends Resource> getResource();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Security extends BackboneElement {
            private Boolean cors;

            private List<CodeableConcept> service;

            private String description;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Interaction extends BackboneElement {
            private String code;

            private String documentation;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Resource extends BackboneElement {
            private String type;

            private String profile;

            private List<String> supportedProfile;

            private String documentation;

            private List<Interaction> interaction;

            private String versioning;

            private Boolean readHistory;

            private Boolean updateCreate;

            private Boolean conditionalCreate;

            private String conditionalRead;

            private Boolean conditionalUpdate;

            private String conditionalDelete;

            private List<String> referencePolicy;

            private List<String> searchInclude;

            private List<String> searchRevInclude;

            private List<SearchParam> searchParam;

            private List<Operation> operation;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Interaction extends BackboneElement {
                private String code;

                private String documentation;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class SearchParam extends BackboneElement {
                private String name;

                private String definition;

                private String type;

                private String documentation;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Operation extends BackboneElement {
                private String name;

                private String definition;

                private String documentation;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CapabilityStatement", fhirVersion = "4.0.1")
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
        "purpose",
        "copyright",
        "kind",
        "instantiates",
        "imports",
        "software",
        "implementation",
        "fhirVersion",
        "format",
        "patchFormat",
        "implementationGuide",
        "rest",
        "messaging",
        "document"
    })
    public static class R4 extends CapabilityStatement {
        private List<Rest> rest;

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

        @Override
        public R4 setKind(String kind) {
            super.setKind(kind);
            return this;
        }

        @Override
        public R4 setInstantiates(List<String> instantiates) {
            super.setInstantiates(instantiates);
            return this;
        }

        @Override
        public R4 setImports(List<String> imports) {
            super.setImports(imports);
            return this;
        }

        @Override
        public R4 setSoftware(Software software) {
            super.setSoftware(software);
            return this;
        }

        @Override
        public R4 setImplementation(Implementation implementation) {
            super.setImplementation(implementation);
            return this;
        }

        @Override
        public R4 setFhirVersion(String fhirVersion) {
            super.setFhirVersion(fhirVersion);
            return this;
        }

        @Override
        public R4 setFormat(List<String> format) {
            super.setFormat(format);
            return this;
        }

        @Override
        public R4 setPatchFormat(List<String> patchFormat) {
            super.setPatchFormat(patchFormat);
            return this;
        }

        @Override
        public R4 setImplementationGuide(List<String> implementationGuide) {
            super.setImplementationGuide(implementationGuide);
            return this;
        }

        @Override
        public R4 setMessaging(List<Messaging> messaging) {
            super.setMessaging(messaging);
            return this;
        }

        @Override
        public R4 setDocument(List<Document> document) {
            super.setDocument(document);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "mode",
            "documentation",
            "security",
            "resource",
            "interaction",
            "searchParam",
            "operation",
            "compartment"
        })
        public static class Rest extends CapabilityStatement.Rest {
            private List<Resource> resource;

            @Override
            public Rest setMode(String mode) {
                super.setMode(mode);
                return this;
            }

            @Override
            public Rest setDocumentation(String documentation) {
                super.setDocumentation(documentation);
                return this;
            }

            @Override
            public Rest setSecurity(CapabilityStatement.Rest.Security security) {
                super.setSecurity(security);
                return this;
            }

            @Override
            public Rest setInteraction(List<CapabilityStatement.Rest.Interaction> interaction) {
                super.setInteraction(interaction);
                return this;
            }

            @Override
            public Rest setSearchParam(List<CapabilityStatement.Rest.Resource.SearchParam> searchParam) {
                super.setSearchParam(searchParam);
                return this;
            }

            @Override
            public Rest setOperation(List<CapabilityStatement.Rest.Resource.Operation> operation) {
                super.setOperation(operation);
                return this;
            }

            @Override
            public Rest setCompartment(List<String> compartment) {
                super.setCompartment(compartment);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "type",
                "profile",
                "supportedProfile",
                "documentation",
                "interaction",
                "versioning",
                "readHistory",
                "updateCreate",
                "conditionalCreate",
                "conditionalRead",
                "conditionalUpdate",
                "conditionalDelete",
                "referencePolicy",
                "searchInclude",
                "searchRevInclude",
                "searchParam",
                "operation"
            })
            public static class Resource extends CapabilityStatement.Rest.Resource {
                @Override
                public Resource setType(String type) {
                    super.setType(type);
                    return this;
                }

                @Override
                public Resource setProfile(String profile) {
                    super.setProfile(profile);
                    return this;
                }

                @Override
                public Resource setSupportedProfile(List<String> supportedProfile) {
                    super.setSupportedProfile(supportedProfile);
                    return this;
                }

                @Override
                public Resource setDocumentation(String documentation) {
                    super.setDocumentation(documentation);
                    return this;
                }

                @Override
                public Resource setInteraction(List<CapabilityStatement.Rest.Resource.Interaction> interaction) {
                    super.setInteraction(interaction);
                    return this;
                }

                @Override
                public Resource setVersioning(String versioning) {
                    super.setVersioning(versioning);
                    return this;
                }

                @Override
                public Resource setReadHistory(Boolean readHistory) {
                    super.setReadHistory(readHistory);
                    return this;
                }

                @Override
                public Resource setUpdateCreate(Boolean updateCreate) {
                    super.setUpdateCreate(updateCreate);
                    return this;
                }

                @Override
                public Resource setConditionalCreate(Boolean conditionalCreate) {
                    super.setConditionalCreate(conditionalCreate);
                    return this;
                }

                @Override
                public Resource setConditionalRead(String conditionalRead) {
                    super.setConditionalRead(conditionalRead);
                    return this;
                }

                @Override
                public Resource setConditionalUpdate(Boolean conditionalUpdate) {
                    super.setConditionalUpdate(conditionalUpdate);
                    return this;
                }

                @Override
                public Resource setConditionalDelete(String conditionalDelete) {
                    super.setConditionalDelete(conditionalDelete);
                    return this;
                }

                @Override
                public Resource setReferencePolicy(List<String> referencePolicy) {
                    super.setReferencePolicy(referencePolicy);
                    return this;
                }

                @Override
                public Resource setSearchInclude(List<String> searchInclude) {
                    super.setSearchInclude(searchInclude);
                    return this;
                }

                @Override
                public Resource setSearchRevInclude(List<String> searchRevInclude) {
                    super.setSearchRevInclude(searchRevInclude);
                    return this;
                }

                @Override
                public Resource setSearchParam(List<CapabilityStatement.Rest.Resource.SearchParam> searchParam) {
                    super.setSearchParam(searchParam);
                    return this;
                }

                @Override
                public Resource setOperation(List<CapabilityStatement.Rest.Resource.Operation> operation) {
                    super.setOperation(operation);
                    return this;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CapabilityStatement", fhirVersion = "5.0.0")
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
        "kind",
        "instantiates",
        "imports",
        "software",
        "implementation",
        "fhirVersion",
        "format",
        "patchFormat",
        "acceptLanguage",
        "implementationGuide",
        "rest",
        "messaging",
        "document"
    })
    public static class R5 extends CapabilityStatement {
        private List<Identifier> identifier;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String copyrightLabel;

        private List<String> acceptLanguage;

        private List<Rest> rest;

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

        @Override
        public R5 setKind(String kind) {
            super.setKind(kind);
            return this;
        }

        @Override
        public R5 setInstantiates(List<String> instantiates) {
            super.setInstantiates(instantiates);
            return this;
        }

        @Override
        public R5 setImports(List<String> imports) {
            super.setImports(imports);
            return this;
        }

        @Override
        public R5 setSoftware(Software software) {
            super.setSoftware(software);
            return this;
        }

        @Override
        public R5 setImplementation(Implementation implementation) {
            super.setImplementation(implementation);
            return this;
        }

        @Override
        public R5 setFhirVersion(String fhirVersion) {
            super.setFhirVersion(fhirVersion);
            return this;
        }

        @Override
        public R5 setFormat(List<String> format) {
            super.setFormat(format);
            return this;
        }

        @Override
        public R5 setPatchFormat(List<String> patchFormat) {
            super.setPatchFormat(patchFormat);
            return this;
        }

        @Override
        public R5 setImplementationGuide(List<String> implementationGuide) {
            super.setImplementationGuide(implementationGuide);
            return this;
        }

        @Override
        public R5 setMessaging(List<Messaging> messaging) {
            super.setMessaging(messaging);
            return this;
        }

        @Override
        public R5 setDocument(List<Document> document) {
            super.setDocument(document);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "mode",
            "documentation",
            "security",
            "resource",
            "interaction",
            "searchParam",
            "operation",
            "compartment"
        })
        public static class Rest extends CapabilityStatement.Rest {
            private List<Resource> resource;

            @Override
            public Rest setMode(String mode) {
                super.setMode(mode);
                return this;
            }

            @Override
            public Rest setDocumentation(String documentation) {
                super.setDocumentation(documentation);
                return this;
            }

            @Override
            public Rest setSecurity(CapabilityStatement.Rest.Security security) {
                super.setSecurity(security);
                return this;
            }

            @Override
            public Rest setInteraction(List<CapabilityStatement.Rest.Interaction> interaction) {
                super.setInteraction(interaction);
                return this;
            }

            @Override
            public Rest setSearchParam(List<CapabilityStatement.Rest.Resource.SearchParam> searchParam) {
                super.setSearchParam(searchParam);
                return this;
            }

            @Override
            public Rest setOperation(List<CapabilityStatement.Rest.Resource.Operation> operation) {
                super.setOperation(operation);
                return this;
            }

            @Override
            public Rest setCompartment(List<String> compartment) {
                super.setCompartment(compartment);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "type",
                "profile",
                "supportedProfile",
                "documentation",
                "interaction",
                "versioning",
                "readHistory",
                "updateCreate",
                "conditionalCreate",
                "conditionalRead",
                "conditionalUpdate",
                "conditionalPatch",
                "conditionalDelete",
                "referencePolicy",
                "searchInclude",
                "searchRevInclude",
                "searchParam",
                "operation"
            })
            public static class Resource extends CapabilityStatement.Rest.Resource {
                private Boolean conditionalPatch;

                @Override
                public Resource setType(String type) {
                    super.setType(type);
                    return this;
                }

                @Override
                public Resource setProfile(String profile) {
                    super.setProfile(profile);
                    return this;
                }

                @Override
                public Resource setSupportedProfile(List<String> supportedProfile) {
                    super.setSupportedProfile(supportedProfile);
                    return this;
                }

                @Override
                public Resource setDocumentation(String documentation) {
                    super.setDocumentation(documentation);
                    return this;
                }

                @Override
                public Resource setInteraction(List<CapabilityStatement.Rest.Resource.Interaction> interaction) {
                    super.setInteraction(interaction);
                    return this;
                }

                @Override
                public Resource setVersioning(String versioning) {
                    super.setVersioning(versioning);
                    return this;
                }

                @Override
                public Resource setReadHistory(Boolean readHistory) {
                    super.setReadHistory(readHistory);
                    return this;
                }

                @Override
                public Resource setUpdateCreate(Boolean updateCreate) {
                    super.setUpdateCreate(updateCreate);
                    return this;
                }

                @Override
                public Resource setConditionalCreate(Boolean conditionalCreate) {
                    super.setConditionalCreate(conditionalCreate);
                    return this;
                }

                @Override
                public Resource setConditionalRead(String conditionalRead) {
                    super.setConditionalRead(conditionalRead);
                    return this;
                }

                @Override
                public Resource setConditionalUpdate(Boolean conditionalUpdate) {
                    super.setConditionalUpdate(conditionalUpdate);
                    return this;
                }

                @Override
                public Resource setConditionalDelete(String conditionalDelete) {
                    super.setConditionalDelete(conditionalDelete);
                    return this;
                }

                @Override
                public Resource setReferencePolicy(List<String> referencePolicy) {
                    super.setReferencePolicy(referencePolicy);
                    return this;
                }

                @Override
                public Resource setSearchInclude(List<String> searchInclude) {
                    super.setSearchInclude(searchInclude);
                    return this;
                }

                @Override
                public Resource setSearchRevInclude(List<String> searchRevInclude) {
                    super.setSearchRevInclude(searchRevInclude);
                    return this;
                }

                @Override
                public Resource setSearchParam(List<CapabilityStatement.Rest.Resource.SearchParam> searchParam) {
                    super.setSearchParam(searchParam);
                    return this;
                }

                @Override
                public Resource setOperation(List<CapabilityStatement.Rest.Resource.Operation> operation) {
                    super.setOperation(operation);
                    return this;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CapabilityStatement", fhirVersion = "6.0.0-snapshot1")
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
        "actorDefinition",
        "jurisdiction",
        "purpose",
        "copyright",
        "copyrightLabel",
        "kind",
        "instantiates",
        "imports",
        "software",
        "implementation",
        "fhirVersion",
        "format",
        "patchFormat",
        "acceptLanguage",
        "implementationGuide",
        "rest",
        "messaging",
        "document"
    })
    public static class R6 extends CapabilityStatement {
        private List<Identifier> identifier;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private List<String> actorDefinition;

        private String copyrightLabel;

        private List<String> acceptLanguage;

        private List<Rest> rest;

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

        @Override
        public R6 setKind(String kind) {
            super.setKind(kind);
            return this;
        }

        @Override
        public R6 setInstantiates(List<String> instantiates) {
            super.setInstantiates(instantiates);
            return this;
        }

        @Override
        public R6 setImports(List<String> imports) {
            super.setImports(imports);
            return this;
        }

        @Override
        public R6 setSoftware(Software software) {
            super.setSoftware(software);
            return this;
        }

        @Override
        public R6 setImplementation(Implementation implementation) {
            super.setImplementation(implementation);
            return this;
        }

        @Override
        public R6 setFhirVersion(String fhirVersion) {
            super.setFhirVersion(fhirVersion);
            return this;
        }

        @Override
        public R6 setFormat(List<String> format) {
            super.setFormat(format);
            return this;
        }

        @Override
        public R6 setPatchFormat(List<String> patchFormat) {
            super.setPatchFormat(patchFormat);
            return this;
        }

        @Override
        public R6 setImplementationGuide(List<String> implementationGuide) {
            super.setImplementationGuide(implementationGuide);
            return this;
        }

        @Override
        public R6 setMessaging(List<Messaging> messaging) {
            super.setMessaging(messaging);
            return this;
        }

        @Override
        public R6 setDocument(List<Document> document) {
            super.setDocument(document);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "mode",
            "documentation",
            "security",
            "resource",
            "interaction",
            "searchParam",
            "operation",
            "compartment"
        })
        public static class Rest extends CapabilityStatement.Rest {
            private List<Resource> resource;

            @Override
            public Rest setMode(String mode) {
                super.setMode(mode);
                return this;
            }

            @Override
            public Rest setDocumentation(String documentation) {
                super.setDocumentation(documentation);
                return this;
            }

            @Override
            public Rest setSecurity(CapabilityStatement.Rest.Security security) {
                super.setSecurity(security);
                return this;
            }

            @Override
            public Rest setInteraction(List<CapabilityStatement.Rest.Interaction> interaction) {
                super.setInteraction(interaction);
                return this;
            }

            @Override
            public Rest setSearchParam(List<CapabilityStatement.Rest.Resource.SearchParam> searchParam) {
                super.setSearchParam(searchParam);
                return this;
            }

            @Override
            public Rest setOperation(List<CapabilityStatement.Rest.Resource.Operation> operation) {
                super.setOperation(operation);
                return this;
            }

            @Override
            public Rest setCompartment(List<String> compartment) {
                super.setCompartment(compartment);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "type",
                "definition",
                "profile",
                "supportedProfile",
                "documentation",
                "interaction",
                "versioning",
                "readHistory",
                "updateCreate",
                "conditionalCreate",
                "conditionalRead",
                "conditionalUpdate",
                "conditionalPatch",
                "conditionalDelete",
                "referencePolicy",
                "searchInclude",
                "searchRevInclude",
                "searchParam",
                "operation"
            })
            public static class Resource extends CapabilityStatement.Rest.Resource {
                private String definition;

                private Boolean conditionalPatch;

                @Override
                public Resource setType(String type) {
                    super.setType(type);
                    return this;
                }

                @Override
                public Resource setProfile(String profile) {
                    super.setProfile(profile);
                    return this;
                }

                @Override
                public Resource setSupportedProfile(List<String> supportedProfile) {
                    super.setSupportedProfile(supportedProfile);
                    return this;
                }

                @Override
                public Resource setDocumentation(String documentation) {
                    super.setDocumentation(documentation);
                    return this;
                }

                @Override
                public Resource setInteraction(List<CapabilityStatement.Rest.Resource.Interaction> interaction) {
                    super.setInteraction(interaction);
                    return this;
                }

                @Override
                public Resource setVersioning(String versioning) {
                    super.setVersioning(versioning);
                    return this;
                }

                @Override
                public Resource setReadHistory(Boolean readHistory) {
                    super.setReadHistory(readHistory);
                    return this;
                }

                @Override
                public Resource setUpdateCreate(Boolean updateCreate) {
                    super.setUpdateCreate(updateCreate);
                    return this;
                }

                @Override
                public Resource setConditionalCreate(Boolean conditionalCreate) {
                    super.setConditionalCreate(conditionalCreate);
                    return this;
                }

                @Override
                public Resource setConditionalRead(String conditionalRead) {
                    super.setConditionalRead(conditionalRead);
                    return this;
                }

                @Override
                public Resource setConditionalUpdate(Boolean conditionalUpdate) {
                    super.setConditionalUpdate(conditionalUpdate);
                    return this;
                }

                @Override
                public Resource setConditionalDelete(String conditionalDelete) {
                    super.setConditionalDelete(conditionalDelete);
                    return this;
                }

                @Override
                public Resource setReferencePolicy(List<String> referencePolicy) {
                    super.setReferencePolicy(referencePolicy);
                    return this;
                }

                @Override
                public Resource setSearchInclude(List<String> searchInclude) {
                    super.setSearchInclude(searchInclude);
                    return this;
                }

                @Override
                public Resource setSearchRevInclude(List<String> searchRevInclude) {
                    super.setSearchRevInclude(searchRevInclude);
                    return this;
                }

                @Override
                public Resource setSearchParam(List<CapabilityStatement.Rest.Resource.SearchParam> searchParam) {
                    super.setSearchParam(searchParam);
                    return this;
                }

                @Override
                public Resource setOperation(List<CapabilityStatement.Rest.Resource.Operation> operation) {
                    super.setOperation(operation);
                    return this;
                }
            }
        }
    }
}
