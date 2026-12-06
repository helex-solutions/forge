package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/TestReport")
public abstract class TestReport extends DomainResource {
    private Identifier identifier;

    private String name;

    private String status;

    private String result;

    private BigDecimal score;

    private String tester;

    private OffsetDateTime issued;

    private List<Participant> participant;

    private Teardown teardown;

    public abstract Setup getSetup();

    public abstract List<? extends Test> getTest();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Participant extends BackboneElement {
        private String type;

        private String uri;

        private String display;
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
                private String result;

                private String message;

                private String detail;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class Assert extends BackboneElement {
                private String result;

                private String message;

                private String detail;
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/TestReport", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "name",
        "status",
        "testScript",
        "result",
        "score",
        "tester",
        "issued",
        "participant",
        "setup",
        "test",
        "teardown"
    })
    public static class R4 extends TestReport {
        private Reference testScript;

        private Setup setup;

        private List<Test> test;

        @Override
        public R4 setIdentifier(Identifier identifier) {
            super.setIdentifier(identifier);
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
        public R4 setResult(String result) {
            super.setResult(result);
            return this;
        }

        @Override
        public R4 setScore(BigDecimal score) {
            super.setScore(score);
            return this;
        }

        @Override
        public R4 setTester(String tester) {
            super.setTester(tester);
            return this;
        }

        @Override
        public R4 setIssued(OffsetDateTime issued) {
            super.setIssued(issued);
            return this;
        }

        @Override
        public R4 setParticipant(List<Participant> participant) {
            super.setParticipant(participant);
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
        @ElementOrder({"action"})
        public static class Setup extends TestReport.Setup {
            private List<Action> action;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"operation", "assert"})
            public static class Action extends TestReport.Setup.Action {
                @JsonProperty("assert")
                private Assert assert_;

                @Override
                public Action setOperation(TestReport.Setup.Action.Operation operation) {
                    super.setOperation(operation);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"result", "message", "detail"})
                public static class Assert extends TestReport.Setup.Action.Assert {
                    @Override
                    public Assert setResult(String result) {
                        super.setResult(result);
                        return this;
                    }

                    @Override
                    public Assert setMessage(String message) {
                        super.setMessage(message);
                        return this;
                    }

                    @Override
                    public Assert setDetail(String detail) {
                        super.setDetail(detail);
                        return this;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "description", "action"})
        public static class Test extends TestReport.Test {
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
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/TestReport", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "name",
        "status",
        "testScript",
        "result",
        "score",
        "tester",
        "issued",
        "participant",
        "setup",
        "test",
        "teardown"
    })
    public static class R5 extends TestReport {
        private String testScript;

        private Setup setup;

        private List<Test> test;

        @Override
        public R5 setIdentifier(Identifier identifier) {
            super.setIdentifier(identifier);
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
        public R5 setResult(String result) {
            super.setResult(result);
            return this;
        }

        @Override
        public R5 setScore(BigDecimal score) {
            super.setScore(score);
            return this;
        }

        @Override
        public R5 setTester(String tester) {
            super.setTester(tester);
            return this;
        }

        @Override
        public R5 setIssued(OffsetDateTime issued) {
            super.setIssued(issued);
            return this;
        }

        @Override
        public R5 setParticipant(List<Participant> participant) {
            super.setParticipant(participant);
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
        @ElementOrder({"action"})
        public static class Setup extends TestReport.Setup {
            private List<Action> action;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"operation", "assert"})
            public static class Action extends TestReport.Setup.Action {
                @JsonProperty("assert")
                private Assert assert_;

                @Override
                public Action setOperation(TestReport.Setup.Action.Operation operation) {
                    super.setOperation(operation);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"result", "message", "detail", "requirement"})
                public static class Assert extends TestReport.Setup.Action.Assert {
                    private List<Requirement> requirement;

                    @Override
                    public Assert setResult(String result) {
                        super.setResult(result);
                        return this;
                    }

                    @Override
                    public Assert setMessage(String message) {
                        super.setMessage(message);
                        return this;
                    }

                    @Override
                    public Assert setDetail(String detail) {
                        super.setDetail(detail);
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
        public static class Test extends TestReport.Test {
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
