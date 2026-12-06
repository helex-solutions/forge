package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ClinicalImpression")
public abstract class ClinicalImpression extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private CodeableConcept statusReason;

    private String description;

    private Reference subject;

    private Reference encounter;

    private OffsetDateTime effectiveDateTime;

    private Period effectivePeriod;

    private OffsetDateTime date;

    private Reference previous;

    private List<Reference> problem;

    private List<String> protocol;

    private String summary;

    private List<CodeableConcept> prognosisCodeableConcept;

    private List<Reference> prognosisReference;

    private List<Reference> supportingInfo;

    private List<Annotation> note;

    public abstract List<? extends Finding> getFinding();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Finding extends BackboneElement {
        private String basis;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ClinicalImpression", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "statusReason",
        "code",
        "description",
        "subject",
        "encounter",
        "effectiveDateTime",
        "effectivePeriod",
        "date",
        "assessor",
        "previous",
        "problem",
        "investigation",
        "protocol",
        "summary",
        "finding",
        "prognosisCodeableConcept",
        "prognosisReference",
        "supportingInfo",
        "note"
    })
    public static class R4 extends ClinicalImpression {
        private CodeableConcept code;

        private Reference assessor;

        private List<Investigation> investigation;

        private List<Finding> finding;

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
        public R4 setStatusReason(CodeableConcept statusReason) {
            super.setStatusReason(statusReason);
            return this;
        }

        @Override
        public R4 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R4 setEffectiveDateTime(OffsetDateTime effectiveDateTime) {
            super.setEffectiveDateTime(effectiveDateTime);
            return this;
        }

        @Override
        public R4 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Override
        public R4 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R4 setPrevious(Reference previous) {
            super.setPrevious(previous);
            return this;
        }

        @Override
        public R4 setProblem(List<Reference> problem) {
            super.setProblem(problem);
            return this;
        }

        @Override
        public R4 setProtocol(List<String> protocol) {
            super.setProtocol(protocol);
            return this;
        }

        @Override
        public R4 setSummary(String summary) {
            super.setSummary(summary);
            return this;
        }

        @Override
        public R4 setPrognosisCodeableConcept(List<CodeableConcept> prognosisCodeableConcept) {
            super.setPrognosisCodeableConcept(prognosisCodeableConcept);
            return this;
        }

        @Override
        public R4 setPrognosisReference(List<Reference> prognosisReference) {
            super.setPrognosisReference(prognosisReference);
            return this;
        }

        @Override
        public R4 setSupportingInfo(List<Reference> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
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
        public static class Investigation extends BackboneElement {
            private CodeableConcept code;

            private List<Reference> item;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"itemCodeableConcept", "itemReference", "basis"})
        public static class Finding extends ClinicalImpression.Finding {
            private CodeableConcept itemCodeableConcept;

            private Reference itemReference;

            @Override
            public Finding setBasis(String basis) {
                super.setBasis(basis);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ClinicalImpression", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "statusReason",
        "description",
        "subject",
        "encounter",
        "effectiveDateTime",
        "effectivePeriod",
        "date",
        "performer",
        "previous",
        "problem",
        "changePattern",
        "protocol",
        "summary",
        "finding",
        "prognosisCodeableConcept",
        "prognosisReference",
        "supportingInfo",
        "note"
    })
    public static class R5 extends ClinicalImpression {
        private Reference performer;

        private CodeableConcept changePattern;

        private List<Finding> finding;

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
        public R5 setStatusReason(CodeableConcept statusReason) {
            super.setStatusReason(statusReason);
            return this;
        }

        @Override
        public R5 setDescription(String description) {
            super.setDescription(description);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setEncounter(Reference encounter) {
            super.setEncounter(encounter);
            return this;
        }

        @Override
        public R5 setEffectiveDateTime(OffsetDateTime effectiveDateTime) {
            super.setEffectiveDateTime(effectiveDateTime);
            return this;
        }

        @Override
        public R5 setEffectivePeriod(Period effectivePeriod) {
            super.setEffectivePeriod(effectivePeriod);
            return this;
        }

        @Override
        public R5 setDate(OffsetDateTime date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R5 setPrevious(Reference previous) {
            super.setPrevious(previous);
            return this;
        }

        @Override
        public R5 setProblem(List<Reference> problem) {
            super.setProblem(problem);
            return this;
        }

        @Override
        public R5 setProtocol(List<String> protocol) {
            super.setProtocol(protocol);
            return this;
        }

        @Override
        public R5 setSummary(String summary) {
            super.setSummary(summary);
            return this;
        }

        @Override
        public R5 setPrognosisCodeableConcept(List<CodeableConcept> prognosisCodeableConcept) {
            super.setPrognosisCodeableConcept(prognosisCodeableConcept);
            return this;
        }

        @Override
        public R5 setPrognosisReference(List<Reference> prognosisReference) {
            super.setPrognosisReference(prognosisReference);
            return this;
        }

        @Override
        public R5 setSupportingInfo(List<Reference> supportingInfo) {
            super.setSupportingInfo(supportingInfo);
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
        @ElementOrder({"item", "basis"})
        public static class Finding extends ClinicalImpression.Finding {
            private CodeableReference item;

            @Override
            public Finding setBasis(String basis) {
                super.setBasis(basis);
                return this;
            }
        }
    }
}
