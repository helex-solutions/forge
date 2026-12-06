package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Expression;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies a constraint that is enforced on instantiated (or target) resources. This extension can be applied to definitional resources (such as ActivityDefinition or Measure) and indicates that the constraint should be enforced on resources that are instantiated from the definition. For example, this extension can be used to define a constraint such as `numerator count must be less than or equal to denominator count`.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/targetConstraint}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/targetConstraint")
public class TargetConstraintExtension extends ExtensionModel {

    /** {@code extension[key]} (1..1) — value[x] = {@code id}. */
    private Key key;
    /** {@code extension[requirements]} (0..1) — value[x] = {@code markdown}. */
    private Requirements requirements;
    /** {@code extension[severity]} (1..1) — value[x] = {@code code}. */
    private Severity severity;
    /** {@code extension[expression]} (1..1) — value[x] = {@code Expression}. */
    private Expression expression;
    /** {@code extension[human]} (1..1) — value[x] = {@code string}. */
    private Human human;
    /** {@code extension[location]} (0..*) — value[x] = {@code string}. */
    private Location location;

    /** {@code extension[key].value[x]} ({@code id}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Key extends ExtensionModel {
        private String value;
    }

    /** {@code extension[requirements].value[x]} ({@code markdown}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Requirements extends ExtensionModel {
        private String value;
    }

    /** {@code extension[severity].value[x]} ({@code code}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Severity extends ExtensionModel {
        private String value;
    }

    /** {@code extension[expression].value[x]} ({@code Expression}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Expression extends ExtensionModel {
        private Expression value;
    }

    /** {@code extension[human].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Human extends ExtensionModel {
        private String value;
    }

    /** {@code extension[location].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Location extends ExtensionModel {
        private String value;
    }
}
