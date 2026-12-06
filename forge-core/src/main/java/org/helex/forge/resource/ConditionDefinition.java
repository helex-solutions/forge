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
import org.helex.forge.datatype.Quantity;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.UsageContext;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ConditionDefinition")
public abstract class ConditionDefinition extends DomainResource {
    private String url;

    private List<Identifier> identifier;

    private String version;

    private String versionAlgorithmString;

    private Coding versionAlgorithmCoding;

    private String name;

    private String title;

    private String subtitle;

    private String status;

    private Boolean experimental;

    private OffsetDateTime date;

    private String publisher;

    private List<ContactDetail> contact;

    private String description;

    private List<UsageContext> useContext;

    private List<CodeableConcept> jurisdiction;

    private CodeableConcept code;

    private CodeableConcept severity;

    private CodeableConcept bodySite;

    private CodeableConcept stage;

    private Boolean hasSeverity;

    private Boolean hasBodySite;

    private Boolean hasStage;

    private List<String> definition;

    private List<Observation> observation;

    private List<Medication> medication;

    private List<Precondition> precondition;

    private List<Reference> team;

    private List<Questionnaire> questionnaire;

    private List<Plan> plan;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Observation extends BackboneElement {
        private CodeableConcept category;

        private CodeableConcept code;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Medication extends BackboneElement {
        private CodeableConcept category;

        private CodeableConcept code;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Precondition extends BackboneElement {
        private String type;

        private CodeableConcept code;

        private CodeableConcept valueCodeableConcept;

        private Quantity valueQuantity;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Questionnaire extends BackboneElement {
        private String purpose;

        private Reference reference;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Plan extends BackboneElement {
        private CodeableConcept role;

        private Reference reference;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ConditionDefinition", fhirVersion = "5.0.0")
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
        "date",
        "publisher",
        "contact",
        "description",
        "useContext",
        "jurisdiction",
        "code",
        "severity",
        "bodySite",
        "stage",
        "hasSeverity",
        "hasBodySite",
        "hasStage",
        "definition",
        "observation",
        "medication",
        "precondition",
        "team",
        "questionnaire",
        "plan"
    })
    public static class R5 extends ConditionDefinition {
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
        public R5 setVersionAlgorithmString(String versionAlgorithmString) {
            super.setVersionAlgorithmString(versionAlgorithmString);
            return this;
        }

        @Override
        public R5 setVersionAlgorithmCoding(Coding versionAlgorithmCoding) {
            super.setVersionAlgorithmCoding(versionAlgorithmCoding);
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
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setSeverity(CodeableConcept severity) {
            super.setSeverity(severity);
            return this;
        }

        @Override
        public R5 setBodySite(CodeableConcept bodySite) {
            super.setBodySite(bodySite);
            return this;
        }

        @Override
        public R5 setStage(CodeableConcept stage) {
            super.setStage(stage);
            return this;
        }

        @Override
        public R5 setHasSeverity(Boolean hasSeverity) {
            super.setHasSeverity(hasSeverity);
            return this;
        }

        @Override
        public R5 setHasBodySite(Boolean hasBodySite) {
            super.setHasBodySite(hasBodySite);
            return this;
        }

        @Override
        public R5 setHasStage(Boolean hasStage) {
            super.setHasStage(hasStage);
            return this;
        }

        @Override
        public R5 setDefinition(List<String> definition) {
            super.setDefinition(definition);
            return this;
        }

        @Override
        public R5 setObservation(List<Observation> observation) {
            super.setObservation(observation);
            return this;
        }

        @Override
        public R5 setMedication(List<Medication> medication) {
            super.setMedication(medication);
            return this;
        }

        @Override
        public R5 setPrecondition(List<Precondition> precondition) {
            super.setPrecondition(precondition);
            return this;
        }

        @Override
        public R5 setTeam(List<Reference> team) {
            super.setTeam(team);
            return this;
        }

        @Override
        public R5 setQuestionnaire(List<Questionnaire> questionnaire) {
            super.setQuestionnaire(questionnaire);
            return this;
        }

        @Override
        public R5 setPlan(List<Plan> plan) {
            super.setPlan(plan);
            return this;
        }
    }
}
