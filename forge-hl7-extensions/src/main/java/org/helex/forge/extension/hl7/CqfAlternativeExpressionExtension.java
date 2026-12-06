package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Expression;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies an alternative, equivalent expression in another formal language. For example, given a condition expression in CQL, an alternative formulation in SQL could be provided.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-alternativeExpression}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-alternativeExpression")
public class CqfAlternativeExpressionExtension extends ExtensionModel {

    /** FHIR {@code valueExpression}. */
    private Expression value;
}
