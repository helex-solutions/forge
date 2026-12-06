package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Distance;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * This extension is only applicable to searchset Bundles. It is the result of a search on Location using the "near" parameter indicating the calculated distance between the geographic location of this Location resource and the geographic location provided in the search query. This distance does not consider a location boundary extension if it exists on the resource. If multiple near positions are included in the search query, the distance to the closest point provided may be included.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/location-distance}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/location-distance")
public class LocationDistanceExtension extends ExtensionModel {

    /** FHIR {@code valueDistance}. */
    private Distance value;
}
