package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.ContactDetail;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.RelatedArtifact;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ResearchStudy")
public abstract class ResearchStudy extends DomainResource {
    private List<Identifier> identifier;

    private String title;

    private List<Reference> protocol;

    private List<Reference> partOf;

    private String status;

    private CodeableConcept phase;

    private List<CodeableConcept> condition;

    private List<CodeableConcept> keyword;

    private String description;

    private Period period;

    private List<Reference> site;

    private List<Annotation> note;

    public abstract List<? extends Objective> getObjective();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Objective extends BackboneElement {
        private String name;

        private CodeableConcept type;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ResearchStudy", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "title",
        "protocol",
        "partOf",
        "status",
        "primaryPurposeType",
        "phase",
        "category",
        "focus",
        "condition",
        "contact",
        "relatedArtifact",
        "keyword",
        "location",
        "description",
        "enrollment",
        "period",
        "sponsor",
        "principalInvestigator",
        "site",
        "reasonStopped",
        "note",
        "arm",
        "objective"
    })
    public static class R4 extends ResearchStudy {
        private CodeableConcept primaryPurposeType;

        private List<CodeableConcept> category;

        private List<CodeableConcept> focus;

        private List<ContactDetail> contact;

        private List<RelatedArtifact.R4> relatedArtifact;

        private List<CodeableConcept> location;

        private List<Reference> enrollment;

        private Reference sponsor;

        private Reference principalInvestigator;

        private CodeableConcept reasonStopped;

        private List<Arm> arm;

        private List<Objective> objective;

        @Override
        public R4 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R4 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R4 setProtocol(List<Reference> protocol) {
            super.setProtocol(protocol);
            return this;
        }

        @Override
        public R4 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R4 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R4 setPhase(CodeableConcept phase) {
            super.setPhase(phase);
            return this;
        }

        @Override
        public R4 setCondition(List<CodeableConcept> condition) {
            super.setCondition(condition);
            return this;
        }

        @Override
        public R4 setKeyword(List<CodeableConcept> keyword) {
            super.setKeyword(keyword);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R4 setSite(List<Reference> site) {
            super.setSite(site);
            return this;
        }

        @Override
        public R4 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Arm extends BackboneElement {
            private String name;

            private CodeableConcept type;

            private String description;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "type"})
        public static class Objective extends ResearchStudy.Objective {
            @Override
            public Objective setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Objective setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ResearchStudy", fhirVersion = "5.0.0")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "name",
        "title",
        "label",
        "protocol",
        "partOf",
        "relatedArtifact",
        "date",
        "status",
        "primaryPurposeType",
        "phase",
        "studyDesign",
        "focus",
        "condition",
        "keyword",
        "region",
        "descriptionSummary",
        "description",
        "period",
        "site",
        "note",
        "classifier",
        "associatedParty",
        "progressStatus",
        "whyStopped",
        "recruitment",
        "comparisonGroup",
        "objective",
        "outcomeMeasure",
        "result"
    })
    public static class R5 extends ResearchStudy {
        private String url;

        private String version;

        private String name;

        private List<Label> label;

        private List<RelatedArtifact> relatedArtifact;

        private OffsetDateTime date;

        private CodeableConcept primaryPurposeType;

        private List<CodeableConcept> studyDesign;

        private List<CodeableReference> focus;

        private List<CodeableConcept> region;

        private String descriptionSummary;

        private List<CodeableConcept> classifier;

        private List<AssociatedParty> associatedParty;

        private List<ProgressStatus> progressStatus;

        private CodeableConcept whyStopped;

        private Recruitment recruitment;

        private List<ComparisonGroup> comparisonGroup;

        private List<Objective> objective;

        private List<OutcomeMeasure> outcomeMeasure;

        private List<Reference> result;

        @Override
        public R5 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R5 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R5 setProtocol(List<Reference> protocol) {
            super.setProtocol(protocol);
            return this;
        }

        @Override
        public R5 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setPhase(CodeableConcept phase) {
            super.setPhase(phase);
            return this;
        }

        @Override
        public R5 setCondition(List<CodeableConcept> condition) {
            super.setCondition(condition);
            return this;
        }

        @Override
        public R5 setKeyword(List<CodeableConcept> keyword) {
            super.setKeyword(keyword);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R5 setSite(List<Reference> site) {
            super.setSite(site);
            return this;
        }

        @Override
        public R5 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Label extends BackboneElement {
            private CodeableConcept type;

            private String value;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class AssociatedParty extends BackboneElement {
            private String name;

            private CodeableConcept role;

            private List<Period> period;

            private List<CodeableConcept> classifier;

            private Reference party;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ProgressStatus extends BackboneElement {
            private CodeableConcept state;

            private Boolean actual;

            private Period period;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Recruitment extends BackboneElement {
            private Integer targetNumber;

            private Integer actualNumber;

            private Reference eligibility;

            private Reference actualGroup;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ComparisonGroup extends BackboneElement {
            private String linkId;

            private String name;

            private CodeableConcept type;

            private String description;

            private List<Reference> intendedExposure;

            private Reference observedGroup;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "type", "description"})
        public static class Objective extends ResearchStudy.Objective {
            private String description;

            @Override
            public Objective setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Objective setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class OutcomeMeasure extends BackboneElement {
            private String name;

            private List<CodeableConcept> type;

            private String description;

            private Reference reference;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ResearchStudy", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "url",
        "identifier",
        "version",
        "name",
        "title",
        "label",
        "protocol",
        "partOf",
        "citeAs",
        "relatesTo",
        "date",
        "status",
        "purposeType",
        "phase",
        "studyDesign",
        "focus",
        "condition",
        "keyword",
        "region",
        "descriptionSummary",
        "description",
        "period",
        "site",
        "note",
        "classifier",
        "associatedParty",
        "progressStatus",
        "whyStopped",
        "recruitment",
        "comparisonGroup",
        "objective",
        "result"
    })
    public static class R6 extends ResearchStudy {
        private String url;

        private String version;

        private String name;

        private List<Label> label;

        private String citeAs;

        private List<RelatesTo> relatesTo;

        private OffsetDateTime date;

        private List<CodeableConcept> purposeType;

        private List<CodeableConcept> studyDesign;

        private List<CodeableReference> focus;

        private List<CodeableConcept> region;

        private String descriptionSummary;

        private List<CodeableConcept> classifier;

        private List<AssociatedParty> associatedParty;

        private List<ProgressStatus> progressStatus;

        private CodeableConcept whyStopped;

        private Recruitment recruitment;

        private List<ComparisonGroup> comparisonGroup;

        private List<Objective> objective;

        private List<Reference> result;

        @Override
        public R6 setIdentifier(List<Identifier> identifier) {
            super.setIdentifier(identifier);
            return this;
        }

        @Override
        public R6 setTitle(String title) {
            super.setTitle(title);
            return this;
        }

        @Override
        public R6 setProtocol(List<Reference> protocol) {
            super.setProtocol(protocol);
            return this;
        }

        @Override
        public R6 setPartOf(List<Reference> partOf) {
            super.setPartOf(partOf);
            return this;
        }

        @Override
        public R6 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R6 setPhase(CodeableConcept phase) {
            super.setPhase(phase);
            return this;
        }

        @Override
        public R6 setCondition(List<CodeableConcept> condition) {
            super.setCondition(condition);
            return this;
        }

        @Override
        public R6 setKeyword(List<CodeableConcept> keyword) {
            super.setKeyword(keyword);
            return this;
        }

        @Override
        public R6 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R6 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R6 setSite(List<Reference> site) {
            super.setSite(site);
            return this;
        }

        @Override
        public R6 setNote(List<Annotation> note) {
            super.setNote(note);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Label extends BackboneElement {
            private CodeableConcept type;

            private String value;

            private String language;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class RelatesTo extends BackboneElement {
            private CodeableConcept type;

            private String targetUri;

            private Attachment targetAttachment;

            private String targetCanonical;

            private Reference targetReference;

            private String targetMarkdown;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class AssociatedParty extends BackboneElement {
            private String name;

            private CodeableConcept role;

            private List<Period> period;

            private List<CodeableConcept> classifier;

            private Reference party;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ProgressStatus extends BackboneElement {
            private CodeableConcept state;

            private Boolean actual;

            private Period period;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Recruitment extends BackboneElement {
            private Integer targetNumber;

            private Integer actualNumber;

            private Reference eligibility;

            private Reference actualGroup;

            private String description;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class ComparisonGroup extends BackboneElement {
            private Integer targetNumber;

            private Integer actualNumber;

            private Reference eligibility;

            private Reference observedGroup;

            private String name;

            private String description;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"name", "type", "description", "outcomeMeasure"})
        public static class Objective extends ResearchStudy.Objective {
            private String description;

            private List<OutcomeMeasure> outcomeMeasure;

            @Override
            public Objective setName(String name) {
                super.setName(name);
                return this;
            }

            @Override
            public Objective setType(CodeableConcept type) {
                super.setType(type);
                return this;
            }

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class OutcomeMeasure extends BackboneElement {
                private String name;

                private CodeableConcept type;

                private String description;

                private Reference endpoint;

                private Reference population;

                private Reference intervention;

                private Reference comparator;

                private CodeableConcept summaryMeasure;

                private Reference endpointAnalysisPlan;

                private List<EventHandling> eventHandling;

                @Getter
                @Setter
                @Accessors(chain = true)
                public static class EventHandling extends BackboneElement {
                    private CodeableConcept event;

                    private CodeableConcept group;

                    private CodeableConcept handling;

                    private String description;
                }
            }
        }
    }
}
