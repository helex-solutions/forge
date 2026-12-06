package org.helex.forge.resource;

import org.helex.forge.datatype.Duration;
import org.helex.forge.datatype.Expression;

/**
 * Idiomatic factory helpers for the {@link PlanDefinition.Action} tree — the three shapes a
 * CPG guideline projection emits over and over.
 *
 * <ul>
 *   <li>{@link #recommendation} — one guideline-level action per recommendation: {@code id},
 *       {@code title}, {@code definitionCanonical} pointing at the recommendation's own
 *       {@code PlanDefinition} (or an {@code ActivityDefinition}).
 *   <li>{@link #applicability} — a {@code condition[kind=applicability]} carrying a CQL /
 *       FHIRPath expression.
 *   <li>{@link #relatedAction} — ordering between two actions by {@code action.id}
 *       ({@code before}, {@code after-end}, …), optionally offset by a {@link Duration}.
 * </ul>
 *
 * <p>Returned elements are ready to drop into {@code PlanDefinition.action} /
 * {@code Action.condition} / {@code Action.relatedAction}; callers chain further setters.
 */
public final class PlanDefinitionActions {

    public static final String KIND_APPLICABILITY = "applicability";
    public static final String KIND_START = "start";
    public static final String KIND_STOP = "stop";

    public static final String LANGUAGE_CQL = "text/cql";
    public static final String LANGUAGE_CQL_IDENTIFIER = "text/cql-identifier";
    public static final String LANGUAGE_CQL_EXPRESSION = "text/cql-expression";
    public static final String LANGUAGE_FHIRPATH = "text/fhirpath";

    private PlanDefinitionActions() {}

    /**
     * A recommendation action. {@code id} is what other actions' {@code relatedAction.targetId}
     * point at (pld-4), so it must be unique within the plan.
     */
    public static PlanDefinition.R5.Action recommendation(String id, String title, String definitionCanonical) {
        PlanDefinition.R5.Action a =
                new PlanDefinition.R5.Action().setTitle(title).setDefinitionCanonical(definitionCanonical);
        a.setId(id);
        return a;
    }

    public static PlanDefinition.R5.Action recommendation(String id, String title) {
        return recommendation(id, title, null);
    }

    /** {@code condition[kind=applicability]} over a ready-made {@link Expression}. */
    public static PlanDefinition.Action.Condition applicability(Expression expression) {
        return new PlanDefinition.Action.Condition().setKind(KIND_APPLICABILITY).setExpression(expression);
    }

    /** {@code condition[kind=applicability]} over an inline expression in {@code language}. */
    public static PlanDefinition.Action.Condition applicability(String language, String expression) {
        return applicability(new Expression().setLanguage(language).setExpression(expression));
    }

    /** {@code condition[kind=applicability]} in {@code text/cql}. */
    public static PlanDefinition.Action.Condition applicabilityCql(String expression) {
        return applicability(LANGUAGE_CQL, expression);
    }

    /** {@code condition[kind=applicability]} in {@code text/fhirpath}. */
    public static PlanDefinition.Action.Condition applicabilityFhirPath(String expression) {
        return applicability(LANGUAGE_FHIRPATH, expression);
    }

    /** A related action: this action is {@code relationship} the action with {@code targetId}. */
    public static PlanDefinition.R5.Action.RelatedAction relatedAction(String targetId, String relationship) {
        return new PlanDefinition.R5.Action.RelatedAction()
                .setTargetId(targetId)
                .setRelationship(relationship);
    }

    public static PlanDefinition.R5.Action.RelatedAction relatedAction(
            String targetId, String relationship, Duration offset) {
        return relatedAction(targetId, relationship).setOffsetDuration(offset);
    }
}
