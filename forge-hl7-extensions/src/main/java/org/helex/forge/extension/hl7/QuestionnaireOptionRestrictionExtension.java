package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Expression;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Allows disabling certain questionnaire options for the containing item based on evaluating expressions.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/questionnaire-optionRestriction}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/questionnaire-optionRestriction")
public class QuestionnaireOptionRestrictionExtension extends ExtensionModel {

    /** {@code extension[option]} (1..*) — value[x] = {@code integer}. */
    private Option option;
    /** {@code extension[expression]} (1..1) — value[x] = {@code Expression}. */
    private Expression expression;

    /** {@code extension[option].value[x]} ({@code integer}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Option extends ExtensionModel {
        private Integer value;
    }

    /** {@code extension[expression].value[x]} ({@code Expression}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Expression extends ExtensionModel {
        private Expression value;
    }
}
