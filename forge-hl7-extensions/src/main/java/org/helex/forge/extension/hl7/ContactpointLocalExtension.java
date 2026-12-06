package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The local number that must be dialed to connect within the area/city/zone. This extension is used when a system wishes to designate specific parts of a phone number (and potentially place constraints on which components must be present and how they're filled in).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/contactpoint-local}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/contactpoint-local")
public class ContactpointLocalExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
