package org.helex.forge.modelgen;

import com.squareup.javapoet.TypeName;
import java.util.List;

/**
 * One element of a logical model, resolved to a Java type and ready to emit.
 *
 * <p>Order is significant and is the SD's element order. For a wire structure it is load-bearing —
 * an {@code xsd:sequence} is ordered and a provider rejects a reordered one — so this list is built
 * in a {@code LinkedHashMap} and never sorted.
 *
 * @param name       Java field / record component name (the element's path segment)
 * @param wireName   the element's local name on the wire; equal to {@code name} unless the model
 *                   overrides it with {@link WireExtensions#WIRE_NAME}
 * @param type       the element type, NOT wrapped in {@code List} even when {@code list} is true
 * @param list       {@code max} is {@code *} or greater than 1
 * @param nestedName simple name of the nested type emitted for a {@code BackboneElement}-typed
 *                   element, or {@code null} for a leaf
 * @param children   the nested type's own fields, empty for a leaf
 * @param doc        the element's {@code short} / {@code definition} as unrendered markdown, or
 *                   {@code null} when the SD says nothing about it
 * @param wireForm   child element, XML attribute, or the parent's text ({@link WireExtensions#FORM})
 */
public record ModelField(
        String name,
        String wireName,
        TypeName type,
        boolean list,
        String nestedName,
        List<ModelField> children,
        String doc,
        WireForm wireForm) {

    public boolean isGroup() {
        return nestedName != null;
    }
}
