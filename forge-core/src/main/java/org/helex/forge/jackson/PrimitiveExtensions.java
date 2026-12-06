package org.helex.forge.jackson;

import java.util.ArrayList;
import java.util.List;
import org.helex.forge.datatype.Any;
import org.helex.forge.datatype.Element;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.deser.DeserializationProblemHandler;

/**
 * Primitive extensions on read: {@code "_birthDate": {"extension": […]}} beside {@code
 * "birthDate"}.
 *
 * <p>Forge keeps a primitive as a Java scalar and its companion in a side-map on the owning object
 * ({@link Any#setPrimitiveElement}). {@code Any} writes that map out through a {@code
 * @JsonAnyGetter}, but nothing read it back: no Forge class has a property called {@code
 * _birthDate}, so Jackson treated it as unknown and skipped it. This reads it.
 *
 * <p>Both forms: an object for a single primitive, and an array for a repeating one ({@code
 * "_given": [null, {…}]} — one entry per value, {@code null} where a value has nothing attached),
 * which goes to {@link Any#setPrimitiveElements}.
 *
 * <p>It works as a handler for unknown properties rather than an annotation on {@code Any}, so it
 * exists only in a mapper that registers {@code ForgeModule}; a plain mapper skips {@code _field}
 * as it always did.
 */
final class PrimitiveExtensions {

    private PrimitiveExtensions() {}

    /** Reads {@code _field} of a Forge object into its side-map; leaves every other unknown property alone. */
    static DeserializationProblemHandler reader() {
        return new DeserializationProblemHandler() {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean handleUnknownProperty(
                    DeserializationContext ctxt,
                    JsonParser p,
                    ValueDeserializer<?> deserializer,
                    Object beanOrClass,
                    String propertyName) {
                if (!(beanOrClass instanceof Any owner) || propertyName.length() < 2 || propertyName.charAt(0) != '_') {
                    return false;
                }
                String field = propertyName.substring(1);
                if (p.hasToken(JsonToken.START_OBJECT)) {
                    owner.setPrimitiveElement(field, ctxt.readValue(p, Element.class));
                    return true;
                }
                if (p.hasToken(JsonToken.START_ARRAY)) {
                    List<Element> elements = new ArrayList<>();
                    while (p.nextToken() != JsonToken.END_ARRAY) {
                        elements.add(p.hasToken(JsonToken.VALUE_NULL) ? null : ctxt.readValue(p, Element.class));
                    }
                    owner.setPrimitiveElements(field, elements);
                    return true;
                }
                // "_x": null or a scalar is not a companion; whoever comes next skips it.
                return false;
            }
        };
    }
}
