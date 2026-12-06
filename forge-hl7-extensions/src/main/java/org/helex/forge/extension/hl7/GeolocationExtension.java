package org.helex.forge.extension.hl7;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * The absolute geographic location of the Location, expressed using the WGS84 datum (This is the same co-ordinate system used in KML).
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/geolocation}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/geolocation")
public class GeolocationExtension extends ExtensionModel {

    /** {@code extension[latitude]} (1..1) — value[x] = {@code decimal}. */
    private Latitude latitude;
    /** {@code extension[longitude]} (1..1) — value[x] = {@code decimal}. */
    private Longitude longitude;

    /** {@code extension[latitude].value[x]} ({@code decimal}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Latitude extends ExtensionModel {
        private BigDecimal value;
    }

    /** {@code extension[longitude].value[x]} ({@code decimal}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Longitude extends ExtensionModel {
        private BigDecimal value;
    }
}
