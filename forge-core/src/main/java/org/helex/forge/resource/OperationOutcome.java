package org.helex.forge.resource;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.BackboneElement;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.util.Lists;
import org.helex.forge.validation.ElementOrder;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR OperationOutcome — the errors, warnings and information messages that result from a system
 * action.
 *
 * <p>Hand-written in FHIR <b>R5</b> shape, so {@link Issue} is typed: a caller reads {@code
 * severity}, {@code code} and the coded {@code details} of an answer instead of losing them to an
 * untyped {@code BackboneElement}.
 *
 * <p>See https://hl7.org/fhir/R5/operationoutcome.html.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/OperationOutcome")
public abstract class OperationOutcome extends DomainResource {

    /** 1..*. */
    public abstract List<? extends Issue> getIssue();

    /** {@code OperationOutcome.issue} — a single issue associated with the action. */
    @Getter
    @Setter
    @Accessors(chain = true)
    public abstract static class Issue extends BackboneElement {

        /** fatal | error | warning | information | success (1..1). */
        private String severity;

        /** Error or warning code from the {@code issue-type} value set (1..1). */
        private String code;

        /** Additional details about the error — often the sender's own coded error. */
        private CodeableConcept details;

        /** Additional diagnostic information about the issue. */
        private String diagnostics;

        /** FHIRPath of the element(s) related to the issue. */
        private List<String> expression;

        public Issue addExpression(String e) {
            this.expression = Lists.add(this.expression, e);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/OperationOutcome", fhirVersion = "4.0.1")
    @ElementOrder({"issue"})
    public static class R4 extends OperationOutcome {
        private List<Issue> issue;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"severity", "code", "details", "diagnostics", "location", "expression"})
        public static class Issue extends OperationOutcome.Issue {
            private List<String> location;

            @Override
            public Issue setSeverity(String severity) {
                super.setSeverity(severity);
                return this;
            }

            @Override
            public Issue setCode(String code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Issue setDetails(CodeableConcept details) {
                super.setDetails(details);
                return this;
            }

            @Override
            public Issue setDiagnostics(String diagnostics) {
                super.setDiagnostics(diagnostics);
                return this;
            }

            @Override
            public Issue setExpression(List<String> expression) {
                super.setExpression(expression);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Issue addExpression(String e) {
                super.addExpression(e);
                return this;
            }
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/OperationOutcome", fhirVersion = "5.0.0")
    @ElementOrder({"issue"})
    public static class R5 extends OperationOutcome {

        /** 1..*. */
        private List<Issue> issue;

        /** {@code OperationOutcome.issue} — a single issue associated with the action. */
        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"severity", "code", "details", "diagnostics", "location", "expression"})
        public static class Issue extends OperationOutcome.Issue {

            /** Deprecated in FHIR: path of the element(s) related to the issue. */
            private List<String> location;

            @Override
            public Issue setSeverity(String severity) {
                super.setSeverity(severity);
                return this;
            }

            @Override
            public Issue setCode(String code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Issue setDetails(CodeableConcept details) {
                super.setDetails(details);
                return this;
            }

            @Override
            public Issue setDiagnostics(String diagnostics) {
                super.setDiagnostics(diagnostics);
                return this;
            }

            @Override
            public Issue setExpression(List<String> expression) {
                super.setExpression(expression);
                return this;
            }

            public Issue addLocation(String l) {
                this.location = Lists.add(this.location, l);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Issue addExpression(String e) {
                super.addExpression(e);
                return this;
            }
        }

        public R5 addIssue(Issue i) {
            this.issue = Lists.add(this.issue, i);
            return this;
        }
    }

    @Getter
    @Setter
    @Accessors(chain = true)
    @TypeForged(url = "http://hl7.org/fhir/StructureDefinition/OperationOutcome", fhirVersion = "6.0.0-snapshot1")
    @ElementOrder({"issue"})
    public static class R6 extends OperationOutcome {
        private List<Issue> issue;

        @Getter
        @Setter
        @Accessors(chain = true)
        @ElementOrder({"severity", "code", "details", "diagnostics", "expression"})
        public static class Issue extends OperationOutcome.Issue {

            @Override
            public Issue setSeverity(String severity) {
                super.setSeverity(severity);
                return this;
            }

            @Override
            public Issue setCode(String code) {
                super.setCode(code);
                return this;
            }

            @Override
            public Issue setDetails(CodeableConcept details) {
                super.setDetails(details);
                return this;
            }

            @Override
            public Issue setDiagnostics(String diagnostics) {
                super.setDiagnostics(diagnostics);
                return this;
            }

            @Override
            public Issue setExpression(List<String> expression) {
                super.setExpression(expression);
                return this;
            }

            @Override // re-declared from the abstract class, returning this release's class
            public Issue addExpression(String e) {
                super.addExpression(e);
                return this;
            }
        }
    }
}
