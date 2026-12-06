package org.helex.forge.extension.hl7;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.extension.ExtensionModel;
import org.helex.forge.validation.TypeForged;

/**
 * Specifies the package in which an artifact is or was included.
 *
 * <p>Canonical URL: {@code http://hl7.org/fhir/StructureDefinition/package-source}.
 */
@Getter
@Setter
@Accessors(chain = true)
@TypeForged(url = "http://hl7.org/fhir/StructureDefinition/package-source")
public class PackageSourceExtension extends ExtensionModel {

    /** {@code extension[packageId]} (1..1) — value[x] = {@code id}. */
    private PackageId packageId;
    /** {@code extension[version]} (0..1) — value[x] = {@code string}. */
    private Version version;
    /** {@code extension[uri]} (0..1) — value[x] = {@code uri}. */
    private Uri uri;

    /** {@code extension[packageId].value[x]} ({@code id}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class PackageId extends ExtensionModel {
        private String value;
    }

    /** {@code extension[version].value[x]} ({@code string}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Version extends ExtensionModel {
        private String value;
    }

    /** {@code extension[uri].value[x]} ({@code uri}). */
    @Getter
    @Setter
    @Accessors(chain = true)
    public static class Uri extends ExtensionModel {
        private String value;
    }
}
