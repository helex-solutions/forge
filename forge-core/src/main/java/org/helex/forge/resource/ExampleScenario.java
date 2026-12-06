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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ExampleScenario")
public abstract class ExampleScenario extends DomainResource {
    private String url;

    private List<Identifier> identifier;

    private String version;

    private String name;

    private String status;

    private Boolean experimental;

    private OffsetDateTime date;

    private String publisher;

    private List<ContactDetail> contact;

    private List<UsageContext> useContext;

    private List<CodeableConcept> jurisdiction;

    private String purpose;

    private String copyright;

    public abstract List<? extends Actor> getActor();

    public abstract List<? extends Instance> getInstance();

    public abstract List<? extends Process> getProcess();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Actor extends BackboneElement {
        private String type;

        private String description;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Instance extends BackboneElement {
        private String description;

        public abstract List<? extends Version> getVersion();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Version extends BackboneElement {
            private String description;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Process extends BackboneElement {
        private String title;

        private String description;

        private String preConditions;

        private String postConditions;

        public abstract List<? extends Step> getStep();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Step extends BackboneElement {
            private Boolean pause;

            public abstract Operation getOperation();

            public abstract List<? extends Alternative> getAlternative();

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class Operation extends BackboneElement {
                private String initiator;

                private String receiver;

                private String description;

                private Boolean initiatorActive;

                private Boolean receiverActive;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class Alternative extends BackboneElement {
                private String title;

                private String description;

                public abstract List<? extends Step> getStep();
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ExampleScenario", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "name",
        "status",
        "experimental",
        "date",
        "publisher",
        "contact",
        "useContext",
        "jurisdiction",
        "copyright",
        "purpose",
        "actor",
        "instance",
        "process",
        "workflow"
    })
    public static class R4 extends ExampleScenario {
        private List<Actor> actor;

        private List<Instance> instance;

        private List<Process> process;

        private List<String> workflow;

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
        @ElementOrder({"actorId", "type", "name", "description"})
        public static class Actor extends ExampleScenario.Actor {
            private String actorId;

            private String name;

            @Override
            public Actor setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public Actor setDescription(String description) {
                super.setDescription(description);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"resourceId", "resourceType", "name", "description", "version", "containedInstance"})
        public static class Instance extends ExampleScenario.Instance {
            private String resourceId;

            private String resourceType;

            private String name;

            private List<Version> version;

            private List<ContainedInstance> containedInstance;

            @Override
            public Instance setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"versionId", "description"})
            public static class Version extends ExampleScenario.Instance.Version {
                private String versionId;

                @Override
                public Version setDescription(String description) {
                    super.setDescription(description);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ContainedInstance extends BackboneElement {
                private String resourceId;

                private String versionId;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"title", "description", "preConditions", "postConditions", "step"})
        public static class Process extends ExampleScenario.Process {
            private List<Step> step;

            @Override
            public Process setTitle(String title) {
                super.setTitle(title);
                return this;
            }

            @Override
            public Process setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Process setPreConditions(String preConditions) {
                super.setPreConditions(preConditions);
                return this;
            }

            @Override
            public Process setPostConditions(String postConditions) {
                super.setPostConditions(postConditions);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"process", "pause", "operation", "alternative"})
            public static class Step extends ExampleScenario.Process.Step {
                private List<Process> process;

                private Operation operation;

                private List<Alternative> alternative;

                @Override
                public Step setPause(Boolean pause) {
                    super.setPause(pause);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "number",
                    "type",
                    "name",
                    "initiator",
                    "receiver",
                    "description",
                    "initiatorActive",
                    "receiverActive",
                    "request",
                    "response"
                })
                public static class Operation extends ExampleScenario.Process.Step.Operation {
                    private String number;

                    private String type;

                    private String name;

                    private Instance.ContainedInstance request;

                    private Instance.ContainedInstance response;

                    @Override
                    public Operation setInitiator(String initiator) {
                        super.setInitiator(initiator);
                        return this;
                    }

                    @Override
                    public Operation setReceiver(String receiver) {
                        super.setReceiver(receiver);
                        return this;
                    }

                    @Override
                    public Operation setDescription(String description) {
                        super.setDescription(description);
                        return this;
                    }

                    @Override
                    public Operation setInitiatorActive(Boolean initiatorActive) {
                        super.setInitiatorActive(initiatorActive);
                        return this;
                    }

                    @Override
                    public Operation setReceiverActive(Boolean receiverActive) {
                        super.setReceiverActive(receiverActive);
                        return this;
                    }
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"title", "description", "step"})
                public static class Alternative extends ExampleScenario.Process.Step.Alternative {
                    private List<Step> step;

                    @Override
                    public Alternative setTitle(String title) {
                        super.setTitle(title);
                        return this;
                    }

                    @Override
                    public Alternative setDescription(String description) {
                        super.setDescription(description);
                        return this;
                    }
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ExampleScenario", fhirVersion = "5.0.0")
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
        "actor",
        "instance",
        "process"
    })
    public static class R5 extends ExampleScenario {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String title;

        private String description;

        private String copyrightLabel;

        private List<Actor> actor;

        private List<Instance> instance;

        private List<Process> process;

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
        @ElementOrder({"key", "type", "title", "description"})
        public static class Actor extends ExampleScenario.Actor {
            private String key;

            private String title;

            @Override
            public Actor setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public Actor setDescription(String description) {
                super.setDescription(description);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "key",
            "structureType",
            "structureVersion",
            "structureProfileCanonical",
            "structureProfileUri",
            "title",
            "description",
            "content",
            "version",
            "containedInstance"
        })
        public static class Instance extends ExampleScenario.Instance {
            private String key;

            private Coding structureType;

            private String structureVersion;

            private String structureProfileCanonical;

            private String structureProfileUri;

            private String title;

            private Reference content;

            private List<Version> version;

            private List<ContainedInstance> containedInstance;

            @Override
            public Instance setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"key", "title", "description", "content"})
            public static class Version extends ExampleScenario.Instance.Version {
                private String key;

                private String title;

                private Reference content;

                @Override
                public Version setDescription(String description) {
                    super.setDescription(description);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ContainedInstance extends BackboneElement {
                private String instanceReference;

                private String versionReference;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"title", "description", "preConditions", "postConditions", "step"})
        public static class Process extends ExampleScenario.Process {
            private List<Step> step;

            @Override
            public Process setTitle(String title) {
                super.setTitle(title);
                return this;
            }

            @Override
            public Process setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Process setPreConditions(String preConditions) {
                super.setPreConditions(preConditions);
                return this;
            }

            @Override
            public Process setPostConditions(String postConditions) {
                super.setPostConditions(postConditions);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"number", "process", "workflow", "operation", "alternative", "pause"})
            public static class Step extends ExampleScenario.Process.Step {
                private String number;

                private Process process;

                private String workflow;

                private Operation operation;

                private List<Alternative> alternative;

                @Override
                public Step setPause(Boolean pause) {
                    super.setPause(pause);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "type",
                    "title",
                    "initiator",
                    "receiver",
                    "description",
                    "initiatorActive",
                    "receiverActive",
                    "request",
                    "response"
                })
                public static class Operation extends ExampleScenario.Process.Step.Operation {
                    private Coding type;

                    private String title;

                    private Instance.ContainedInstance request;

                    private Instance.ContainedInstance response;

                    @Override
                    public Operation setInitiator(String initiator) {
                        super.setInitiator(initiator);
                        return this;
                    }

                    @Override
                    public Operation setReceiver(String receiver) {
                        super.setReceiver(receiver);
                        return this;
                    }

                    @Override
                    public Operation setDescription(String description) {
                        super.setDescription(description);
                        return this;
                    }

                    @Override
                    public Operation setInitiatorActive(Boolean initiatorActive) {
                        super.setInitiatorActive(initiatorActive);
                        return this;
                    }

                    @Override
                    public Operation setReceiverActive(Boolean receiverActive) {
                        super.setReceiverActive(receiverActive);
                        return this;
                    }
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"title", "description", "step"})
                public static class Alternative extends ExampleScenario.Process.Step.Alternative {
                    private List<Step> step;

                    @Override
                    public Alternative setTitle(String title) {
                        super.setTitle(title);
                        return this;
                    }

                    @Override
                    public Alternative setDescription(String description) {
                        super.setDescription(description);
                        return this;
                    }
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ExampleScenario", fhirVersion = "6.0.0-snapshot1")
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
        "actor",
        "instance",
        "process"
    })
    public static class R6 extends ExampleScenario {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String title;

        private String description;

        private String copyrightLabel;

        private List<Actor> actor;

        private List<Instance> instance;

        private List<Process> process;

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
        @ElementOrder({"key", "type", "title", "description", "definition"})
        public static class Actor extends ExampleScenario.Actor {
            private String key;

            private String title;

            private String definition;

            @Override
            public Actor setType(String type) {
                super.setType(type);
                return this;
            }

            @Override
            public Actor setDescription(String description) {
                super.setDescription(description);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "key",
            "structureType",
            "structureVersion",
            "structureProfileCanonical",
            "structureProfileUri",
            "title",
            "description",
            "content",
            "version",
            "containedInstance"
        })
        public static class Instance extends ExampleScenario.Instance {
            private String key;

            private Coding structureType;

            private String structureVersion;

            private String structureProfileCanonical;

            private String structureProfileUri;

            private String title;

            private Reference content;

            private List<Version> version;

            private List<ContainedInstance> containedInstance;

            @Override
            public Instance setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"key", "title", "description", "content"})
            public static class Version extends ExampleScenario.Instance.Version {
                private String key;

                private String title;

                private Reference content;

                @Override
                public Version setDescription(String description) {
                    super.setDescription(description);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class ContainedInstance extends BackboneElement {
                private String instanceReference;

                private String versionReference;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"title", "description", "preConditions", "postConditions", "step"})
        public static class Process extends ExampleScenario.Process {
            private List<Step> step;

            @Override
            public Process setTitle(String title) {
                super.setTitle(title);
                return this;
            }

            @Override
            public Process setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public Process setPreConditions(String preConditions) {
                super.setPreConditions(preConditions);
                return this;
            }

            @Override
            public Process setPostConditions(String postConditions) {
                super.setPostConditions(postConditions);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"number", "process", "workflow", "operation", "alternative", "pause"})
            public static class Step extends ExampleScenario.Process.Step {
                private String number;

                private Process process;

                private String workflow;

                private Operation operation;

                private List<Alternative> alternative;

                @Override
                public Step setPause(Boolean pause) {
                    super.setPause(pause);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "type",
                    "title",
                    "definition",
                    "initiator",
                    "receiver",
                    "description",
                    "initiatorActive",
                    "receiverActive",
                    "request",
                    "response"
                })
                public static class Operation extends ExampleScenario.Process.Step.Operation {
                    private Coding type;

                    private String title;

                    private String definition;

                    private Instance.ContainedInstance request;

                    private Instance.ContainedInstance response;

                    @Override
                    public Operation setInitiator(String initiator) {
                        super.setInitiator(initiator);
                        return this;
                    }

                    @Override
                    public Operation setReceiver(String receiver) {
                        super.setReceiver(receiver);
                        return this;
                    }

                    @Override
                    public Operation setDescription(String description) {
                        super.setDescription(description);
                        return this;
                    }

                    @Override
                    public Operation setInitiatorActive(Boolean initiatorActive) {
                        super.setInitiatorActive(initiatorActive);
                        return this;
                    }

                    @Override
                    public Operation setReceiverActive(Boolean receiverActive) {
                        super.setReceiverActive(receiverActive);
                        return this;
                    }
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"title", "description", "step"})
                public static class Alternative extends ExampleScenario.Process.Step.Alternative {
                    private List<Step> step;

                    @Override
                    public Alternative setTitle(String title) {
                        super.setTitle(title);
                        return this;
                    }

                    @Override
                    public Alternative setDescription(String description) {
                        super.setDescription(description);
                        return this;
                    }
                }
            }
        }
    }
}
