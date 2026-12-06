package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Declares a profile that required the specific coding to be included in a list of Codings because of the binding. This allows reading applications to identify particular codings without processing the systems.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/coding-conformance}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/coding-conformance")
public class CodingConformanceExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
