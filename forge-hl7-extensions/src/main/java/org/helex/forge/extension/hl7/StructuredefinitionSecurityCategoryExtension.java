package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Provides general guidance around the kind of access Control to Read, Search, Create, Update, or Delete the resource.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-security-category}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-security-category")
public class StructuredefinitionSecurityCategoryExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
