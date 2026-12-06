package org.helex.forge.resource;

import java.util.List;
import javax.annotation.processing.Generated;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Annotation;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.CodeableReference;
import org.helex.forge.datatype.ContactPoint;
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
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CareTeam")
public abstract class CareTeam extends DomainResource {
    private List<Identifier> identifier;

    private String status;

    private List<CodeableConcept> category;

    private String name;

    private Reference subject;

    private Period period;

    private List<Reference> managingOrganization;

    private List<ContactPoint> telecom;

    private List<Annotation> note;

    public abstract List<? extends Participant> getParticipant();

    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Participant extends BackboneElement {
        private Reference member;

        private Reference onBehalfOf;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CareTeam", fhirVersion = "4.0.1")
    @ElementOrder({
        "identifier",
        "status",
        "category",
        "name",
        "subject",
        "encounter",
        "period",
        "participant",
        "reasonCode",
        "reasonReference",
        "managingOrganization",
        "telecom",
        "note"
    })
    public static class R4 extends CareTeam {
        private Reference encounter;

        private List<Participant> participant;

        private List<CodeableConcept> reasonCode;

        private List<Reference> reasonReference;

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
        public R4 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R4 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R4 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R4 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R4 setManagingOrganization(List<Reference> managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R4 setTelecom(List<ContactPoint> telecom) {
            super.setTelecom(telecom);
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
        @ElementOrder({"role", "member", "onBehalfOf", "period"})
        public static class Participant extends CareTeam.Participant {
            private List<CodeableConcept> role;

            private Period period;

            @Override
            public Participant setMember(Reference member) {
                super.setMember(member);
                return this;
            }

            @Override
            public Participant setOnBehalfOf(Reference onBehalfOf) {
                super.setOnBehalfOf(onBehalfOf);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CareTeam", fhirVersion = "5.0.0")
    @ElementOrder({
        "identifier",
        "status",
        "category",
        "name",
        "subject",
        "period",
        "participant",
        "reason",
        "managingOrganization",
        "telecom",
        "note"
    })
    public static class R5 extends CareTeam {
        private List<Participant> participant;

        private List<CodeableReference> reason;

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
        public R5 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R5 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R5 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R5 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R5 setManagingOrganization(List<Reference> managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R5 setTelecom(List<ContactPoint> telecom) {
            super.setTelecom(telecom);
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
        @ElementOrder({"role", "member", "onBehalfOf", "coveragePeriod", "coverageTiming"})
        public static class Participant extends CareTeam.Participant {
            private CodeableConcept role;

            private Period coveragePeriod;

            private Timing coverageTiming;

            @Override
            public Participant setMember(Reference member) {
                super.setMember(member);
                return this;
            }

            @Override
            public Participant setOnBehalfOf(Reference onBehalfOf) {
                super.setOnBehalfOf(onBehalfOf);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/CareTeam", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({
        "identifier",
        "status",
        "category",
        "name",
        "subject",
        "period",
        "participant",
        "reason",
        "managingOrganization",
        "telecom",
        "note"
    })
    public static class R6 extends CareTeam {
        private List<Participant> participant;

        private List<CodeableReference> reason;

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
        public R6 setCategory(List<CodeableConcept> category) {
            super.setCategory(category);
            return this;
        }

        @Override
        public R6 setName(String name) {
            super.setName(name);
            return this;
        }

        @Override
        public R6 setSubject(Reference subject) {
            super.setSubject(subject);
            return this;
        }

        @Override
        public R6 setPeriod(Period period) {
            super.setPeriod(period);
            return this;
        }

        @Override
        public R6 setManagingOrganization(List<Reference> managingOrganization) {
            super.setManagingOrganization(managingOrganization);
            return this;
        }

        @Override
        public R6 setTelecom(List<ContactPoint> telecom) {
            super.setTelecom(telecom);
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
        @ElementOrder({"role", "member", "onBehalfOf", "effectivePeriod", "effectiveTiming", "supportingInfo"})
        public static class Participant extends CareTeam.Participant {
            private CodeableConcept role;

            private Period effectivePeriod;

            private Timing effectiveTiming;

            private List<Reference> supportingInfo;

            @Override
            public Participant setMember(Reference member) {
                super.setMember(member);
                return this;
            }

            @Override
            public Participant setOnBehalfOf(Reference onBehalfOf) {
                super.setOnBehalfOf(onBehalfOf);
                return this;
            }
        }
    }
}
