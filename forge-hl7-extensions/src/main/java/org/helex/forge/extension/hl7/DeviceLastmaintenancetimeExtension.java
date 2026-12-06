package org.helex.forge.extension.hl7;

import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * DateTime of the last time the device was subject to maintenance.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/device-lastmaintenancetime}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/device-lastmaintenancetime")
public class DeviceLastmaintenancetimeExtension extends ExtensionModel {

    /** FHIR {@code valueDateTime}. */
    private OffsetDateTime value;
}
