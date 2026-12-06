package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Provides a reason why the expected value or elements in the element that is extended are missing.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/data-absent-reason}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/data-absent-reason")
public class DataAbsentReasonExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
