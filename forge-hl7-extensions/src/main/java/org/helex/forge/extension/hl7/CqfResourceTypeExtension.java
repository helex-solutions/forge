package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies the type of resource the canonical references.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-resourceType}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-resourceType")
public class CqfResourceTypeExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
