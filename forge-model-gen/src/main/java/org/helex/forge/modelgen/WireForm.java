package org.helex.forge.modelgen;

/**
 * How a field travels in the XML, read from {@link WireExtensions#FORM}.
 *
 * <p>Almost every field is a child {@link #ELEMENT}, which is also what an absent extension means.
 * The other two exist for the schema shapes a sequence of elements cannot express: an
 * {@code xsd:attribute}, and the text of an {@code xsd:simpleContent} type (KIRST's
 * {@code ContentRef}: a base64 body beside an {@code href} attribute). Before they were modelled,
 * {@code ContentRef} generated as an empty record and an attachment went out without content.
 */
public enum WireForm {
    ELEMENT,
    ATTRIBUTE,
    TEXT;

    /** {@code null} or an unknown code reads as {@link #ELEMENT}; an unknown code is reported by the caller. */
    static WireForm fromCode(String code) {
        if (code == null) return ELEMENT;
        return switch (code) {
            case "attribute" -> ATTRIBUTE;
            case "text" -> TEXT;
            case "element" -> ELEMENT;
            default ->
                throw new GenerationException(
                        "unknown " + WireExtensions.FORM + " code '" + code
                                + "' (expected attribute | text). Guessing would put the value in the wrong place on the wire.");
        };
    }
}
