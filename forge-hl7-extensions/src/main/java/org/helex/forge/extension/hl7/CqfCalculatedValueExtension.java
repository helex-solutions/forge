package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Expression;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * An expression that determines a calculated value. The expression may be simply the name of a expression in a referenced library, or it may be a complete inline expression.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-calculatedValue}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-calculatedValue")
public class CqfCalculatedValueExtension extends ExtensionModel {

    /** FHIR {@code valueExpression}. */
    private Expression value;
}
