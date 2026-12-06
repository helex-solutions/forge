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
 * FHIR OperationDefinition — defines an extended operation that can be invoked on a FHIR
 * server (e.g. {@code $validate-code}, {@code $expand}, {@code $translate}).
 *
 * <p>See https://hl7.org/fhir/operationdefinition.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/OperationDefinition")
public abstract class OperationDefinition extends DomainResource {

    private String url;
    private String version;
    private String name;
    private String title;
    private String status;
    private String kind; // operation | query
    private Boolean experimental;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private OffsetDateTime date;

    private String publisher;
    private List<ContactDetail> contact;
    private String description;
    private List<UsageContext> useContext;
    private List<CodeableConcept> jurisdiction;
    private String purpose;

    private Boolean affectsState;
    private String code;
    private String comment;
    private String base;
    private List<String> resource;
    private Boolean system;
    private Boolean type;
    private Boolean instance;
    private String inputProfile;
    private String outputProfile;
    private List<Overload> overload;

    public abstract List<? extends Parameter> getParameter();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Overload extends BackboneElement {
        private List<String> parameterName;
        private String comment;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Parameter extends BackboneElement {
        private String name;
        private String use;
        private Integer min;
        private String max;
        private String documentation;
        private String type;
        private List<String> targetProfile;
        private String searchType;
        private ParameterBinding binding;
        private List<ParameterReferencedFrom> referencedFrom;

        public abstract List<? extends Parameter> getPart();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Binding extends BackboneElement {
            private String strength;

            private String valueSet;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ReferencedFrom extends BackboneElement {
            private String source;

            private String sourceId;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ParameterBinding extends BackboneElement {
        private String strength;
        private String valueSet;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class ParameterReferencedFrom extends BackboneElement {
        private String source;
        private String sourceId;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/OperationDefinition", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "version",
        "name",
        "title",
        "status",
        "kind",
        "experimental",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "affectsState",
        "code",
        "comment",
        "base",
        "resource",
        "system",
        "type",
        "instance",
        "inputProfile",
        "outputProfile",
        "parameter",
        "overload"
    })
    public static class R4 extends OperationDefinition {
        private List<Parameter> parameter;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "name",
            "use",
            "min",
            "max",
            "documentation",
            "type",
            "targetProfile",
            "searchType",
            "binding",
            "referencedFrom",
            "part"
        })
        public static class Parameter extends OperationDefinition.Parameter {
            private List<Parameter> part;

            @Override
            public Parameter setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Parameter setUse(String use) {
                super.setUse(use);
                return this;
            }

            @Override
            public Parameter setMin(Integer min) {
                super.setMin(min);
                return this;
            }

            @Override
            public Parameter setMax(String max) {
                super.setMax(max);
                return this;
            }

            @Override
            public Parameter setDocumentation(String documentation) {
                super.setDocumentation(documentation);
                return this;
            }

            @Override
            public Parameter setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public Parameter setTargetProfile(List<String> targetProfile) {
                super.setTargetProfile(targetProfile);
                return this;
            }

            @Override
            public Parameter setSearchType(String searchType) {
                super.setSearchType(searchType);
                return this;
            }

            @Override
            public Parameter setBinding(ParameterBinding binding) {
                super.setBinding(binding);
                return this;
            }

            @Override
            public Parameter setReferencedFrom(List<ParameterReferencedFrom> referencedFrom) {
                super.setReferencedFrom(referencedFrom);
                return this;
            }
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
        public R4 setKind(String kind) {
            super.setKind(kind);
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
        public R4 setAffectsState(Boolean affectsState) {
            super.setAffectsState(affectsState);
            return this;
        }

        @Override
        public R4 setCode(String code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setComment(String comment) {
            super.setComment(comment);
            return this;
        }

        @Override
        public R4 setBase(String base) {
            super.setBase(base);
            return this;
        }

        @Override
        public R4 setResource(List<String> resource) {
            super.setResource(resource);
            return this;
        }

        @Override
        public R4 setSystem(Boolean system) {
            super.setSystem(system);
            return this;
        }

        @Override
        public R4 setType(Boolean type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setInstance(Boolean instance) {
            super.setInstance(instance);
            return this;
        }

        @Override
        public R4 setInputProfile(String inputProfile) {
            super.setInputProfile(inputProfile);
            return this;
        }

        @Override
        public R4 setOutputProfile(String outputProfile) {
            super.setOutputProfile(outputProfile);
            return this;
        }

        @Override
        public R4 setOverload(List<Overload> overload) {
            super.setOverload(overload);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/OperationDefinition", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "status",
        "kind",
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
        "affectsState",
        "code",
        "comment",
        "base",
        "resource",
        "system",
        "type",
        "instance",
        "inputProfile",
        "outputProfile",
        "parameter",
        "overload"
    })
    public static class R5 extends OperationDefinition {
        private List<Identifier> identifier;
        private String versionAlgorithmString;
        private Coding versionAlgorithmCoding;
        private String copyright;
        private String copyrightLabel;
        private List<Parameter> parameter;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "name",
            "use",
            "scope",
            "min",
            "max",
            "documentation",
            "type",
            "allowedType",
            "targetProfile",
            "searchType",
            "binding",
            "referencedFrom",
            "part"
        })
        public static class Parameter extends OperationDefinition.Parameter { // in | out
            private List<String> scope;
            private List<String> allowedType;
            private List<Parameter> part;

            @Override
            public Parameter setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Parameter setUse(String use) {
                super.setUse(use);
                return this;
            }

            @Override
            public Parameter setMin(Integer min) {
                super.setMin(min);
                return this;
            }

            @Override
            public Parameter setMax(String max) {
                super.setMax(max);
                return this;
            }

            @Override
            public Parameter setDocumentation(String documentation) {
                super.setDocumentation(documentation);
                return this;
            }

            @Override
            public Parameter setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public Parameter setTargetProfile(List<String> targetProfile) {
                super.setTargetProfile(targetProfile);
                return this;
            }

            @Override
            public Parameter setSearchType(String searchType) {
                super.setSearchType(searchType);
                return this;
            }

            @Override
            public Parameter setBinding(ParameterBinding binding) {
                super.setBinding(binding);
                return this;
            }

            @Override
            public Parameter setReferencedFrom(List<ParameterReferencedFrom> referencedFrom) {
                super.setReferencedFrom(referencedFrom);
                return this;
            }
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
        public R5 setKind(String kind) {
            super.setKind(kind);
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
        public R5 setAffectsState(Boolean affectsState) {
            super.setAffectsState(affectsState);
            return this;
        }

        @Override
        public R5 setCode(String code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setComment(String comment) {
            super.setComment(comment);
            return this;
        }

        @Override
        public R5 setBase(String base) {
            super.setBase(base);
            return this;
        }

        @Override
        public R5 setResource(List<String> resource) {
            super.setResource(resource);
            return this;
        }

        @Override
        public R5 setSystem(Boolean system) {
            super.setSystem(system);
            return this;
        }

        @Override
        public R5 setType(Boolean type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setInstance(Boolean instance) {
            super.setInstance(instance);
            return this;
        }

        @Override
        public R5 setInputProfile(String inputProfile) {
            super.setInputProfile(inputProfile);
            return this;
        }

        @Override
        public R5 setOutputProfile(String outputProfile) {
            super.setOutputProfile(outputProfile);
            return this;
        }

        @Override
        public R5 setOverload(List<Overload> overload) {
            super.setOverload(overload);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/OperationDefinition", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "status",
        "kind",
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
        "affectsState",
        "synchronicity",
        "code",
        "comment",
        "base",
        "resource",
        "system",
        "type",
        "instance",
        "inputProfile",
        "outputProfile",
        "parameter",
        "overload"
    })
    public static class R6 extends OperationDefinition {
        private List<Identifier> identifier;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String copyright;

        private String copyrightLabel;

        private String synchronicity;

        private List<Parameter> parameter;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "name",
            "use",
            "scope",
            "min",
            "max",
            "documentation",
            "type",
            "allowedType",
            "targetProfile",
            "searchType",
            "binding",
            "referencedFrom",
            "part"
        })
        public static class Parameter extends OperationDefinition.Parameter {
            private List<String> scope;

            private List<String> allowedType;

            private List<Parameter> part;

            @Override
            public Parameter setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Parameter setUse(String use) {
                super.setUse(use);
                return this;
            }

            @Override
            public Parameter setMin(Integer min) {
                super.setMin(min);
                return this;
            }

            @Override
            public Parameter setMax(String max) {
                super.setMax(max);
                return this;
            }

            @Override
            public Parameter setDocumentation(String documentation) {
                super.setDocumentation(documentation);
                return this;
            }

            @Override
            public Parameter setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public Parameter setTargetProfile(List<String> targetProfile) {
                super.setTargetProfile(targetProfile);
                return this;
            }

            @Override
            public Parameter setSearchType(String searchType) {
                super.setSearchType(searchType);
                return this;
            }

            @Override
            public Parameter setBinding(ParameterBinding binding) {
                super.setBinding(binding);
                return this;
            }

            @Override
            public Parameter setReferencedFrom(List<ParameterReferencedFrom> referencedFrom) {
                super.setReferencedFrom(referencedFrom);
                return this;
            }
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
        public R6 setKind(String kind) {
            super.setKind(kind);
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
        public R6 setAffectsState(Boolean affectsState) {
            super.setAffectsState(affectsState);
            return this;
        }

        @Override
        public R6 setCode(String code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setComment(String comment) {
            super.setComment(comment);
            return this;
        }

        @Override
        public R6 setBase(String base) {
            super.setBase(base);
            return this;
        }

        @Override
        public R6 setResource(List<String> resource) {
            super.setResource(resource);
            return this;
        }

        @Override
        public R6 setSystem(Boolean system) {
            super.setSystem(system);
            return this;
        }

        @Override
        public R6 setType(Boolean type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setInstance(Boolean instance) {
            super.setInstance(instance);
            return this;
        }

        @Override
        public R6 setInputProfile(String inputProfile) {
            super.setInputProfile(inputProfile);
            return this;
        }

        @Override
        public R6 setOutputProfile(String outputProfile) {
            super.setOutputProfile(outputProfile);
            return this;
        }

        @Override
        public R6 setOverload(List<Overload> overload) {
            super.setOverload(overload);
            return this;
        }
    }
}
