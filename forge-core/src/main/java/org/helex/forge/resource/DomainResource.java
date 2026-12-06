package org.helex.forge.resource;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.datatype.Extension;
import org.helex.forge.datatype.Narrative;
import org.helex.forge.util.Lists;

/**
 * Base class for FHIR domain resources — resources that can carry text, contained resources,
 * extensions, and modifier extensions.
 *
 * <p>Most clinical FHIR resources (Patient, Observation, Encounter, …) extend this.
 */
@Getter
@Setter
@Accessors(chain = true)
public abstract class DomainResource extends Resource {

    private Narrative text;
    private List<Resource> contained;
    private List<Extension> extension;
    private List<Extension> modifierExtension;

    /** Return the first extension with the given URL, or {@link Optional#empty()}. */
    public Optional<Extension> getExtension(String url) {
        return getExtensions(url).findFirst();
    }

    /** Stream all extensions with the given URL. */
    public Stream<Extension> getExtensions(String url) {
        if (extension == null || url == null) {
            return Stream.empty();
        }
        return extension.stream().filter(e -> url.equals(e.getUrl()));
    }

    /** Add an extension; create the list on demand. Chainable self-type return. */
    @SuppressWarnings("unchecked")
    public <T extends DomainResource> T addExtension(Extension ext) {
        this.extension = Lists.add(this.extension, ext);
        return (T) this;
    }

    @SuppressWarnings("unchecked")
    public <T extends DomainResource> T addModifierExtension(Extension ext) {
        this.modifierExtension = Lists.add(this.modifierExtension, ext);
        return (T) this;
    }
}
