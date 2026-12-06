package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Range;
import org.helex.forge.datatype.Ratio;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MeasureReport")
public abstract class MeasureReport extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private String type;

    private String measure;

    private Reference subject;

    private OffsetDateTime date;

    private Reference reporter;

    private Period period;

    private List<Reference> evaluatedResource;

    public abstract List<? extends Group> getGroup();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Group extends BackboneElement {
        private CodeableConcept code;

        public abstract List<? extends Population> getPopulation();

        public abstract List<? extends Stratifier> getStratifier();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Population extends BackboneElement {
            private CodeableConcept code;

            private Integer count;

            private Reference subjectResults;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Stratifier extends BackboneElement {
            public abstract List<? extends Stratum> getStratum();

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class Stratum extends BackboneElement {
                public abstract List<? extends Component> getComponent();

                public abstract List<? extends Population> getPopulation();

                @Getter
                @Setter
                @Accessors(chain = true)
                public abstract static class Component extends BackboneElement {
                    private CodeableConcept code;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                public abstract static class Population extends BackboneElement {
                    private CodeableConcept code;

                    private Integer count;

                    private Reference subjectResults;
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MeasureReport", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "type",
        "measure",
        "subject",
        "date",
        "reporter",
        "period",
        "improvementNotation",
        "group",
        "evaluatedResource"
    })
    public static class R4 extends MeasureReport {
        private CodeableConcept improvementNotation;

        private List<Group> group;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R4 setMeasure(String measure) {
            super.setMeasure(measure);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R4 setReporter(Reference reporter) {
            super.setReporter(reporter);
            return this;
        }

        @Override
        public R4 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R4 setEvaluatedResource(List<Reference> evaluatedResource) {
            super.setEvaluatedResource(evaluatedResource);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "population", "measureScore", "stratifier"})
        public static class Group extends MeasureReport.Group {
            private List<Population> population;

            private Quantity measureScore;

            private List<Stratifier> stratifier;

            @Override
            public Group setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "count", "subjectResults"})
            public static class Population extends MeasureReport.Group.Population {
                @Override
                public Population setCode(CodeableConcept code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Population setCount(Integer count) {
                    super.setCount(count);
                    return this;
                }

                @Override
                public Population setSubjectResults(Reference subjectResults) {
                    super.setSubjectResults(subjectResults);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "stratum"})
            public static class Stratifier extends MeasureReport.Group.Stratifier {
                private List<CodeableConcept> code;

                private List<Stratum> stratum;

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"value", "component", "population", "measureScore"})
                public static class Stratum extends MeasureReport.Group.Stratifier.Stratum {
                    private CodeableConcept value;

                    private List<Component> component;

                    private List<Population> population;

                    private Quantity measureScore;

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    @ElementOrder({"code", "value"})
                    public static class Component extends MeasureReport.Group.Stratifier.Stratum.Component {
                        private CodeableConcept value;

                        @Override
                        public Component setCode(CodeableConcept code) {
                            super.setCode(code);
                            return this;
                        }
                    }

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    @ElementOrder({"code", "count", "subjectResults"})
                    public static class Population extends MeasureReport.Group.Stratifier.Stratum.Population {
                        @Override
                        public Population setCode(CodeableConcept code) {
                            super.setCode(code);
                            return this;
                        }

                        @Override
                        public Population setCount(Integer count) {
                            super.setCount(count);
                            return this;
                        }

                        @Override
                        public Population setSubjectResults(Reference subjectResults) {
                            super.setSubjectResults(subjectResults);
                            return this;
                        }
                    }
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MeasureReport", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "type",
        "dataUpdateType",
        "measure",
        "subject",
        "date",
        "reporter",
        "reportingVendor",
        "location",
        "period",
        "inputParameters",
        "scoring",
        "improvementNotation",
        "group",
        "supplementalData",
        "evaluatedResource"
    })
    public static class R5 extends MeasureReport {
        private String dataUpdateType;

        private Reference reportingVendor;

        private Reference location;

        private Reference inputParameters;

        private CodeableConcept scoring;

        private CodeableConcept improvementNotation;

        private List<Group> group;

        private List<Reference> supplementalData;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R5 setMeasure(String measure) {
            super.setMeasure(measure);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R5 setReporter(Reference reporter) {
            super.setReporter(reporter);
            return this;
        }

        @Override
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R5 setEvaluatedResource(List<Reference> evaluatedResource) {
            super.setEvaluatedResource(evaluatedResource);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "linkId",
            "code",
            "subject",
            "population",
            "measureScoreQuantity",
            "measureScoreDateTime",
            "measureScoreCodeableConcept",
            "measureScorePeriod",
            "measureScoreRange",
            "measureScoreDuration",
            "stratifier"
        })
        public static class Group extends MeasureReport.Group {
            private String linkId;

            private Reference subject;

            private List<Population> population;

            private Quantity measureScoreQuantity;

            private OffsetDateTime measureScoreDateTime;

            private CodeableConcept measureScoreCodeableConcept;

            private Period measureScorePeriod;

            private Range measureScoreRange;

            private Duration measureScoreDuration;

            private List<Stratifier> stratifier;

            @Override
            public Group setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"linkId", "code", "count", "subjectResults", "subjectReport", "subjects"})
            public static class Population extends MeasureReport.Group.Population {
                private String linkId;

                private List<Reference> subjectReport;

                private Reference subjects;

                @Override
                public Population setCode(CodeableConcept code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Population setCount(Integer count) {
                    super.setCount(count);
                    return this;
                }

                @Override
                public Population setSubjectResults(Reference subjectResults) {
                    super.setSubjectResults(subjectResults);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"linkId", "code", "stratum"})
            public static class Stratifier extends MeasureReport.Group.Stratifier {
                private String linkId;

                private CodeableConcept code;

                private List<Stratum> stratum;

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "valueCodeableConcept",
                    "valueBoolean",
                    "valueQuantity",
                    "valueRange",
                    "valueReference",
                    "component",
                    "population",
                    "measureScoreQuantity",
                    "measureScoreDateTime",
                    "measureScoreCodeableConcept",
                    "measureScorePeriod",
                    "measureScoreRange",
                    "measureScoreDuration"
                })
                public static class Stratum extends MeasureReport.Group.Stratifier.Stratum {
                    private CodeableConcept valueCodeableConcept;

                    private Boolean valueBoolean;

                    private Quantity valueQuantity;

                    private Range valueRange;

                    private Reference valueReference;

                    private List<Component> component;

                    private List<Population> population;

                    private Quantity measureScoreQuantity;

                    private OffsetDateTime measureScoreDateTime;

                    private CodeableConcept measureScoreCodeableConcept;

                    private Period measureScorePeriod;

                    private Range measureScoreRange;

                    private Duration measureScoreDuration;

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    @ElementOrder({
                        "linkId",
                        "code",
                        "valueCodeableConcept",
                        "valueBoolean",
                        "valueQuantity",
                        "valueRange",
                        "valueReference"
                    })
                    public static class Component extends MeasureReport.Group.Stratifier.Stratum.Component {
                        private String linkId;

                        private CodeableConcept valueCodeableConcept;

                        private Boolean valueBoolean;

                        private Quantity valueQuantity;

                        private Range valueRange;

                        private Reference valueReference;

                        @Override
                        public Component setCode(CodeableConcept code) {
                            super.setCode(code);
                            return this;
                        }
                    }

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    @ElementOrder({"linkId", "code", "count", "subjectResults", "subjectReport", "subjects"})
                    public static class Population extends MeasureReport.Group.Stratifier.Stratum.Population {
                        private String linkId;

                        private List<Reference> subjectReport;

                        private Reference subjects;

                        @Override
                        public Population setCode(CodeableConcept code) {
                            super.setCode(code);
                            return this;
                        }

                        @Override
                        public Population setCount(Integer count) {
                            super.setCount(count);
                            return this;
                        }

                        @Override
                        public Population setSubjectResults(Reference subjectResults) {
                            super.setSubjectResults(subjectResults);
                            return this;
                        }
                    }
                }
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/MeasureReport", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "category",
        "messages",
        "status",
        "type",
        "dataUpdateType",
        "measure",
        "subject",
        "date",
        "reporter",
        "reportingVendor",
        "location",
        "period",
        "inputParameters",
        "group",
        "supplementalData",
        "evaluatedResource"
    })
    public static class R6 extends MeasureReport {
        private CodeableConcept category;

        private Reference messages;

        private String dataUpdateType;

        private Reference reportingVendor;

        private List<Reference> location;

        private Reference inputParameters;

        private List<Group> group;

        private List<Reference> supplementalData;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setType(String type) {
            super.setType(type);
            return this;
        }

        @Override
        public R6 setMeasure(String measure) {
            super.setMeasure(measure);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R6 setReporter(Reference reporter) {
            super.setReporter(reporter);
            return this;
        }

        @Override
        public R6 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R6 setEvaluatedResource(List<Reference> evaluatedResource) {
            super.setEvaluatedResource(evaluatedResource);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "linkId",
            "title",
            "calculatedDate",
            "code",
            "description",
            "type",
            "subject",
            "scoring",
            "compositeScoring",
            "improvementNotation",
            "improvementNotationGuidance",
            "population",
            "measureScoreQuantity",
            "measureScoreDateTime",
            "measureScoreCodeableConcept",
            "measureScorePeriod",
            "measureScoreRange",
            "measureScoreDuration",
            "measureScoreBoolean",
            "measureScoreRatio",
            "stratifier"
        })
        public static class Group extends MeasureReport.Group {
            private String linkId;

            private String title;

            private OffsetDateTime calculatedDate;

            private String description;

            private CodeableConcept type;

            private Reference subject;

            private CodeableConcept scoring;

            private CodeableConcept compositeScoring;

            private CodeableConcept improvementNotation;

            private String improvementNotationGuidance;

            private List<Population> population;

            private Quantity measureScoreQuantity;

            private OffsetDateTime measureScoreDateTime;

            private CodeableConcept measureScoreCodeableConcept;

            private Period measureScorePeriod;

            private Range measureScoreRange;

            private Duration measureScoreDuration;

            private Boolean measureScoreBoolean;

            private Ratio measureScoreRatio;

            private List<Stratifier> stratifier;

            @Override
            public Group setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "linkId",
                "title",
                "code",
                "description",
                "count",
                "countQuantity",
                "subjectResults",
                "subjectReport",
                "subjects"
            })
            public static class Population extends MeasureReport.Group.Population {
                private String linkId;

                private String title;

                private String description;

                private Quantity countQuantity;

                private List<Reference> subjectReport;

                private Reference subjects;

                @Override
                public Population setCode(CodeableConcept code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Population setCount(Integer count) {
                    super.setCount(count);
                    return this;
                }

                @Override
                public Population setSubjectResults(Reference subjectResults) {
                    super.setSubjectResults(subjectResults);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"linkId", "title", "code", "description", "stratum"})
            public static class Stratifier extends MeasureReport.Group.Stratifier {
                private String linkId;

                private String title;

                private CodeableConcept code;

                private String description;

                private List<Stratum> stratum;

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({
                    "valueCodeableConcept",
                    "valueBoolean",
                    "valuePeriod",
                    "valueQuantity",
                    "valueRange",
                    "valueReference",
                    "valueString",
                    "component",
                    "population",
                    "measureScoreQuantity",
                    "measureScoreDateTime",
                    "measureScoreCodeableConcept",
                    "measureScorePeriod",
                    "measureScoreRange",
                    "measureScoreDuration",
                    "measureScoreBoolean",
                    "measureScoreRatio"
                })
                public static class Stratum extends MeasureReport.Group.Stratifier.Stratum {
                    private CodeableConcept valueCodeableConcept;

                    private Boolean valueBoolean;

                    private Period valuePeriod;

                    private Quantity valueQuantity;

                    private Range valueRange;

                    private Reference valueReference;

                    private String valueString;

                    private List<Component> component;

                    private List<Population> population;

                    private Quantity measureScoreQuantity;

                    private OffsetDateTime measureScoreDateTime;

                    private CodeableConcept measureScoreCodeableConcept;

                    private Period measureScorePeriod;

                    private Range measureScoreRange;

                    private Duration measureScoreDuration;

                    private Boolean measureScoreBoolean;

                    private Ratio measureScoreRatio;

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    @ElementOrder({
                        "linkId",
                        "code",
                        "description",
                        "valueCodeableConcept",
                        "valueBoolean",
                        "valuePeriod",
                        "valueQuantity",
                        "valueRange",
                        "valueReference",
                        "valueString"
                    })
                    public static class Component extends MeasureReport.Group.Stratifier.Stratum.Component {
                        private String linkId;

                        private String description;

                        private CodeableConcept valueCodeableConcept;

                        private Boolean valueBoolean;

                        private Period valuePeriod;

                        private Quantity valueQuantity;

                        private Range valueRange;

                        private Reference valueReference;

                        private String valueString;

                        @Override
                        public Component setCode(CodeableConcept code) {
                            super.setCode(code);
                            return this;
                        }
                    }

                    @Getter
                    @Setter
                    @Accessors(chain = true)
                    @ElementOrder({
                        "linkId",
                        "code",
                        "count",
                        "countQuantity",
                        "subjectResults",
                        "subjectReport",
                        "subjects"
                    })
                    public static class Population extends MeasureReport.Group.Stratifier.Stratum.Population {
                        private String linkId;

                        private Quantity countQuantity;

                        private List<Reference> subjectReport;

                        private Reference subjects;

                        @Override
                        public Population setCode(CodeableConcept code) {
                            super.setCode(code);
                            return this;
                        }

                        @Override
                        public Population setCount(Integer count) {
                            super.setCount(count);
                            return this;
                        }

                        @Override
                        public Population setSubjectResults(Reference subjectResults) {
                            super.setSubjectResults(subjectResults);
                            return this;
                        }
                    }
                }
            }
        }
    }
}
