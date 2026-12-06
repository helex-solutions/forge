package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A reference to the authoritative, human readable, source of truth for the code system information. This extension has been deprecated due to being poorly defined. External code system information can be found in THO or the relevant HTA confluence pages.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/codesystem-authoritativeSource}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/codesystem-authoritativeSource")
public class CodesystemAuthoritativeSourceExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
