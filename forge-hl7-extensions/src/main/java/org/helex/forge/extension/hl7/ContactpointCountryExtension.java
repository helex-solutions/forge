package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The country code as defined by the ITU. This extension is used when a system wishes to designate specific parts of a phone number (and potentially place constraints on which components must be present and how they're filled in).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/contactpoint-country}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/contactpoint-country")
public class ContactpointCountryExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
