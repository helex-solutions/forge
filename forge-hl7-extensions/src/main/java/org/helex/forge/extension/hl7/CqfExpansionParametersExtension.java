package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies the expansion parameters that should be used to expand ValueSets referenced from artifacts in the Library or ImplementationGuide.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-expansionParameters}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-expansionParameters")
public class CqfExpansionParametersExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
