package org.helex.forge.resource;

import java.util.Optional;
import org.helex.forge.datatype.CodeableConcept;
import org.helex.forge.datatype.Coding;
import org.helex.forge.datatype.Reference;

/**
 * Factory helpers for {@link Evidence}.
 *
 * <p>A clinical question decomposed as PICO maps onto {@code Evidence.variableDefinition} through
 * the R5 {@code variable-role} codes: Population → {@link #population}, Intervention → {@link
 * #exposure}, Comparator → {@link #referenceExposure}, Outcome → {@link #measuredVariable}. Each
 * definition names the variable that was {@code observed} in the study and the one the
 * recommendation {@code intended}; {@link #directness} records how closely they match.
 *
 * <p>{@link #gradeCertainty} builds the overall GRADE entry and {@link #gradeSubcomponent} its
 * domain ratings (risk of bias, inconsistency, indirectness, imprecision, publication bias, …);
 * {@link #overallRating} reads the overall rating back, which is the value a consumer denormalises.
 */
public final class Evidences {

    public static final String VARIABLE_ROLE_SYSTEM = "http://terminology.hl7.org/CodeSystem/variable-role";
    public static final String DIRECTNESS_SYSTEM = "http://terminology.hl7.org/CodeSystem/directness";
    public static final String CERTAINTY_TYPE_SYSTEM = "http://terminology.hl7.org/CodeSystem/certainty-type";
    public static final String CERTAINTY_RATING_SYSTEM = "http://terminology.hl7.org/CodeSystem/certainty-rating";

    public static final String ROLE_POPULATION = "population";
    public static final String ROLE_SUBPOPULATION = "subpopulation";
    public static final String ROLE_EXPOSURE = "exposure";
    public static final String ROLE_REFERENCE_EXPOSURE = "referenceExposure";
    public static final String ROLE_MEASURED_VARIABLE = "measuredVariable";
    public static final String ROLE_CONFOUNDER = "confounder";

    public static final String CERTAINTY_OVERALL = "Overall";

    private Evidences() {}

    /** PICO Population: {@code variableRole = population}. */
    public static Evidence.R5.VariableDefinition population(Reference observed, Reference intended) {
        return variableDefinition(ROLE_POPULATION, observed, intended);
    }

    /** PICO Intervention: {@code variableRole = exposure}. */
    public static Evidence.R5.VariableDefinition exposure(Reference observed, Reference intended) {
        return variableDefinition(ROLE_EXPOSURE, observed, intended);
    }

    /** PICO Comparator: {@code variableRole = referenceExposure}. */
    public static Evidence.R5.VariableDefinition referenceExposure(Reference observed, Reference intended) {
        return variableDefinition(ROLE_REFERENCE_EXPOSURE, observed, intended);
    }

    /** PICO Outcome: {@code variableRole = measuredVariable}. */
    public static Evidence.R5.VariableDefinition measuredVariable(Reference observed, Reference intended) {
        return variableDefinition(ROLE_MEASURED_VARIABLE, observed, intended);
    }

    /** A variable definition with the given {@code variable-role} code. */
    public static Evidence.R5.VariableDefinition variableDefinition(
            String role, Reference observed, Reference intended) {
        return new Evidence.R5.VariableDefinition()
                .setVariableRole(new CodeableConcept(new Coding(VARIABLE_ROLE_SYSTEM, role)))
                .setObserved(observed)
                .setIntended(intended);
    }

    /** {@code directnessMatch}: low | moderate | high | exact. */
    public static CodeableConcept directness(String code) {
        return new CodeableConcept(new Coding(DIRECTNESS_SYSTEM, code));
    }

    /** The overall GRADE entry: {@code type = Overall}, {@code rating} high | moderate | low | very-low. */
    public static Evidence.R5.Certainty gradeCertainty(String rating) {
        return new Evidence.R5.Certainty()
                .setType(certaintyType(CERTAINTY_OVERALL))
                .setRating(certaintyRating(rating));
    }

    /**
     * A GRADE domain rating to attach as a {@code subcomponent} of the overall entry: {@code type}
     * RiskOfBias | Inconsistency | Indirectness | Imprecision | PublicationBias | DoseResponseGradient
     * | PlausibleConfounding | LargeEffect, {@code rating} no-concern | serious-concern |
     * very-serious-concern | extremely-serious-concern | present | absent | ….
     */
    public static Evidence.R5.Certainty gradeSubcomponent(String type, String rating) {
        return new Evidence.R5.Certainty().setType(certaintyType(type)).setRating(certaintyRating(rating));
    }

    public static CodeableConcept certaintyType(String code) {
        return new CodeableConcept(new Coding(CERTAINTY_TYPE_SYSTEM, code));
    }

    public static CodeableConcept certaintyRating(String code) {
        return new CodeableConcept(new Coding(CERTAINTY_RATING_SYSTEM, code));
    }

    /** The rating code of the first {@code certainty} entry whose type is {@code Overall}, if any. */
    public static Optional<String> overallRating(Evidence.R5 evidence) {
        if (evidence == null || evidence.getCertainty() == null) {
            return Optional.empty();
        }
        return evidence.getCertainty().stream()
                .filter(c -> c != null && hasCode(c.getType(), CERTAINTY_OVERALL))
                .map(c -> firstCode(c.getRating()))
                .filter(code -> code != null)
                .findFirst();
    }

    private static boolean hasCode(CodeableConcept cc, String code) {
        if (cc == null || cc.getCoding() == null) {
            return false;
        }
        return cc.getCoding().stream().anyMatch(c -> c != null && code.equals(c.getCode()));
    }

    private static String firstCode(CodeableConcept cc) {
        if (cc == null || cc.getCoding() == null) {
            return null;
        }
        return cc.getCoding().stream()
                .filter(c -> c != null && c.getCode() != null)
                .map(Coding::getCode)
                .findFirst()
                .orElse(null);
    }
}
