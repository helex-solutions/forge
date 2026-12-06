package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Codes to represent the functional status of a device implanted in a patient. Both overall device status and an implant status need to be considered. The implant status should only be used when the [device status](device-definitions.html#Device.status) is `active `.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/device-implantStatus}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/device-implantStatus")
public class DeviceImplantStatusExtension extends ExtensionModel {

    /** FHIR {@code valueCode}. */
    private String value;
}
