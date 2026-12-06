package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The FMM level that would be assigned to the artifact if it had no warnings.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/structuredefinition-fmm-no-warnings}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/structuredefinition-fmm-no-warnings")
public class StructuredefinitionFmmNoWarningsExtension extends ExtensionModel {

    /** FHIR {@code valueInteger}. */
    private Integer value;
}
