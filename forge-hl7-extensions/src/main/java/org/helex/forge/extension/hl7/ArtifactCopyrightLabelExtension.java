package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A short string (&lt;50 characters), suitable for inclusion in a page footer that identifies the copyright holder, effective period, and optionally whether rights are resctricted. (e.g. 'All rights reserved', 'Some rights reserved').
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/artifact-copyrightLabel}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/artifact-copyrightLabel")
public class ArtifactCopyrightLabelExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
