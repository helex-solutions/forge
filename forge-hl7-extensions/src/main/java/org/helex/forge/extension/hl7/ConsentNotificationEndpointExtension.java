package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Endpoint for sending Disclosure notifications in the form of FHIR AuditEvent records.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/consent-NotificationEndpoint}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/consent-NotificationEndpoint")
public class ConsentNotificationEndpointExtension extends ExtensionModel {

    /** FHIR {@code valueUri}. */
    private String value;
}
