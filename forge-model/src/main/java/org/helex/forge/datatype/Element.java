package org.helex.forge.datatype;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.helex.forge.util.Lists;

/**
 * Base class for all Forge FHIR data types and element definitions.
 *
 * <p>Matches the FHIR {@code Element} definition — every element can carry an {@code id} and
 * a list of {@link Extension} instances. {@code Element} extends {@link Any} so every datatype
 * also inherits primitive-extension support via {@code Any.notSoPrimitives}.
 *
 * <p>Not abstract — {@link Any}
 * needs a concrete Element subclass as a carrier for primitive-extension metadata, and several
 * FHIR fields legitimately type themselves as {@code Element} (e.g. {@code
 * ElementDefinition.slicing}).
 */
@Getter
@Setter
@Accessors(chain = true)
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class Element extends Any {

    private String id;
    private List<Extension> extension;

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
    public <T extends Element> T addExtension(Extension ext) {
        this.extension = Lists.add(this.extension, ext);
        return (T) this;
    }
}
