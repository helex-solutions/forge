package org.helex.forge.resource;

import java.time.OffsetDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ResearchSubject")
public abstract class ResearchSubject extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private Period period;

    private Reference study;

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ResearchSubject", fhirVersion = "4.0.1")
    @ElementOrder({"identifier", "status", "period", "study", "individual", "assignedArm", "actualArm", "consent"})
    public static class R4 extends ResearchSubject {
        private Reference individual;

        private String assignedArm;

        private String actualArm;

        private Reference consent;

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
        public R4 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R4 setStudy(Reference study) {
            super.setStudy(study);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ResearchSubject", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "progress",
        "period",
        "study",
        "subject",
        "assignedComparisonGroup",
        "actualComparisonGroup",
        "consent"
    })
    public static class R5 extends ResearchSubject {
        private List<Progress> progress;

        private Reference subject;

        private String assignedComparisonGroup;

        private String actualComparisonGroup;

        private List<Reference> consent;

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
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R5 setStudy(Reference study) {
            super.setStudy(study);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Progress extends BackboneElement {
            private CodeableConcept type;

            private CodeableConcept subjectState;

            private CodeableConcept milestone;

            private CodeableConcept reason;

            private OffsetDateTime startDate;

            private OffsetDateTime endDate;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/ResearchSubject", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "period",
        "study",
        "subject",
        "subjectState",
        "subjectMilestone",
        "comparisonGroup",
        "consent"
    })
    public static class R6 extends ResearchSubject {
        private Reference subject;

        private List<SubjectState> subjectState;

        private List<SubjectMilestone> subjectMilestone;

        private List<CodeableReference> comparisonGroup;

        private List<Reference> consent;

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
        public R6 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R6 setStudy(Reference study) {
            super.setStudy(study);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SubjectState extends BackboneElement {
            private CodeableConcept code;

            private OffsetDateTime startDate;

            private OffsetDateTime endDate;

            private CodeableConcept reason;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class SubjectMilestone extends BackboneElement {
            private CodeableConcept milestone;

            private OffsetDateTime date;

            private List<CodeableConcept> reason;
        }
    }
}
