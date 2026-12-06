package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies which criteria is the input for calculations. Specifies which criteria a resource was considered for.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-criteriaReference}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-criteriaReference")
public class CqfCriteriaReferenceExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
