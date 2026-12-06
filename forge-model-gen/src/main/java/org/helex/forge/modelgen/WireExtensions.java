package org.helex.forge.modelgen;

/**
 * The extension URLs {@link ModelStyle#WIRE_RECORD} reads off a logical {@code
 * StructureDefinition}. Three facts about an XML wire structure have no home in the FHIR metamodel,
 * so each is carried by an extension on the SD or on an {@code ElementDefinition}.
 *
 * <p>All three are HelexEMR extensions under {@code https://helex.org/fhir/StructureDefinition/}.
 * They are read, never written: the generator does not round-trip SDs.
 */
public final class WireExtensions {

    private static final String BASE = "https://helex.org/fhir/StructureDefinition/";

    /**
     * On the SD. {@code valueCode} = {@code request} | {@code response}. Required in wire mode —
     * there is no default, because guessing the direction silently produces a message the provider
     * rejects (a request without namespaces) or a binding that breaks the first time the provider
     * answers in a different namespace (a response that demands them).
     */
    public static final String DIRECTION = BASE + "wire-direction";

    /**
     * On the SD, or on an {@code ElementDefinition}. {@code valueString} — the element's local name
     * on the wire when it differs from the Java identifier. On the SD it names the XML root element
     * ({@code rta_saatmine} for a type called {@code RtaSaatmineRequest}); on an element it covers
     * names that are not usable Java identifiers. Defaults to the SD name / the path segment.
     */
    public static final String WIRE_NAME = BASE + "wire-name";

    /**
     * On the SD. {@code valueUri} — the XML namespace of this message, overriding the namespace
     * configured on the run. Lets one generation run cover two producers.
     */
    public static final String NAMESPACE = BASE + "wire-namespace";

    /**
     * On an {@code ElementDefinition}. {@code valueCode} = {@code attribute} | {@code text} — the
     * element is an XML attribute of its parent, or its parent's own text content, instead of a
     * child element. Absent means a child element.
     */
    public static final String FORM = BASE + "wire-form";

    private WireExtensions() {}
}
