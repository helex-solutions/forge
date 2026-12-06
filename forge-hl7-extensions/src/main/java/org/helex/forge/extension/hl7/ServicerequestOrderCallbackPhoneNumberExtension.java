package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.ContactPoint;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension contains the phone number for reporting a status or a result. This is represented in v2 as OBR-17 Order Callback Phone Number ID 00250.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/servicerequest-order-callback-phone-number}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/servicerequest-order-callback-phone-number")
public class ServicerequestOrderCallbackPhoneNumberExtension extends ExtensionModel {

    /** FHIR {@code valueContactPoint}. */
    private ContactPoint value;
}
