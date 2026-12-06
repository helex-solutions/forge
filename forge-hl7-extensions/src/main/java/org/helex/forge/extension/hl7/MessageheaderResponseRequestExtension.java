package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension enables the capability currently available through MSH-16 (Application Level acknowledgement) in HL7 Version 2 to declare at a message instance level whether a response is required or only upon error or success, or never.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/messageheader-response-request}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/messageheader-response-request")
public class MessageheaderResponseRequestExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
