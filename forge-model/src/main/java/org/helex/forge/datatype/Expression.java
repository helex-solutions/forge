package org.helex.forge.datatype;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.validation.TypeForged;

/**
 * FHIR Expression — an expression (FHIRPath, CQL, etc.) used for evaluation in decision
 * support or quality measurement.
 *
 * <p>See https://hl7.org/fhir/metadatatypes.html#Expression.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/Expression")
public class Expression extends Element {

    private String description;
    private String name;
    private String language;
    private String expression;
    private String reference;
}
