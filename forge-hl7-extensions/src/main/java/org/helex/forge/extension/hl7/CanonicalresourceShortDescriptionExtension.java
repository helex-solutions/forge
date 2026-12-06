package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A single paragraph plain string short description alternative to CanonicalResource.description for display in lists etc.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/canonicalresource-short-description}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/canonicalresource-short-description")
public class CanonicalresourceShortDescriptionExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
