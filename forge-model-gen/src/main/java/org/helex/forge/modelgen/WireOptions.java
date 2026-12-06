package org.helex.forge.modelgen;

import com.squareup.javapoet.ClassName;

/**
 * Namespace wiring for {@link ModelStyle#WIRE_RECORD}.
 *
 * <p>The namespace is emitted either as a reference to a constant or as a literal. Prefer the
 * constant: the KIRST client in {@code forge-ee} keeps its producer namespace in one place
 * ({@code KirstNs.NS}) precisely because KIRST is namespace-strict and a trailing slash in the
 * wrong copy costs a round of {@code invalid_soap "envelope missing"}. Generated records that read
 * the same constant cannot drift from the hand-written ones.
 *
 * @param namespaceHolder class holding the namespace constant, or {@code null} to emit a literal
 * @param namespaceField  constant's field name — used only with {@code namespaceHolder}
 * @param namespaceLiteral literal namespace URI — used only when {@code namespaceHolder} is null
 * @param constantValue   the URI that constant holds, so a model declaring the same namespace can
 *                        be emitted as the constant instead of a second copy of the string;
 *                        optional, and only meaningful with {@code namespaceHolder}
 */
public record WireOptions(
        ClassName namespaceHolder, String namespaceField, String namespaceLiteral, String constantValue) {

    /** Emit {@code namespace = Holder.FIELD}. */
    public static WireOptions constant(ClassName holder, String field) {
        return new WireOptions(holder, field, null, null);
    }

    /**
     * Emit {@code namespace = Holder.FIELD}, and say what that constant holds.
     *
     * <p>A model carries its own namespace — it is part of the wire shape, and an IG that left it
     * out could not be validated against. But a per-model namespace equal to the run's own
     * constant, emitted as a literal, is the duplication the constant exists to remove: the
     * hand-written records would read {@code KirstNs.NS} while the generated ones beside them
     * carried the URI inline, one trailing slash away from disagreeing. Give the URI here and a
     * model declaring that same namespace is emitted as the constant; a model declaring a different
     * one is still emitted literally, because then it genuinely differs.
     */
    public static WireOptions constant(ClassName holder, String field, String constantValue) {
        return new WireOptions(holder, field, null, constantValue);
    }

    /** Emit {@code namespace = "<uri>"}. */
    public static WireOptions literal(String namespaceUri) {
        return new WireOptions(null, null, namespaceUri, null);
    }

    public WireOptions {
        boolean hasConstant = namespaceHolder != null && namespaceField != null && !namespaceField.isEmpty();
        boolean hasLiteral = namespaceLiteral != null && !namespaceLiteral.isEmpty();
        if (hasConstant == hasLiteral) {
            throw new IllegalArgumentException("WireOptions needs exactly one of a namespace constant or a literal");
        }
        if (constantValue != null && !hasConstant) {
            throw new IllegalArgumentException("constantValue describes a namespace constant, but none is configured");
        }
    }
}
