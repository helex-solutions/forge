package org.helex.forge.modelgen;

/**
 * Which side of an exchange a wire record sits on. This decides the namespace treatment, which is
 * deliberately asymmetric — see {@link WireRecordWriter} for the reasoning and
 * {@link WireExtensions#DIRECTION} for how a model declares it.
 */
public enum WireDirection {
    /** Marshalled by us and sent to the provider: the namespace is repeated on every property. */
    REQUEST,

    /** Parsed from the provider's answer: only the root element carries a namespace. */
    RESPONSE;

    /** Parse the {@code valueCode} of the wire-direction extension. */
    public static WireDirection fromCode(String code) {
        if (code == null) return null;
        return switch (code) {
            case "request" -> REQUEST;
            case "response" -> RESPONSE;
            default -> null;
        };
    }
}
