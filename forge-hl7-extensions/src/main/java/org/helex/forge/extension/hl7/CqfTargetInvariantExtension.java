package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Expression;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * DEPRECATED: Use the `targetConstraint` extension instead. Specifies an invariant that is enforced on instantiated resources. This extension can be applied to any element of a definitional resource (such as ActivityDefinition or Measure) and indicates that the invariant should be enforced on resources that are instantiated from the definition. For example, this extension can be used to define a constraint such as `numerator count must be less than or equal to denominator count`.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-targetInvariant}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-targetInvariant")
public class CqfTargetInvariantExtension extends ExtensionModel {

    /** {@code extension[key]} (1..1) — value[x] = {@code id}. */
    private Key key;
    /** {@code extension[requirements]} (0..1) — value[x] = {@code string}. */
    private Requirements requirements;
    /** {@code extension[severity]} (1..1) — value[x] = {@code code}. */
    private Severity severity;
    /** {@code extension[expression]} (1..1) — value[x] = {@code Expression}. */
    private Expression expression;

    /** {@code extension[key].value[x]} ({@code id}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Key extends ExtensionModel {
        private String value;
    }

    /** {@code extension[requirements].value[x]} ({@code string}). */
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
}
