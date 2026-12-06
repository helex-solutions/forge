package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies an overall specification artifact that this manifest or release is part of.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-partOf}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-partOf")
public class CqfPartOfExtension extends ExtensionModel {

    /** FHIR {@code valueCanonical}. */
    private String value;
}
