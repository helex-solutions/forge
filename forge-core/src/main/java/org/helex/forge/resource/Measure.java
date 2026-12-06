package org.helex.forge.resource;

import java.math.BigDecimal;
import java.time.LocalDate;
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
import org.helex.forge.datatype.DataRequirement;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Measure")
public abstract class Measure extends DomainResource {
    private String url;

    private List<Identifier> identifier;

    private String version;

    private String name;

    private String title;

    private String subtitle;

    private String status;

    private Boolean experimental;

    private CodeableConcept subjectCodeableConcept;

    private Reference subjectReference;

    private OffsetDateTime date;

    private String publisher;

    private List<ContactDetail> contact;

    private String description;

    private List<UsageContext> useContext;

    private List<CodeableConcept> jurisdiction;

    private String purpose;

    private String usage;

    private String copyright;

    private LocalDate approvalDate;

    private LocalDate lastReviewDate;

    private Period effectivePeriod;

    private List<CodeableConcept> topic;

    private List<ContactDetail> author;

    private List<ContactDetail> editor;

    private List<ContactDetail> reviewer;

    private List<ContactDetail> endorser;

    private List<String> library;

    private String disclaimer;

    private String riskAdjustment;

    private String rateAggregation;

    private String rationale;

    private String clinicalRecommendationStatement;

    public abstract List<? extends Group> getGroup();

