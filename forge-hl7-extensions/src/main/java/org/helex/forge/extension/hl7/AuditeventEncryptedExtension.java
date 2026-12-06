package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * True or False indicating whether the data was encrypted.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/auditevent-Encrypted}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/auditevent-Encrypted")
public class AuditeventEncryptedExtension extends ExtensionModel {

    /** FHIR {@code valueBoolean}. */
    private Boolean value;
}
