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
 * FHIR TerminologyCapabilities — statement of what a terminology server does and which code
 * systems / value sets it can serve.
 *
 * <p>The {@code software}, {@code implementation}, {@code codeSystem}, {@code expansion},
 * {@code validateCode}, {@code translation} and {@code closure} backbones are typed inner classes.
 *
 * <p>See https://hl7.org/fhir/terminologycapabilities.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/TerminologyCapabilities")
public abstract class TerminologyCapabilities extends DomainResource {

    private String url;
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
    private String kind; // instance | capability | requirements
    private Software software;
    private Boolean lockedDate;
    private Expansion expansion;
    private String codeSearch; // in-compose | in-expansion | in-compose-or-expansion
    private ValidateCode validateCode;
    private Translation translation;

    public abstract Implementation getImplementation();

    public abstract List<? extends CodeSystem> getCodeSystem();

    /** {@code TerminologyCapabilities.software} — the software the statement covers. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Software extends BackboneElement {
        private String name;
        private String version;
    }

    /** {@code TerminologyCapabilities.expansion} — what the server supports in {@code $expand}. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Expansion extends BackboneElement {
        private Boolean hierarchical;
        private Boolean paging;
        private Boolean incomplete;
        private List<Parameter> parameter;
        private String textFilter;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Parameter extends BackboneElement {
            private String name;
            private String documentation;
        }
    }

    /** {@code TerminologyCapabilities.validateCode} — what the server supports in {@code $validate-code}. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ValidateCode extends BackboneElement {
        private Boolean translations;
    }

    /** {@code TerminologyCapabilities.translation} — what the server supports in {@code $translate}. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Translation extends BackboneElement {
        private Boolean needsMap;
    }

    /** {@code TerminologyCapabilities.implementation} — the particular installation described. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Implementation extends BackboneElement {
        private String description;
        private String url;
    }

    /** {@code TerminologyCapabilities.codeSystem} — a code system the server supports. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class CodeSystem extends BackboneElement {
        private String uri; // not-present | example | fragment | complete | supplement
        private Boolean subsumption;

        public abstract List<? extends Version> getVersion();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Version extends BackboneElement {
            private Boolean isDefault;
            private Boolean compositional;
            private List<String> language;
            private List<Filter> filter;
            private List<String> property;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Filter extends BackboneElement {
                private String code;
                private List<String> op;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/TerminologyCapabilities", fhirVersion = "4.0.1")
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
        "software",
        "implementation",
        "lockedDate",
        "codeSystem",
        "expansion",
        "codeSearch",
        "validateCode",
        "translation",
        "closure"
    })
    public static class R4 extends TerminologyCapabilities {
        private Implementation implementation;

        private List<CodeSystem> codeSystem;

        private Closure closure;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"description", "url"})
        public static class Implementation extends TerminologyCapabilities.Implementation {

            @Override
            public Implementation setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Implementation setUrl(String url) {
                super.setUrl(url);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"uri", "version", "subsumption"})
        public static class CodeSystem extends TerminologyCapabilities.CodeSystem {
            private List<Version> version;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "isDefault", "compositional", "language", "filter", "property"})
            public static class Version extends TerminologyCapabilities.CodeSystem.Version {
                private String code;

                @Override
                public Version setIsDefault(Boolean isDefault) {
                    super.setIsDefault(isDefault);
                    return this;
                }

                @Override
                public Version setCompositional(Boolean compositional) {
                    super.setCompositional(compositional);
                    return this;
                }

                @Override
                public Version setLanguage(List<String> language) {
                    super.setLanguage(language);
                    return this;
                }

                @Override
                public Version setFilter(List<Filter> filter) {
                    super.setFilter(filter);
                    return this;
                }

                @Override
                public Version setProperty(List<String> property) {
                    super.setProperty(property);
                    return this;
                }
            }

            @Override
            public CodeSystem setUri(String uri) {
                super.setUri(uri);
                return this;
            }

            @Override
            public CodeSystem setSubsumption(Boolean subsumption) {
                super.setSubsumption(subsumption);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Closure extends BackboneElement {
            private Boolean translation;
        }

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
        public R4 setSoftware(Software software) {
            super.setSoftware(software);
            return this;
        }

        @Override
        public R4 setLockedDate(Boolean lockedDate) {
            super.setLockedDate(lockedDate);
            return this;
        }

        @Override
        public R4 setExpansion(Expansion expansion) {
            super.setExpansion(expansion);
            return this;
        }

        @Override
        public R4 setCodeSearch(String codeSearch) {
            super.setCodeSearch(codeSearch);
            return this;
        }

        @Override
        public R4 setValidateCode(ValidateCode validateCode) {
            super.setValidateCode(validateCode);
            return this;
        }

        @Override
        public R4 setTranslation(Translation translation) {
            super.setTranslation(translation);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/TerminologyCapabilities", fhirVersion = "5.0.0")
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
        "software",
        "implementation",
        "lockedDate",
        "codeSystem",
        "expansion",
        "codeSearch",
        "validateCode",
        "translation",
        "closure"
    })
    public static class R5 extends TerminologyCapabilities {
        private List<Identifier> identifier;
        private String versionAlgorithmString;
        private Coding versionAlgorithmCoding;
        private String copyrightLabel;
        private Implementation implementation;
        private List<CodeSystem> codeSystem;
        private Closure closure;

        /** {@code TerminologyCapabilities.implementation} — the particular installation described. */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"description", "url"})
        public static class Implementation extends TerminologyCapabilities.Implementation {

            @Override
            public Implementation setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Implementation setUrl(String url) {
                super.setUrl(url);
                return this;
            }
        }

        /** {@code TerminologyCapabilities.codeSystem} — a code system the server supports. */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"uri", "version", "content", "subsumption"})
        public static class CodeSystem extends TerminologyCapabilities.CodeSystem {
            private List<Version> version;
            private String content;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "isDefault", "compositional", "language", "filter", "property"})
            public static class Version extends TerminologyCapabilities.CodeSystem.Version {
                private String code;

                @Override
                public Version setIsDefault(Boolean isDefault) {
                    super.setIsDefault(isDefault);
                    return this;
                }

                @Override
                public Version setCompositional(Boolean compositional) {
                    super.setCompositional(compositional);
                    return this;
                }

                @Override
                public Version setLanguage(List<String> language) {
                    super.setLanguage(language);
                    return this;
                }

                @Override
                public Version setFilter(List<Filter> filter) {
                    super.setFilter(filter);
                    return this;
                }

                @Override
                public Version setProperty(List<String> property) {
                    super.setProperty(property);
                    return this;
                }
            }

            @Override
            public CodeSystem setUri(String uri) {
                super.setUri(uri);
                return this;
            }

            @Override
            public CodeSystem setSubsumption(Boolean subsumption) {
                super.setSubsumption(subsumption);
                return this;
            }
        }

        /** {@code TerminologyCapabilities.closure} — what the server supports in {@code $closure}. */
        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Closure extends BackboneElement {
            private Boolean translation;
        }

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
        public R5 setSoftware(Software software) {
            super.setSoftware(software);
            return this;
        }

        @Override
        public R5 setLockedDate(Boolean lockedDate) {
            super.setLockedDate(lockedDate);
            return this;
        }

        @Override
        public R5 setExpansion(Expansion expansion) {
            super.setExpansion(expansion);
            return this;
        }

        @Override
        public R5 setCodeSearch(String codeSearch) {
            super.setCodeSearch(codeSearch);
            return this;
        }

        @Override
        public R5 setValidateCode(ValidateCode validateCode) {
            super.setValidateCode(validateCode);
            return this;
        }

        @Override
        public R5 setTranslation(Translation translation) {
            super.setTranslation(translation);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(
            url = "http://hl7.org/fhir/StructureDefinition/TerminologyCapabilities",
            fhirVersion = "6.0.0-snapshot1")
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
        "software",
        "implementation",
        "lockedDate",
        "codeSystem",
        "supplements",
        "expansion",
        "codeSearch",
        "validateCode",
        "translation"
    })
    public static class R6 extends TerminologyCapabilities {
        private List<Identifier> identifier;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String copyrightLabel;

        private Implementation implementation;

        private List<CodeSystem> codeSystem;

        private Supplements supplements;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"description", "url", "fragmentSupport", "supplementSupport"})
        public static class Implementation extends TerminologyCapabilities.Implementation {
            private String fragmentSupport;

            private String supplementSupport;

            @Override
            public Implementation setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Implementation setUrl(String url) {
                super.setUrl(url);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "uri",
            "supplement",
            "versionAlgorithmString",
            "versionAlgorithmCoding",
            "version",
            "content",
            "subsumption"
        })
        public static class CodeSystem extends TerminologyCapabilities.CodeSystem {
            private List<String> supplement;

            private String versionAlgorithmString;

            private Coding versionAlgorithmCoding;

            private List<Version> version;

            private String content;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "value",
                "isDefault",
                "content",
                "supplement",
                "compositional",
                "language",
                "filter",
                "property"
            })
            public static class Version extends TerminologyCapabilities.CodeSystem.Version {
                private String value;

                private String content;

                private List<String> supplement;

                @Override
                public Version setIsDefault(Boolean isDefault) {
                    super.setIsDefault(isDefault);
                    return this;
                }

                @Override
                public Version setCompositional(Boolean compositional) {
                    super.setCompositional(compositional);
                    return this;
                }

                @Override
                public Version setLanguage(List<String> language) {
                    super.setLanguage(language);
                    return this;
                }

                @Override
                public Version setFilter(List<Filter> filter) {
                    super.setFilter(filter);
                    return this;
                }

                @Override
                public Version setProperty(List<String> property) {
                    super.setProperty(property);
                    return this;
                }
            }

            @Override
            public CodeSystem setUri(String uri) {
                super.setUri(uri);
                return this;
            }

            @Override
            public CodeSystem setSubsumption(Boolean subsumption) {
                super.setSubsumption(subsumption);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Supplements extends BackboneElement {
            private String globals;
        }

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
        public R6 setSoftware(Software software) {
            super.setSoftware(software);
            return this;
        }

        @Override
        public R6 setLockedDate(Boolean lockedDate) {
            super.setLockedDate(lockedDate);
            return this;
        }

        @Override
        public R6 setExpansion(Expansion expansion) {
            super.setExpansion(expansion);
            return this;
        }

        @Override
        public R6 setCodeSearch(String codeSearch) {
            super.setCodeSearch(codeSearch);
            return this;
        }

        @Override
        public R6 setValidateCode(ValidateCode validateCode) {
            super.setValidateCode(validateCode);
            return this;
        }

        @Override
        public R6 setTranslation(Translation translation) {
            super.setTranslation(translation);
            return this;
        }
    }
}