    public abstract List<? extends SupplementalData> getSupplementalData();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Group extends BackboneElement {
        private CodeableConcept code;

        private String description;

        public abstract List<? extends Population> getPopulation();

        public abstract List<? extends Stratifier> getStratifier();

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Population extends BackboneElement {
            private CodeableConcept code;

            private String description;

            private Expression criteria;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public abstract static class Stratifier extends BackboneElement {
            private CodeableConcept code;

            private String description;

            private Expression criteria;

            public abstract List<? extends Component> getComponent();

            @Getter
            @Setter
            @Accessors(chain = true)
            public abstract static class Component extends BackboneElement {
                private CodeableConcept code;

                private String description;

                private Expression criteria;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class SupplementalData extends BackboneElement {
        private CodeableConcept code;

        private List<CodeableConcept> usage;

        private String description;

        private Expression criteria;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Measure", fhirVersion = "4.0.1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "name",
        "title",
        "subtitle",
        "status",
        "experimental",
        "subjectCodeableConcept",
        "subjectReference",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "usage",
        "copyright",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "topic",
        "author",
        "editor",
        "reviewer",
        "endorser",
        "relatedArtifact",
        "library",
        "disclaimer",
        "scoring",
        "compositeScoring",
        "type",
        "riskAdjustment",
        "rateAggregation",
        "rationale",
        "clinicalRecommendationStatement",
        "improvementNotation",
        "definition",
        "guidance",
        "group",
        "supplementalData"
    })
    public static class R4 extends Measure {
        private List<RelatedArtifact.R4> relatedArtifact;

        private CodeableConcept scoring;

        private CodeableConcept compositeScoring;

        private List<CodeableConcept> type;

        private CodeableConcept improvementNotation;

        private List<String> definition;

        private String guidance;

        private List<Group> group;

        private List<SupplementalData> supplementalData;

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
        public R4 setSubtitle(String subtitle) {
            super.setSubtitle(subtitle);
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
        public R4 setSubjectCodeableConcept(CodeableConcept subjectCodeableConcept) {
            super.setSubjectCodeableConcept(subjectCodeableConcept);
            return this;
        }

        @Override
        public R4 setSubjectReference(Reference subjectReference) {
            super.setSubjectReference(subjectReference);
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
        public R4 setUsage(String usage) {
            super.setUsage(usage);
            return this;
        }

        @Override
        public R4 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R4 setApprovalDate(LocalDate approvalDate) {
            super.setApprovalDate(approvalDate);
            return this;
        }

        @Override
        public R4 setLastReviewDate(LocalDate lastReviewDate) {
            super.setLastReviewDate(lastReviewDate);
            return this;
        }

        @Override
        public R4 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Override
        public R4 setTopic(List<CodeableConcept> topic) {
            super.setTopic(topic);
            return this;
        }

        @Override
        public R4 setAuthor(List<ContactDetail> author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R4 setEditor(List<ContactDetail> editor) {
            super.setEditor(editor);
            return this;
        }

        @Override
        public R4 setReviewer(List<ContactDetail> reviewer) {
            super.setReviewer(reviewer);
            return this;
        }

        @Override
        public R4 setEndorser(List<ContactDetail> endorser) {
            super.setEndorser(endorser);
            return this;
        }

        @Override
        public R4 setLibrary(List<String> library) {
            super.setLibrary(library);
            return this;
        }

        @Override
        public R4 setDisclaimer(String disclaimer) {
            super.setDisclaimer(disclaimer);
            return this;
        }

        @Override
        public R4 setRiskAdjustment(String riskAdjustment) {
            super.setRiskAdjustment(riskAdjustment);
            return this;
        }

        @Override
        public R4 setRateAggregation(String rateAggregation) {
            super.setRateAggregation(rateAggregation);
            return this;
        }

        @Override
        public R4 setRationale(String rationale) {
            super.setRationale(rationale);
            return this;
        }

        @Override
        public R4 setClinicalRecommendationStatement(String clinicalRecommendationStatement) {
            super.setClinicalRecommendationStatement(clinicalRecommendationStatement);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "description", "population", "stratifier"})
        public static class Group extends Measure.Group {
            private List<Population> population;

            private List<Stratifier> stratifier;

            @Override
            public Group setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Group setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "description", "criteria"})
            public static class Population extends Measure.Group.Population {
                @Override
                public Population setCode(CodeableConcept code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Population setDescription(String description) {
                    super.setDescription(description);
                    return this;
                }

                @Override
                public Population setCriteria(Expression criteria) {
                    super.setCriteria(criteria);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"code", "description", "criteria", "component"})
            public static class Stratifier extends Measure.Group.Stratifier {
                private List<Component> component;

                @Override
                public Stratifier setCode(CodeableConcept code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Stratifier setDescription(String description) {
                    super.setDescription(description);
                    return this;
                }

                @Override
                public Stratifier setCriteria(Expression criteria) {
                    super.setCriteria(criteria);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"code", "description", "criteria"})
                public static class Component extends Measure.Group.Stratifier.Component {
                    @Override
                    public Component setCode(CodeableConcept code) {
                        super.setCode(code);
                        return this;
                    }

                    @Override
                    public Component setDescription(String description) {
                        super.setDescription(description);
                        return this;
                    }

                    @Override
                    public Component setCriteria(Expression criteria) {
                        super.setCriteria(criteria);
                        return this;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"code", "usage", "description", "criteria"})
        public static class SupplementalData extends Measure.SupplementalData {
            @Override
            public SupplementalData setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public SupplementalData setUsage(List<CodeableConcept> usage) {
                super.setUsage(usage);
                return this;
            }

            @Override
            public SupplementalData setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public SupplementalData setCriteria(Expression criteria) {
                super.setCriteria(criteria);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Measure", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "subtitle",
        "status",
        "experimental",
        "subjectCodeableConcept",
        "subjectReference",
        "basis",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "usage",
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
        "library",
        "disclaimer",
        "scoring",
        "scoringUnit",
        "compositeScoring",
        "type",
        "riskAdjustment",
        "rateAggregation",
        "rationale",
        "clinicalRecommendationStatement",
        "improvementNotation",
        "term",
        "guidance",
        "group",
        "supplementalData"
    })
    public static class R5 extends Measure {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String basis;

        private String copyrightLabel;

        private List<RelatedArtifact> relatedArtifact;

        private CodeableConcept scoring;

        private CodeableConcept scoringUnit;

        private CodeableConcept compositeScoring;

        private List<CodeableConcept> type;

        private CodeableConcept improvementNotation;

        private List<Term> term;

        private String guidance;

        private List<Group> group;

        private List<SupplementalData> supplementalData;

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
        public R5 setSubtitle(String subtitle) {
            super.setSubtitle(subtitle);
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
        public R5 setSubjectCodeableConcept(CodeableConcept subjectCodeableConcept) {
            super.setSubjectCodeableConcept(subjectCodeableConcept);
            return this;
        }

        @Override
        public R5 setSubjectReference(Reference subjectReference) {
            super.setSubjectReference(subjectReference);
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
        public R5 setUsage(String usage) {
            super.setUsage(usage);
            return this;
        }

        @Override
        public R5 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R5 setApprovalDate(LocalDate approvalDate) {
            super.setApprovalDate(approvalDate);
            return this;
        }

        @Override
        public R5 setLastReviewDate(LocalDate lastReviewDate) {
            super.setLastReviewDate(lastReviewDate);
            return this;
        }

        @Override
        public R5 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Override
        public R5 setTopic(List<CodeableConcept> topic) {
            super.setTopic(topic);
            return this;
        }

        @Override
        public R5 setAuthor(List<ContactDetail> author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R5 setEditor(List<ContactDetail> editor) {
            super.setEditor(editor);
            return this;
        }

        @Override
        public R5 setReviewer(List<ContactDetail> reviewer) {
            super.setReviewer(reviewer);
            return this;
        }

        @Override
        public R5 setEndorser(List<ContactDetail> endorser) {
            super.setEndorser(endorser);
            return this;
        }

        @Override
        public R5 setLibrary(List<String> library) {
            super.setLibrary(library);
            return this;
        }

        @Override
        public R5 setDisclaimer(String disclaimer) {
            super.setDisclaimer(disclaimer);
            return this;
        }

        @Override
        public R5 setRiskAdjustment(String riskAdjustment) {
            super.setRiskAdjustment(riskAdjustment);
            return this;
        }

        @Override
        public R5 setRateAggregation(String rateAggregation) {
            super.setRateAggregation(rateAggregation);
            return this;
        }

        @Override
        public R5 setRationale(String rationale) {
            super.setRationale(rationale);
            return this;
        }

        @Override
        public R5 setClinicalRecommendationStatement(String clinicalRecommendationStatement) {
            super.setClinicalRecommendationStatement(clinicalRecommendationStatement);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Term extends BackboneElement {
            private CodeableConcept code;

            private String definition;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "linkId",
            "code",
            "description",
            "type",
            "subjectCodeableConcept",
            "subjectReference",
            "basis",
            "scoring",
            "scoringUnit",
            "rateAggregation",
            "improvementNotation",
            "library",
            "population",
            "stratifier"
        })
        public static class Group extends Measure.Group {
            private String linkId;

            private List<CodeableConcept> type;

            private CodeableConcept subjectCodeableConcept;

            private Reference subjectReference;

            private String basis;

            private CodeableConcept scoring;

            private CodeableConcept scoringUnit;

            private String rateAggregation;

            private CodeableConcept improvementNotation;

            private List<String> library;

            private List<Population> population;

            private List<Stratifier> stratifier;

            @Override
            public Group setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Group setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "linkId",
                "code",
                "description",
                "criteria",
                "groupDefinition",
                "inputPopulationId",
                "aggregateMethod"
            })
            public static class Population extends Measure.Group.Population {
                private String linkId;

                private Reference groupDefinition;

                private String inputPopulationId;

                private CodeableConcept aggregateMethod;

                @Override
                public Population setCode(CodeableConcept code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Population setDescription(String description) {
                    super.setDescription(description);
                    return this;
                }

                @Override
                public Population setCriteria(Expression criteria) {
                    super.setCriteria(criteria);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"linkId", "code", "description", "criteria", "groupDefinition", "component"})
            public static class Stratifier extends Measure.Group.Stratifier {
                private String linkId;

                private Reference groupDefinition;

                private List<Component> component;

                @Override
                public Stratifier setCode(CodeableConcept code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Stratifier setDescription(String description) {
                    super.setDescription(description);
                    return this;
                }

                @Override
                public Stratifier setCriteria(Expression criteria) {
                    super.setCriteria(criteria);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"linkId", "code", "description", "criteria", "groupDefinition"})
                public static class Component extends Measure.Group.Stratifier.Component {
                    private String linkId;

                    private Reference groupDefinition;

                    @Override
                    public Component setCode(CodeableConcept code) {
                        super.setCode(code);
                        return this;
                    }

                    @Override
                    public Component setDescription(String description) {
                        super.setDescription(description);
                        return this;
                    }

                    @Override
                    public Component setCriteria(Expression criteria) {
                        super.setCriteria(criteria);
                        return this;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"linkId", "code", "usage", "description", "criteria"})
        public static class SupplementalData extends Measure.SupplementalData {
            private String linkId;

            @Override
            public SupplementalData setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public SupplementalData setUsage(List<CodeableConcept> usage) {
                super.setUsage(usage);
                return this;
            }

            @Override
            public SupplementalData setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public SupplementalData setCriteria(Expression criteria) {
                super.setCriteria(criteria);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Measure", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "versionAlgorithmString",
        "versionAlgorithmCoding",
        "name",
        "title",
        "subtitle",
        "status",
        "experimental",
        "subjectCodeableConcept",
        "subjectReference",
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "purpose",
        "usage",
        "copyright",
        "copyrightLabel",
        "approvalDate",
        "lastReviewDate",
        "effectivePeriod",
        "reportingFrequency",
        "topic",
        "author",
        "editor",
        "reviewer",
        "endorser",
        "relatedArtifact",
        "library",
        "disclaimer",
        "riskAdjustment",
        "rateAggregation",
        "rationale",
        "clinicalRecommendationStatement",
        "term",
        "group",
        "supplementalData"
    })
    public static class R6 extends Measure {
        private String versionAlgorithmString;

        private Coding versionAlgorithmCoding;

        private String copyrightLabel;

        private Quantity reportingFrequency;

        private List<RelatedArtifact> relatedArtifact;

        private List<Term> term;

        private List<Group> group;

        private List<SupplementalData> supplementalData;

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
        public R6 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R6 setSubtitle(String subtitle) {
            super.setSubtitle(subtitle);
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
        public R6 setSubjectCodeableConcept(CodeableConcept subjectCodeableConcept) {
            super.setSubjectCodeableConcept(subjectCodeableConcept);
            return this;
        }

        @Override
        public R6 setSubjectReference(Reference subjectReference) {
            super.setSubjectReference(subjectReference);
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
        public R6 setUsage(String usage) {
            super.setUsage(usage);
            return this;
        }

        @Override
        public R6 setCopyright(String copyright) {
            super.setCopyright(copyright);
            return this;
        }

        @Override
        public R6 setApprovalDate(LocalDate approvalDate) {
            super.setApprovalDate(approvalDate);
            return this;
        }

        @Override
        public R6 setLastReviewDate(LocalDate lastReviewDate) {
            super.setLastReviewDate(lastReviewDate);
            return this;
        }

        @Override
        public R6 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Override
        public R6 setTopic(List<CodeableConcept> topic) {
            super.setTopic(topic);
            return this;
        }

        @Override
        public R6 setAuthor(List<ContactDetail> author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R6 setEditor(List<ContactDetail> editor) {
            super.setEditor(editor);
            return this;
        }

        @Override
        public R6 setReviewer(List<ContactDetail> reviewer) {
            super.setReviewer(reviewer);
            return this;
        }

        @Override
        public R6 setEndorser(List<ContactDetail> endorser) {
            super.setEndorser(endorser);
            return this;
        }

        @Override
        public R6 setLibrary(List<String> library) {
            super.setLibrary(library);
            return this;
        }

        @Override
        public R6 setDisclaimer(String disclaimer) {
            super.setDisclaimer(disclaimer);
            return this;
        }

        @Override
        public R6 setRiskAdjustment(String riskAdjustment) {
            super.setRiskAdjustment(riskAdjustment);
            return this;
        }

        @Override
        public R6 setRateAggregation(String rateAggregation) {
            super.setRateAggregation(rateAggregation);
            return this;
        }

        @Override
        public R6 setRationale(String rationale) {
            super.setRationale(rationale);
            return this;
        }

        @Override
        public R6 setClinicalRecommendationStatement(String clinicalRecommendationStatement) {
            super.setClinicalRecommendationStatement(clinicalRecommendationStatement);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Term extends BackboneElement {
            private CodeableConcept code;

            private String definition;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({
            "linkId",
            "title",
            "code",
            "description",
            "type",
            "subjectCodeableConcept",
            "subjectReference",
            "basis",
            "basisRequirement",
            "scoring",
            "scoringUnit",
            "scoringPrecision",
            "compositeScoring",
            "component",
            "rateAggregation",
            "improvementNotation",
            "improvementNotationGuidance",
            "library",
            "population",
            "stratifier"
        })
        public static class Group extends Measure.Group {
            private String linkId;

            private String title;

            private List<CodeableConcept> type;

            private CodeableConcept subjectCodeableConcept;

            private Reference subjectReference;

            private String basis;

            private List<DataRequirement> basisRequirement;

            private CodeableConcept scoring;

            private CodeableConcept scoringUnit;

            private Integer scoringPrecision;

            private CodeableConcept compositeScoring;

            private List<Component> component;

            private String rateAggregation;

            private CodeableConcept improvementNotation;

            private String improvementNotationGuidance;

            private List<String> library;

            private List<Population> population;

            private List<Stratifier> stratifier;

            @Override
            public Group setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Group setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Component extends BackboneElement {
                private String measure;

                private String groupId;

                private BigDecimal weight;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({
                "linkId",
                "title",
                "code",
                "description",
                "criteria",
                "groupDefinition",
                "inputPopulationId",
                "aggregateMethod"
            })
            public static class Population extends Measure.Group.Population {
                private String linkId;

                private String title;

                private Reference groupDefinition;

                private String inputPopulationId;

                private CodeableConcept aggregateMethod;

                @Override
                public Population setCode(CodeableConcept code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Population setDescription(String description) {
                    super.setDescription(description);
                    return this;
                }

                @Override
                public Population setCriteria(Expression criteria) {
                    super.setCriteria(criteria);
                    return this;
                }
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            @ElementOrder({"linkId", "title", "code", "description", "criteria", "groupDefinition", "component"})
            public static class Stratifier extends Measure.Group.Stratifier {
                private String linkId;

                private String title;

                private Reference groupDefinition;

                private List<Component> component;

                @Override
                public Stratifier setCode(CodeableConcept code) {
                    super.setCode(code);
                    return this;
                }

                @Override
                public Stratifier setDescription(String description) {
                    super.setDescription(description);
                    return this;
                }

                @Override
                public Stratifier setCriteria(Expression criteria) {
                    super.setCriteria(criteria);
                    return this;
                }

                @Getter
                @Setter
                @Accessors(chain = true)
                @ElementOrder({"linkId", "code", "description", "criteria", "groupDefinition", "valueSet", "unit"})
                public static class Component extends Measure.Group.Stratifier.Component {
                    private String linkId;

                    private Reference groupDefinition;

                    private String valueSet;

                    private String unit;

                    @Override
                    public Component setCode(CodeableConcept code) {
                        super.setCode(code);
                        return this;
                    }

                    @Override
                    public Component setDescription(String description) {
                        super.setDescription(description);
                        return this;
                    }

                    @Override
                    public Component setCriteria(Expression criteria) {
                        super.setCriteria(criteria);
                        return this;
                    }
                }
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"linkId", "code", "usage", "description", "criteria", "valueSet", "unit"})
        public static class SupplementalData extends Measure.SupplementalData {
            private String linkId;

            private String valueSet;

            private String unit;

            @Override
            public SupplementalData setCode(CodeableConcept code) {
                super.setCode(code);
                return this;
            }

            @Override
            public SupplementalData setUsage(List<CodeableConcept> usage) {
                super.setUsage(usage);
                return this;
            }

            @Override
            public SupplementalData setDescription(String description) {
                super.setDescription(description);
                return this;
            }

            @Override
            public SupplementalData setCriteria(Expression criteria) {
                super.setCriteria(criteria);
                return this;
            }
        }
    }
}
