package org.helex.forge.gen;

import java.util.ArrayList;
import java.util.List;
import tools.jackson.databind.JsonNode;

/**
 * A minimal projection of a FHIR StructureDefinition for the bits {@code forge-gen} needs.
 *
 * <p>We deliberately do not model the full StructureDefinition schema — only {@code url},
 * {@code name}, {@code kind}, {@code type}, {@code abstract}, and the differential / snapshot
 * elements resolved into a field tree. That is enough to emit Lombok POJOs and register URLs.
 *
 * <p>{@code elements()} is the resource's own top-level fields; a field that is a
 * {@code BackboneElement} carrying sub-elements holds them as {@link SdElement#children()} rather
 * than as rows of this list. See {@link SdElement}.
 *
 * @param fhirVersion the release the definition says it is of ({@code 4.0.1}, {@code 5.0.0}), or
 *     {@code null} when it does not say
 * @param leftOut the elements the walk could make no field of, each with the reason: what a class
 *     generated from this definition will not hold
 */
public record SdDocument(
        String url,
        String name,
        String kind,
        String type,
        boolean isAbstract,
        List<SdElement> elements,
        String fhirVersion,
        List<String> leftOut) {

    public static SdDocument from(JsonNode node) {
        String url = text(node, "url");
        String name = text(node, "name");
        String kind = text(node, "kind");
        String type = text(node, "type");
        boolean isAbstract = node.path("abstract").asBoolean(false);

        // The snapshot is preferred and the differential is the fallback, which is the opposite
        // of forge-model-gen's order and deliberate: that emitter reads hand-authored logical SDs,
        // which often have no snapshot, while forge-gen reads the published spec bundle, where the
        // snapshot is the resolved element list and the differential of a base resource omits the
        // rows it inherits. Both yield the same fields for a base resource; the snapshot also
        // carries types a profile left to its base.
        JsonNode snapshot = node.path("snapshot").path("element");
        JsonNode differential = node.path("differential").path("element");
        JsonNode source = snapshot.isArray() && snapshot.size() > 0 ? snapshot : differential;

        List<String> leftOut = new ArrayList<>();
        List<SdElement> elements = SdElement.tree(source, name, leftOut::add);
        return new SdDocument(
                url, name, kind, type, isAbstract, elements, text(node, "fhirVersion"), List.copyOf(leftOut));
    }

    public boolean isComplexType() {
        return "complex-type".equals(kind);
    }

    public boolean isResource() {
        return "resource".equals(kind);
    }

    public boolean isLogical() {
        return "logical".equals(kind);
    }

    private static String text(JsonNode node, String field) {
        JsonNode v = node.path(field);
        return v.isString() ? v.asString() : null;
    }
}
