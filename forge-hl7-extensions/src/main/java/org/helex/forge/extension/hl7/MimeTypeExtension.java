package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies the kind(s) of attachment allowed to be sent for an element.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/mimeType}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/mimeType")
public class MimeTypeExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
