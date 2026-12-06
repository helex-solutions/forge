package org.helex.forge.extension;

import org.helex.forge.registry.ForgeUrls;

/**
 * Base class for all typed FHIR extension models.
 *
 * <p>Subclasses constrain {@code value[x]} to a specific Forge type and declare their canonical
 * URL via {@code @TypeForged(url=...)}. See
 * {@code docs/architecture/fhir/12-fhir-datatypes.md} for the complete design.
 */
public abstract class ExtensionModel {

    /** Extension URL, resolved from the {@link ForgeUrls} registry. */
    public String getUrl() {
        return ForgeUrls.getUrl(this.getClass()).orElse(null);
    }
}
