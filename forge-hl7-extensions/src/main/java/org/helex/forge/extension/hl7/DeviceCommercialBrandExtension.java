package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The overall name of a collection of branded devices that an organization brings to market. It is typically not the same as, although can be derived from, the organization name that owns the name.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/device-commercialBrand}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/device-commercialBrand")
public class DeviceCommercialBrandExtension extends ExtensionModel {

    /** FHIR {@code valueString}. */
    private String value;
}
