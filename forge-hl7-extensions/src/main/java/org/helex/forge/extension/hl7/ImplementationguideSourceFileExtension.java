package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Reference;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Identifies files used as part of the the publication process other than resources referenced in definition.resource.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/implementationguide-sourceFile}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/implementationguide-sourceFile")
public class ImplementationguideSourceFileExtension extends ExtensionModel {

    /** {@code extension[file]} (1..1) — value[x] = {@code Reference}. */
    private File file;
    /** {@code extension[location]} (1..1) — value[x] = {@code string}. */
    private Location location;
    /** {@code extension[keepAsResource]} (0..1) — value[x] = {@code boolean}. */
    private KeepAsResource keepAsResource;

    /** {@code extension[file].value[x]} ({@code Reference}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class File extends ExtensionModel {
        private Reference value;
    }

    /** {@code extension[location].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Location extends ExtensionModel {
        private String value;
    }

    /** {@code extension[keepAsResource].value[x]} ({@code boolean}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class KeepAsResource extends ExtensionModel {
        private Boolean value;
    }
}
