package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Any person/thing who transcribed the consent into the system.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/consent-Transcriber}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/consent-Transcriber")
public class ConsentTranscriberExtension extends ExtensionModel {

    /** FHIR {@code valueReference}. */
    private Reference value;
}
