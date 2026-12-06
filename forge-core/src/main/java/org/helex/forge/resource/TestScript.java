package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/TestScript")
public abstract class TestScript extends DomainResource {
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

    private Metadata metadata;

    private List<Fixture> fixture;

    private List<Variable> variable;

    private Teardown teardown;

    public abstract List<? extends Origin> getOrigin();

    public abstract List<? extends Destination> getDestination();

    public abstract Setup getSetup();

    public abstract List<? extends Test> getTest();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Metadata extends BackboneElement {
        private List<Link> link;

        private List<Capability> capability;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Link extends BackboneElement {
            private String url;

            private String description;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Capability extends BackboneElement {
            private Boolean required;

            private Boolean validated;

            private String description;

            private List<Integer> origin;

            private Integer destination;

            private List<String> link;

            private String capabilities;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Fixture extends BackboneElement {
        private Boolean autocreate;

        private Boolean autodelete;

        private Reference resource;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Variable extends BackboneElement {
        private String name;

        private String defaultValue;

        private String description;

        private String expression;

        private String headerField;

        private String hint;

        private String path;

        private String sourceId;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Teardown extends BackboneElement {
        private List<Action> action;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Action extends BackboneElement {
            private Setup.Action.Operation operation;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Origin extends BackboneElement {
        private Integer index;

        private Coding profile;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Destination extends BackboneElement {
        private Integer index;

        private Coding profile;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Setup extends BackboneElement {
        public abstract List<? extends Action> getAction();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Action extends BackboneElement {
            private Operation operation;

            public abstract Assert getAssert_();

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Operation extends BackboneElement {
                private Coding type;

                private String resource;

                private String label;

                private String description;

                private String accept;

                private String contentType;

                private Integer destination;

                private Boolean encodeRequestUrl;

                private String method;

                private Integer origin;

                private String params;

                private List<RequestHeader> requestHeader;

                private String requestId;

                private String responseId;

                private String sourceId;

                private String targetId;

                private String url;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class RequestHeader extends BackboneElement {
                    private String field;

                    private String value;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class Assert extends BackboneElement {
                private String label;

                private String description;

                private String direction;

                private String compareToSourceId;

                private String compareToSourceExpression;

                private String compareToSourcePath;

                private String contentType;

                private String expression;

                private String headerField;

                private String minimumId;

                private Boolean navigationLinks;

                private String operator;

                private String path;

                private String requestMethod;

                private String requestURL;

                private String resource;

                private String response;

                private String responseCode;

                private String sourceId;

                private String validateProfileId;

                private String value;

                private Boolean warningOnly;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Test extends BackboneElement {
        private String name;

        private String description;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/TestScript", fhirVersion = "4.0.1")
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
        "origin",
        "destination",
        "metadata",
        "fixture",
        "profile",
        "variable",
        "setup",
        "test",
        "teardown"
    })
    public static class R4 extends TestScript {
        private Identifier identifier;

        private List<Origin> origin;

        private List<Destination> destination;

        private List<Reference> profile;

        private Setup setup;

        private List<Test> test;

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
        public R4 setMetadata(Metadata metadata) {
            super.setMetadata(metadata);
            return this;
        }

        @Override
        public R4 setFixture(List<Fixture> fixture) {
            super.setFixture(fixture);
            return this;
        }

        @Override
        public R4 setVariable(List<Variable> variable) {
            super.setVariable(variable);
            return this;
        }

        @Override
        public R4 setTeardown(Teardown teardown) {
            super.setTeardown(teardown);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"index", "profile"})
        public static class Origin extends TestScript.Origin {
            @Override
            public Origin setIndex(Integer index) {
                super.setIndex(index);
                return this;
            }

            @Override
            public Origin setProfile(Coding profile) {
                super.setProfile(profile);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"index", "profile"})
        public static class Destination extends TestScript.Destination {
            @Override
            public Destination setIndex(Integer index) {
                super.setIndex(index);
                return this;
            }

            @Override
            public Destination setProfile(Coding profile) {
                super.setProfile(profile);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"action"})
        public static class Setup extends TestScript.Setup {
            private List<Action> action;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"operation", "assert"})
            public static class Action extends TestScript.Setup.Action {
                @JsonProperty("assert")
                private Assert assert_;

                @Override
                public Action setOperation(TestScript.Setup.Action.Operation operation) {
                    super.setOperation(operation);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "label",
                    "description",
                    "direction",
                    "compareToSourceId",
                    "compareToSourceExpression",
                    "compareToSourcePath",
                    "contentType",
                    "expression",
                    "headerField",
                    "minimumId",
                    "navigationLinks",
                    "operator",
                    "path",
                    "requestMethod",
                    "requestURL",
                    "resource",
                    "response",
                    "responseCode",
                    "sourceId",
                    "validateProfileId",
                    "value",
                    "warningOnly"
                })
                public static class Assert extends TestScript.Setup.Action.Assert {
                    @Override
                    public Assert setLabel(String label) {
                        super.setLabel(label);
                        return this;
                    }

                    @Override
                    public Assert setDescription(String description) {
                        super.setDescription(description);
                        return this;
                    }

                    @Override
                    public Assert setDirection(String direction) {
                        super.setDirection(direction);
                        return this;
                    }

                    @Override
                    public Assert setCompareToSourceId(String compareToSourceId) {
                        super.setCompareToSourceId(compareToSourceId);
                        return this;
                    }

                    @Override
                    public Assert setCompareToSourceExpression(String compareToSourceExpression) {
                        super.setCompareToSourceExpression(compareToSourceExpression);
                        return this;
                    }

                    @Override
                    public Assert setCompareToSourcePath(String compareToSourcePath) {
                        super.setCompareToSourcePath(compareToSourcePath);
                        return this;
                    }

                    @Override
                    public Assert setContentType(String contentType) {
                        super.setContentType(contentType);
                        return this;
                    }

                    @Override
                    public Assert setExpression(String expression) {
                        super.setExpression(expression);
                        return this;
                    }

                    @Override
                    public Assert setHeaderField(String headerField) {
                        super.setHeaderField(headerField);
                        return this;
                    }

                    @Override
                    public Assert setMinimumId(String minimumId) {
                        super.setMinimumId(minimumId);
                        return this;
                    }

                    @Override
                    public Assert setNavigationLinks(Boolean navigationLinks) {
                        super.setNavigationLinks(navigationLinks);
                        return this;
                    }

                    @Override
                    public Assert setOperator(String operator) {
                        super.setOperator(operator);
                        return this;
                    }

                    @Override
                    public Assert setPath(String path) {
                        super.setPath(path);
                        return this;
                    }

                    @Override
                    public Assert setRequestMethod(String requestMethod) {
                        super.setRequestMethod(requestMethod);
                        return this;
                    }

                    @Override
                    public Assert setRequestURL(String requestURL) {
                        super.setRequestURL(requestURL);
                        return this;
                    }

                    @Override
                    public Assert setResource(String resource) {
                        super.setResource(resource);
                        return this;
                    }

                    @Override
                    public Assert setResponse(String response) {
                        super.setResponse(response);
                        return this;
                    }

                    @Override
                    public Assert setResponseCode(String responseCode) {
                        super.setResponseCode(responseCode);
                        return this;
                    }

                    @Override
                    public Assert setSourceId(String sourceId) {
                        super.setSourceId(sourceId);
                        return this;
                    }

                    @Override
                    public Assert setValidateProfileId(String validateProfileId) {
                        super.setValidateProfileId(validateProfileId);
                        return this;
                    }

                    @Override
                    public Assert setValue(String value) {
                        super.setValue(value);
                        return this;
                    }

                    @Override
                    public Assert setWarningOnly(Boolean warningOnly) {
                        super.setWarningOnly(warningOnly);
                        return this;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "description", "action"})
        public static class Test extends TestScript.Test {
            private List<Action> action;

            @Override
            public Test setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Test setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Action extends BackboneElement {
                private Setup.Action.Operation operation;

                @JsonProperty("assert")
                private Setup.Action.Assert assert_;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/TestScript", fhirVersion = "5.0.0")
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
        "origin",
        "destination",
        "metadata",
        "scope",
        "fixture",
        "profile",
        "variable",
        "setup",
        "test",
        "teardown"
    })
    public static class R5 extends TestScript {
        private List<Identifier> identifier;

        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String copyrightLabel;

        private List<Origin> origin;

        private List<Destination> destination;

        private List<Scope> scope;

        private List<String> profile;

        private Setup setup;

        private List<Test> test;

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
        public R5 setMetadata(Metadata metadata) {
            super.setMetadata(metadata);
            return this;
        }

        @Override
        public R5 setFixture(List<Fixture> fixture) {
            super.setFixture(fixture);
            return this;
        }

        @Override
        public R5 setVariable(List<Variable> variable) {
            super.setVariable(variable);
            return this;
        }

        @Override
        public R5 setTeardown(Teardown teardown) {
            super.setTeardown(teardown);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"index", "profile", "url"})
        public static class Origin extends TestScript.Origin {
            private String url;

            @Override
            public Origin setIndex(Integer index) {
                super.setIndex(index);
                return this;
            }

            @Override
            public Origin setProfile(Coding profile) {
                super.setProfile(profile);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"index", "profile", "url"})
        public static class Destination extends TestScript.Destination {
            private String url;

            @Override
            public Destination setIndex(Integer index) {
                super.setIndex(index);
                return this;
            }

            @Override
            public Destination setProfile(Coding profile) {
                super.setProfile(profile);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Scope extends BackboneElement {
            private String artifact;

            private CodeableConcept conformance;

            private CodeableConcept phase;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"action"})
        public static class Setup extends TestScript.Setup {
            private List<Action> action;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"operation", "assert"})
            public static class Action extends TestScript.Setup.Action {
                @JsonProperty("assert")
                private Assert assert_;

                @Override
                public Action setOperation(TestScript.Setup.Action.Operation operation) {
                    super.setOperation(operation);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "label",
                    "description",
                    "direction",
                    "compareToSourceId",
                    "compareToSourceExpression",
                    "compareToSourcePath",
                    "contentType",
                    "defaultManualCompletion",
                    "expression",
                    "headerField",
                    "minimumId",
                    "navigationLinks",
                    "operator",
                    "path",
                    "requestMethod",
                    "requestURL",
                    "resource",
                    "response",
                    "responseCode",
                    "sourceId",
                    "stopTestOnFail",
                    "validateProfileId",
                    "value",
                    "warningOnly",
                    "requirement"
                })
                public static class Assert extends TestScript.Setup.Action.Assert {
                    private String defaultManualCompletion;

                    private Boolean stopTestOnFail;

                    private List<Requirement> requirement;

                    @Override
                    public Assert setLabel(String label) {
                        super.setLabel(label);
                        return this;
                    }

                    @Override
                    public Assert setDescription(String description) {
                        super.setDescription(description);
                        return this;
                    }

                    @Override
                    public Assert setDirection(String direction) {
                        super.setDirection(direction);
                        return this;
                    }

                    @Override
                    public Assert setCompareToSourceId(String compareToSourceId) {
                        super.setCompareToSourceId(compareToSourceId);
                        return this;
                    }

                    @Override
                    public Assert setCompareToSourceExpression(String compareToSourceExpression) {
                        super.setCompareToSourceExpression(compareToSourceExpression);
                        return this;
                    }

                    @Override
                    public Assert setCompareToSourcePath(String compareToSourcePath) {
                        super.setCompareToSourcePath(compareToSourcePath);
                        return this;
                    }

                    @Override
                    public Assert setContentType(String contentType) {
                        super.setContentType(contentType);
                        return this;
                    }

                    @Override
                    public Assert setExpression(String expression) {
                        super.setExpression(expression);
                        return this;
                    }

                    @Override
                    public Assert setHeaderField(String headerField) {
                        super.setHeaderField(headerField);
                        return this;
                    }

                    @Override
                    public Assert setMinimumId(String minimumId) {
                        super.setMinimumId(minimumId);
                        return this;
                    }

                    @Override
                    public Assert setNavigationLinks(Boolean navigationLinks) {
                        super.setNavigationLinks(navigationLinks);
                        return this;
                    }

                    @Override
                    public Assert setOperator(String operator) {
                        super.setOperator(operator);
                        return this;
                    }

                    @Override
                    public Assert setPath(String path) {
                        super.setPath(path);
                        return this;
                    }

                    @Override
                    public Assert setRequestMethod(String requestMethod) {
                        super.setRequestMethod(requestMethod);
                        return this;
                    }

                    @Override
                    public Assert setRequestURL(String requestURL) {
                        super.setRequestURL(requestURL);
                        return this;
                    }

                    @Override
                    public Assert setResource(String resource) {
                        super.setResource(resource);
                        return this;
                    }

                    @Override
                    public Assert setResponse(String response) {
                        super.setResponse(response);
                        return this;
                    }

                    @Override
                    public Assert setResponseCode(String responseCode) {
                        super.setResponseCode(responseCode);
                        return this;
                    }

                    @Override
                    public Assert setSourceId(String sourceId) {
                        super.setSourceId(sourceId);
                        return this;
                    }

                    @Override
                    public Assert setValidateProfileId(String validateProfileId) {
                        super.setValidateProfileId(validateProfileId);
                        return this;
                    }

                    @Override
                    public Assert setValue(String value) {
                        super.setValue(value);
                        return this;
                    }

                    @Override
                    public Assert setWarningOnly(Boolean warningOnly) {
                        super.setWarningOnly(warningOnly);
                        return this;
                    }

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    public static class Requirement extends BackboneElement {
                        private String linkUri;

                        private String linkCanonical;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "description", "action"})
        public static class Test extends TestScript.Test {
            private List<Action> action;

            @Override
            public Test setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Test setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Action extends BackboneElement {
                private Setup.Action.Operation operation;

                @JsonProperty("assert")
                private Setup.Action.Assert assert_;
            }
        }
    }
}
