package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Extension containing the information about the person and/or organization responsible for the maintenance of the device.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/device-maintenanceresponsibility}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/device-maintenanceresponsibility")
public class DeviceMaintenanceresponsibilityExtension extends ExtensionModel {

    /** {@code extension[person]} (0..1) — value[x] = {@code Reference}. */
    private Person person;
    /** {@code extension[organization]} (0..1) — value[x] = {@code Reference}. */
    private Organization organization;

    /** {@code extension[person].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Person extends ExtensionModel {
        private Reference value;
    }

    /** {@code extension[organization].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Organization extends ExtensionModel {
        private Reference value;
    }
}
