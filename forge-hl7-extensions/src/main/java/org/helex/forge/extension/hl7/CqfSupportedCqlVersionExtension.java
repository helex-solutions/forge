package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Indicates that the server supports the given version of Clinical Quality Language (CQL). Valid values are major.minor and optionally the patch version of any published version of the CQL specification.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/cqf-supportedCqlVersion}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/cqf-supportedCqlVersion")
public class CqfSupportedCqlVersionExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
