package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * If true, indicates that the reference should be resolved to a version-specific reference rather than a version-agnostic reference.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/resolve-as-version-specific}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/resolve-as-version-specific")
public class ResolveAsVersionSpecificExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
