package org.helex.forge.resource;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Expression;
import org.helex.forge.datatype.Period;
import org.helex.forge.datatype.Reference;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Permission (R5) — describes a set of rules about the access and use of resources,
 * used for ACL decisions in HelexEMR.
 *
 * <p>See https://hl7.org/fhir/permission.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Permission")
public abstract class Permission extends DomainResource {

    private String status; // active | entered-in-error | draft | rejected
    private Reference asserter;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private List<OffsetDateTime> date;

    private Period validity;
    private Justification justification;
    private String combining; // deny-overrides | permit-overrides | ordered-deny-overrides | …
    private List<Rule> rule;

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Justification extends BackboneElement {
        private List<CodeableConcept> basis;
        private List<Reference> evidence;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Rule extends BackboneElement {
        private String type; // deny | permit
        private List<RuleData> data;
        private List<Activity> activity;
        private List<CodeableConcept> limit;

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Data extends BackboneElement {
            private List<Resource> resource;

            private List<Coding> security;

            private List<Period> period;

            private Expression expression;

            @Getter
            @Setter
            @Accessors(chain = true)
            public static class Resource extends BackboneElement {
                private String meaning;

                private Reference reference;
            }
        }

        @Getter
        @Setter
        @Accessors(chain = true)
        public static class Activity extends BackboneElement {
            private List<Reference> actor;

            private List<CodeableConcept> action;

            private List<CodeableConcept> purpose;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class RuleData extends BackboneElement {
        private List<Resource> resource;
        private List<Coding> security;
        private List<Period> period;
        private Expression expression;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Activity extends BackboneElement {
        private List<Reference> actor;
        private List<CodeableConcept> action;
        private List<CodeableConcept> purpose;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Resource extends BackboneElement {
        private String meaning; // instance | related | dependents | authoredby
        private Reference reference;
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Permission", fhirVersion = "5.0.0")
    @ElementOrder({"status", "asserter", "date", "validity", "justification", "combining", "rule"})
    public static class R5 extends Permission {

        @Override
        public R5 setStatus(String status) {
            super.setStatus(status);
            return this;
        }

        @Override
        public R5 setAsserter(Reference asserter) {
            super.setAsserter(asserter);
            return this;
        }

        @Override
        public R5 setDate(List<OffsetDateTime> date) {
            super.setDate(date);
            return this;
        }

        @Override
        public R5 setValidity(Period validity) {
            super.setValidity(validity);
            return this;
        }

        @Override
        public R5 setJustification(Justification justification) {
            super.setJustification(justification);
            return this;
        }

        @Override
        public R5 setCombining(String combining) {
            super.setCombining(combining);
            return this;
        }

        @Override
        public R5 setRule(List<Rule> rule) {
            super.setRule(rule);
            return this;
        }
    }
}
