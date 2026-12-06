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
import org.helex.forge.datatype.Identifier;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.datatype.Timing;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

@Getter
@Setter
@Accessors(chain = true)
@Generated("forge-gen")
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DetectedIssue")
public abstract class DetectedIssue extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private CodeableConcept code;

    private OffsetDateTime identifiedDateTime;

    private Period identifiedPeriod;

    private Reference author;

    private List<Reference> implicated;

    private List<Evidence> evidence;

    private String detail;

    private String reference;

    public abstract List<? extends Mitigation> getMitigation();

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Evidence extends BackboneElement {
        private List<CodeableConcept> code;

        private List<Reference> detail;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Mitigation extends BackboneElement {
        private CodeableConcept action;

        private OffsetDateTime date;

        private Reference author;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DetectedIssue", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "code",
        "severity",
        "patient",
        "identifiedDateTime",
        "identifiedPeriod",
        "author",
        "implicated",
        "evidence",
        "detail",
        "reference",
        "mitigation"
    })
    public static class R4 extends DetectedIssue {
        private String severity;

        private Reference patient;

        private List<Mitigation> mitigation;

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
        public R4 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R4 setIdentifiedDateTime(OffsetDateTime identifiedDateTime) {
            super.setIdentifiedDateTime(identifiedDateTime);
            return this;
        }

        @Override
        public R4 setIdentifiedPeriod(Period identifiedPeriod) {
            super.setIdentifiedPeriod(identifiedPeriod);
            return this;
        }

        @Override
        public R4 setAuthor(Reference author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R4 setImplicated(List<Reference> implicated) {
            super.setImplicated(implicated);
            return this;
        }

        @Override
        public R4 setEvidence(List<Evidence> evidence) {
            super.setEvidence(evidence);
            return this;
        }

        @Override
        public R4 setDetail(String detail) {
            super.setDetail(detail);
            return this;
        }

        @Override
        public R4 setReference(String reference) {
            super.setReference(reference);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"action", "date", "author"})
        public static class Mitigation extends DetectedIssue.Mitigation {
            @Override
            public Mitigation setAction(CodeableConcept action) {
                super.setAction(action);
                return this;
            }

            @Override
            public Mitigation setDate(OffsetDateTime date) {
                super.setDate(date);
                return this;
            }

            @Override
            public Mitigation setAuthor(Reference author) {
                super.setAuthor(author);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DetectedIssue", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "category",
        "code",
        "severity",
        "subject",
        "encounter",
        "identifiedDateTime",
        "identifiedPeriod",
        "author",
        "implicated",
        "evidence",
        "detail",
        "reference",
        "mitigation"
    })
    public static class R5 extends DetectedIssue {
        private List<CodeableConcept> category;

        private String severity;

        private Reference subject;

        private Reference encounter;

        private List<Mitigation> mitigation;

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
        public R5 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R5 setIdentifiedDateTime(OffsetDateTime identifiedDateTime) {
            super.setIdentifiedDateTime(identifiedDateTime);
            return this;
        }

        @Override
        public R5 setIdentifiedPeriod(Period identifiedPeriod) {
            super.setIdentifiedPeriod(identifiedPeriod);
            return this;
        }

        @Override
        public R5 setAuthor(Reference author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R5 setImplicated(List<Reference> implicated) {
            super.setImplicated(implicated);
            return this;
        }

        @Override
        public R5 setEvidence(List<Evidence> evidence) {
            super.setEvidence(evidence);
            return this;
        }

        @Override
        public R5 setDetail(String detail) {
            super.setDetail(detail);
            return this;
        }

        @Override
        public R5 setReference(String reference) {
            super.setReference(reference);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"action", "date", "author", "note"})
        public static class Mitigation extends DetectedIssue.Mitigation {
            private List<Annotation> note;

            @Override
            public Mitigation setAction(CodeableConcept action) {
                super.setAction(action);
                return this;
            }

            @Override
            public Mitigation setDate(OffsetDateTime date) {
                super.setDate(date);
                return this;
            }

            @Override
            public Mitigation setAuthor(Reference author) {
                super.setAuthor(author);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/DetectedIssue", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "category",
        "code",
        "severity",
        "subject",
        "encounter",
        "identifiedDateTime",
        "identifiedPeriod",
        "identifiedTiming",
        "author",
        "implicated",
        "evidence",
        "detail",
        "reference",
        "qualityOfEvidence",
        "expectedOnsetType",
        "medicationClass",
        "managementCode",
        "mitigation"
    })
    public static class R6 extends DetectedIssue {
        private List<CodeableConcept> category;

        private CodeableConcept severity;

        private Reference subject;

        private Reference encounter;

        private Timing identifiedTiming;

        private CodeableConcept qualityOfEvidence;

        private CodeableConcept expectedOnsetType;

        private List<CodeableConcept> medicationClass;

        private CodeableConcept managementCode;

        private List<Mitigation> mitigation;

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
        public R6 setCode(CodeableConcept code) {
            super.setCode(code);
            return this;
        }

        @Override
        public R6 setIdentifiedDateTime(OffsetDateTime identifiedDateTime) {
            super.setIdentifiedDateTime(identifiedDateTime);
            return this;
        }

        @Override
        public R6 setIdentifiedPeriod(Period identifiedPeriod) {
            super.setIdentifiedPeriod(identifiedPeriod);
            return this;
        }

        @Override
        public R6 setAuthor(Reference author) {
            super.setAuthor(author);
            return this;
        }

        @Override
        public R6 setImplicated(List<Reference> implicated) {
            super.setImplicated(implicated);
            return this;
        }

        @Override
        public R6 setEvidence(List<Evidence> evidence) {
            super.setEvidence(evidence);
            return this;
        }

        @Override
        public R6 setDetail(String detail) {
            super.setDetail(detail);
            return this;
        }

        @Override
        public R6 setReference(String reference) {
            super.setReference(reference);
            return this;
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"action", "date", "author", "note"})
        public static class Mitigation extends DetectedIssue.Mitigation {
            private List<Annotation> note;

            @Override
            public Mitigation setAction(CodeableConcept action) {
                super.setAction(action);
                return this;
            }

            @Override
            public Mitigation setDate(OffsetDateTime date) {
                super.setDate(date);
                return this;
            }

            @Override
            public Mitigation setAuthor(Reference author) {
                super.setAuthor(author);
                return this;
            }
        }
    }
}
