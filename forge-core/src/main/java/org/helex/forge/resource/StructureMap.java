package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Address;
import org.helex.forge.datatype.Age;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.datatype.Contributor;
import org.helex.forge.datatype.Count;
import org.helex.forge.datatype.DataRequirement;
import org.helex.forge.datatype.Distance;
import org.helex.forge.datatype.Dosage;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.HumanName;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Meta;
import org.helex.forge.datatype.Money;
import org.helex.forge.datatype.ParameterDefinition;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.SampledData;
import org.helex.forge.datatype.Signature;
import org.helex.forge.datatype.Timing;
import org.helex.forge.datatype.TriggerDefinition;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR StructureMap — FHIR Mapping Language artifact for transforming one FHIR structure into
 * another.
 *
 * <p>This class holds what R4 and R5 give a map alike; {@link R5} is the full R5 shape — metadata,
 * {@code structure}, {@code import}, {@code const} and the {@code group}/{@code rule} tree with its
 * {@code source}, {@code target} and {@code dependent} backbones — and {@link R4} R4's. Forge
 * stores and retrieves maps; it does not execute them.
 *
 * <p>See https://hl7.org/fhir/structuremap.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/StructureMap")
public abstract class StructureMap extends DomainResource {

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

    private List<Structure> structure;

    @JsonProperty("import")
    private List<String> import_;

