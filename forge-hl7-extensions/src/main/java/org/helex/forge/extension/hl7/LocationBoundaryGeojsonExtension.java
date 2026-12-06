package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Attachment;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * A boundary shape that represents the outside edge of the location (in GeoJSON format) This shape may have holes, and disconnected shapes.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/location-boundary-geojson}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/location-boundary-geojson")
public class LocationBoundaryGeojsonExtension extends ExtensionModel {

    /** FHIR {@code valueAttachment}. */
    private Attachment value;
}
