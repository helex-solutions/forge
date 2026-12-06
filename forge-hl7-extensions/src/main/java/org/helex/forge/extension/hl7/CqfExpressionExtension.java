package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Expression;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An expression that, when evaluated, provides the value for the element on which it appears.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-expression}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-expression")
public class CqfExpressionExtension extends ExtensionModel {

    /** FHIR {@code valueExpression}. */
    private Expression value;
}