    public abstract List<? extends Group> getGroup();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Structure extends BackboneElement {
        private String url;
        private String mode; // source | queried | target | produced
        private String alias;
        private String documentation;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Group extends BackboneElement {
        private String name;

        @JsonProperty("extends")
        private String extends_;

        private String typeMode; // types | type-and-types | none
        private String documentation;
        private List<Input> input;

        public abstract List<? extends Rule> getRule();

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Input extends BackboneElement {
            private String name;

            private String type;

            private String mode;

            private String documentation;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Rule extends BackboneElement {
            private String name;

            private String documentation;

            public abstract List<? extends Source> getSource();

            public abstract List<? extends Target> getTarget();

            public abstract List<? extends Rule> getRule();

            public abstract List<? extends Dependent> getDependent();

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class Source extends BackboneElement {
                private String context;

                private Integer min;

                private String max;

                private String type;

                private String element;

                private String listMode;

                private String variable;

                private String condition;

                private String check;

                private String logMessage;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class Target extends BackboneElement {
                private String context;

                private String element;

                private String variable;

                private List<String> listMode;

                private String listRuleId;

                private String transform;

                public abstract List<? extends Parameter> getParameter();

                @Getter
                @Setter
                @Accessors(chain = true)
                public abstract static class Parameter extends BackboneElement {
                    private String valueId;

                    private String valueString;

                    private Boolean valueBoolean;

                    private Integer valueInteger;

                    private BigDecimal valueDecimal;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class Dependent extends BackboneElement {
                private String name;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Input extends BackboneElement {
        private String name;
        private String type;
        private String mode; // source | target
        private String documentation;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Rule extends BackboneElement {
        private String name;
        private List<Source> source;
        private List<Target> target;
        private List<Rule> rule;
        private List<Dependent> dependent;
        private String documentation;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Source extends BackboneElement {
        private String context;
        private Integer min;
        private String max;
        private String type;

        /** A string in R5; R4 had the choice {@code defaultValue[x]} (see {@link R4}). */
        private String defaultValue;

        private String element;
        private String listMode; // first | not_first | last | not_last | only_one
        private String variable;
        private String condition;
        private String check;
        private String logMessage;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Target extends BackboneElement {
        private String context;
        private String element;
        private String variable;
        private List<String> listMode; // first | share | last | single
        private String listRuleId;
        private String transform;
        private List<TargetParameter> parameter;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class TargetParameter extends BackboneElement {
        private String valueId;
        private String valueString;
        private Boolean valueBoolean;
        private Integer valueInteger;
        private BigDecimal valueDecimal;
        private LocalDate valueDate;
        private LocalTime valueTime;
        private OffsetDateTime valueDateTime;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Dependent extends BackboneElement {
        private String name;
        private List<TargetParameter> parameter;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/StructureMap", fhirVersion = "4.0.1")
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
        "structure",
        "import",
        "group"
    })
    public static class R4 extends StructureMap {
        private List<Group> group;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "extends", "typeMode", "documentation", "input", "rule"})
        public static class Group extends StructureMap.Group {
            private List<Rule> rule;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"name", "source", "target", "rule", "dependent", "documentation"})
            public static class Rule extends StructureMap.Group.Rule {
                private List<Source> source;

                private List<Target> target;

                private List<Rule> rule;

                private List<Dependent> dependent;

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "context",
                    "min",
                    "max",
                    "type",
                    "defaultValueBase64Binary",
                    "defaultValueBoolean",
                    "defaultValueCanonical",
                    "defaultValueCode",
                    "defaultValueDate",
                    "defaultValueDateTime",
                    "defaultValueDecimal",
                    "defaultValueId",
                    "defaultValueInstant",
                    "defaultValueInteger",
                    "defaultValueMarkdown",
                    "defaultValueOid",
                    "defaultValuePositiveInt",
                    "defaultValueString",
                    "defaultValueTime",
                    "defaultValueUnsignedInt",
                    "defaultValueUri",
                    "defaultValueUrl",
                    "defaultValueUuid",
                    "defaultValueAddress",
                    "defaultValueAge",
                    "defaultValueAnnotation",
                    "defaultValueAttachment",
                    "defaultValueCodeableConcept",
                    "defaultValueCoding",
                    "defaultValueContactPoint",
                    "defaultValueCount",
                    "defaultValueDistance",
                    "defaultValueDuration",
                    "defaultValueHumanName",
                    "defaultValueIdentifier",
                    "defaultValueMoney",
                    "defaultValuePeriod",
                    "defaultValueQuantity",
                    "defaultValueRange",
                    "defaultValueRatio",
                    "defaultValueReference",
                    "defaultValueSampledData",
                    "defaultValueSignature",
                    "defaultValueTiming",
                    "defaultValueContactDetail",
                    "defaultValueContributor",
                    "defaultValueDataRequirement",
                    "defaultValueExpression",
                    "defaultValueParameterDefinition",
                    "defaultValueRelatedArtifact",
                    "defaultValueTriggerDefinition",
                    "defaultValueUsageContext",
                    "defaultValueDosage",
                    "defaultValueMeta",
                    "element",
                    "listMode",
                    "variable",
                    "condition",
                    "check",
                    "logMessage"
                })
                public static class Source extends StructureMap.Group.Rule.Source {
                    private String defaultValueBase64Binary;

                    private Boolean defaultValueBoolean;

                    private String defaultValueCanonical;

                    private String defaultValueCode;

                    private LocalDate defaultValueDate;

                    private OffsetDateTime defaultValueDateTime;

                    private BigDecimal defaultValueDecimal;

                    private String defaultValueId;

                    private OffsetDateTime defaultValueInstant;

                    private Integer defaultValueInteger;

                    private String defaultValueMarkdown;

                    private String defaultValueOid;

                    private Integer defaultValuePositiveInt;

                    private String defaultValueString;

                    private LocalTime defaultValueTime;

                    private Integer defaultValueUnsignedInt;

                    private String defaultValueUri;

                    private String defaultValueUrl;

                    private String defaultValueUuid;

                    private Address defaultValueAddress;

                    private Age defaultValueAge;

                    private Annotation defaultValueAnnotation;

                    private Attachment defaultValueAttachment;

                    private CodeableConcept defaultValueCodeableConcept;

                    private Coding defaultValueCoding;

                    private ContactPoint defaultValueContactPoint;

                    private Count defaultValueCount;

                    private Distance defaultValueDistance;

                    private Duration defaultValueDuration;

                    private HumanName defaultValueHumanName;

                    private Identifier defaultValueIdentifier;

                    private Money defaultValueMoney;

                    private Period defaultValuePeriod;

                    private Quantity defaultValueQuantity;

                    private Range defaultValueRange;

                    private Ratio defaultValueRatio;

                    private Reference defaultValueReference;

                    private SampledData.R4 defaultValueSampledData;

                    private Signature defaultValueSignature;

                    private Timing defaultValueTiming;

                    private ContactDetail defaultValueContactDetail;

                    private Contributor defaultValueContributor;

                    private DataRequirement defaultValueDataRequirement;

                    private Expression defaultValueExpression;

                    private ParameterDefinition defaultValueParameterDefinition;

                    private RelatedArtifact.R4 defaultValueRelatedArtifact;

                    private TriggerDefinition defaultValueTriggerDefinition;

                    private UsageContext defaultValueUsageContext;

                    private Dosage.R4 defaultValueDosage;

                    private Meta defaultValueMeta;

                    @Override
                    public Source setContext(String context) {
                        super.setContext(context);
                        return this;
                    }

                    @Override
                    public Source setMin(Integer min) {
                        super.setMin(min);
                        return this;
                    }

                    @Override
                    public Source setMax(String max) {
                        super.setMax(max);
                        return this;
                    }

                    @Override
                    public Source setType(String type) {
                        super.setType(type);
                        return this;
                    }

                    @Override
                    public Source setElement(String element) {
                        super.setElement(element);
                        return this;
                    }

                    @Override
                    public Source setListMode(String listMode) {
                        super.setListMode(listMode);
                        return this;
                    }

                    @Override
                    public Source setVariable(String variable) {
                        super.setVariable(variable);
                        return this;
                    }

                    @Override
                    public Source setCondition(String condition) {
                        super.setCondition(condition);
                        return this;
                    }

                    @Override
                    public Source setCheck(String check) {
                        super.setCheck(check);
                        return this;
                    }

                    @Override
                    public Source setLogMessage(String logMessage) {
                        super.setLogMessage(logMessage);
                        return this;
                    }
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "context",
                    "contextType",
                    "element",
                    "variable",
                    "listMode",
                    "listRuleId",
                    "transform",
                    "parameter"
                })
                public static class Target extends StructureMap.Group.Rule.Target {
                    private String contextType;

                    private List<Parameter> parameter;

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    @ElementOrder({"valueId", "valueString", "valueBoolean", "valueInteger", "valueDecimal"})
                    public static class Parameter extends StructureMap.Group.Rule.Target.Parameter {

                        @Override
                        public Parameter setValueId(String valueId) {
                            super.setValueId(valueId);
                            return this;
                        }

                        @Override
                        public Parameter setValueString(String valueString) {
                            super.setValueString(valueString);
                            return this;
                        }

                        @Override
                        public Parameter setValueBoolean(Boolean valueBoolean) {
                            super.setValueBoolean(valueBoolean);
                            return this;
                        }

                        @Override
                        public Parameter setValueInteger(Integer valueInteger) {
                            super.setValueInteger(valueInteger);
                            return this;
                        }

                        @Override
                        public Parameter setValueDecimal(BigDecimal valueDecimal) {
                            super.setValueDecimal(valueDecimal);
                            return this;
                        }
                    }

                    @Override
                    public Target setContext(String context) {
                        super.setContext(context);
                        return this;
                    }

                    @Override
                    public Target setElement(String element) {
                        super.setElement(element);
                        return this;
                    }

                    @Override
                    public Target setVariable(String variable) {
                        super.setVariable(variable);
                        return this;
                    }

                    @Override
                    public Target setListMode(List<String> listMode) {
                        super.setListMode(listMode);
                        return this;
                    }

                    @Override
                    public Target setListRuleId(String listRuleId) {
                        super.setListRuleId(listRuleId);
                        return this;
                    }

                    @Override
                    public Target setTransform(String transform) {
                        super.setTransform(transform);
                        return this;
                    }
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"name", "variable"})
                public static class Dependent extends StructureMap.Group.Rule.Dependent {
                    private List<String> variable;

                    @Override
                    public Dependent setName(String name) {
                        super.setName(name);
                        return this;
                    }
                }

                @Override
                public Rule setName(String name) {
                    super.setName(name);
                    return this;
                }

                @Override
                public Rule setDocumentation(String documentation) {
                    super.setDocumentation(documentation);
                    return this;
                }
            }

            @Override
            public Group setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Group setExtends_(String extends_) {
                super.setExtends_(extends_);
                return this;
            }

            @Override
            public Group setTypeMode(String typeMode) {
                super.setTypeMode(typeMode);
                return this;
            }

            @Override
            public Group setDocumentation(String documentation) {
                super.setDocumentation(documentation);
                return this;
            }

            @Override
            public Group setInput(List<Input> input) {
                super.setInput(input);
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
        public R4 setStructure(List<Structure> structure) {
            super.setStructure(structure);
            return this;
        }

        @Override
        public R4 setImport_(List<String> import_) {
            super.setImport_(import_);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/StructureMap", fhirVersion = "5.0.0")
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
        "structure",
        "import",
        "const",
        "group"
    })
    public static class R5 extends StructureMap {
        private String versionAlgorithmString;
        private Coding versionAlgorithmCoding;
        private String copyrightLabel;

        @JsonProperty("const")
        private List<Const> const_;

        private List<Group> group;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Const extends BackboneElement {
            private String name;
            private String value;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "extends", "typeMode", "documentation", "input", "rule"})
        public static class Group extends StructureMap.Group {
            private List<Rule> rule;

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"name", "source", "target", "rule", "dependent", "documentation"})
            public static class Rule extends StructureMap.Group.Rule {
                private List<Source> source;

                private List<Target> target;

                private List<Rule> rule;

                private List<Dependent> dependent;

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "context",
                    "min",
                    "max",
                    "type",
                    "defaultValue",
                    "element",
                    "listMode",
                    "variable",
                    "condition",
                    "check",
                    "logMessage"
                })
                public static class Source extends StructureMap.Group.Rule.Source {
                    private String defaultValue;

                    @Override
                    public Source setContext(String context) {
                        super.setContext(context);
                        return this;
                    }

                    @Override
                    public Source setMin(Integer min) {
                        super.setMin(min);
                        return this;
                    }

                    @Override
                    public Source setMax(String max) {
                        super.setMax(max);
                        return this;
                    }

                    @Override
                    public Source setType(String type) {
                        super.setType(type);
                        return this;
                    }

                    @Override
                    public Source setElement(String element) {
                        super.setElement(element);
                        return this;
                    }

                    @Override
                    public Source setListMode(String listMode) {
                        super.setListMode(listMode);
                        return this;
                    }

                    @Override
                    public Source setVariable(String variable) {
                        super.setVariable(variable);
                        return this;
                    }

                    @Override
                    public Source setCondition(String condition) {
                        super.setCondition(condition);
                        return this;
                    }

                    @Override
                    public Source setCheck(String check) {
                        super.setCheck(check);
                        return this;
                    }

                    @Override
                    public Source setLogMessage(String logMessage) {
                        super.setLogMessage(logMessage);
                        return this;
                    }
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"context", "element", "variable", "listMode", "listRuleId", "transform", "parameter"})
                public static class Target extends StructureMap.Group.Rule.Target {
                    private List<Parameter> parameter;

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    @ElementOrder({
                        "valueId",
                        "valueString",
                        "valueBoolean",
                        "valueInteger",
                        "valueDecimal",
                        "valueDate",
                        "valueTime",
                        "valueDateTime"
                    })
                    public static class Parameter extends StructureMap.Group.Rule.Target.Parameter {
                        private LocalDate valueDate;

                        private LocalTime valueTime;

                        private OffsetDateTime valueDateTime;

                        @Override
                        public Parameter setValueId(String valueId) {
                            super.setValueId(valueId);
                            return this;
                        }

                        @Override
                        public Parameter setValueString(String valueString) {
                            super.setValueString(valueString);
                            return this;
                        }

                        @Override
                        public Parameter setValueBoolean(Boolean valueBoolean) {
                            super.setValueBoolean(valueBoolean);
                            return this;
                        }

                        @Override
                        public Parameter setValueInteger(Integer valueInteger) {
                            super.setValueInteger(valueInteger);
                            return this;
                        }

                        @Override
                        public Parameter setValueDecimal(BigDecimal valueDecimal) {
                            super.setValueDecimal(valueDecimal);
                            return this;
                        }
                    }

                    @Override
                    public Target setContext(String context) {
                        super.setContext(context);
                        return this;
                    }

                    @Override
                    public Target setElement(String element) {
                        super.setElement(element);
                        return this;
                    }

                    @Override
                    public Target setVariable(String variable) {
                        super.setVariable(variable);
                        return this;
                    }

                    @Override
                    public Target setListMode(List<String> listMode) {
                        super.setListMode(listMode);
                        return this;
                    }

                    @Override
                    public Target setListRuleId(String listRuleId) {
                        super.setListRuleId(listRuleId);
                        return this;
                    }

                    @Override
                    public Target setTransform(String transform) {
                        super.setTransform(transform);
                        return this;
                    }
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"name", "parameter"})
                public static class Dependent extends StructureMap.Group.Rule.Dependent {
                    private List<Target.Parameter> parameter;

                    @Override
                    public Dependent setName(String name) {
                        super.setName(name);
                        return this;
                    }
                }

                @Override
                public Rule setName(String name) {
                    super.setName(name);
                    return this;
                }

                @Override
                public Rule setDocumentation(String documentation) {
                    super.setDocumentation(documentation);
                    return this;
                }
            }

            @Override
            public Group setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Group setExtends_(String extends_) {
                super.setExtends_(extends_);
                return this;
            }

            @Override
            public Group setTypeMode(String typeMode) {
                super.setTypeMode(typeMode);
                return this;
            }

            @Override
            public Group setDocumentation(String documentation) {
                super.setDocumentation(documentation);
                return this;
            }

            @Override
            public Group setInput(List<Input> input) {
                super.setInput(input);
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
        public R5 setStructure(List<Structure> structure) {
            super.setStructure(structure);
            return this;
        }

        @Override
        public R5 setImport_(List<String> import_) {
            super.setImport_(import_);
            return this;
        }
    }
}
