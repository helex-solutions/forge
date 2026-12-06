package org.helex.forge.modelgen;

/** The Java carrier a logical model is emitted as. */
public enum ModelStyle {
    /**
     * Lombok POJO extending a FHIR base type — {@code @Getter @Setter @Accessors(chain = true)}.
     * The carrier every {@code forge-wearable} model uses.
     */
    LOMBOK_POJO,

    /**
     * Java {@code record} carrying Jackson XML annotations, for a logical model that describes an
     * XML-on-the-wire structure. See {@link WireRecordWriter} for why a record and not a POJO.
     */
    WIRE_RECORD;

    /**
     * Whether this carrier inherits {@code id}, {@code extension} and {@code modifierExtension}
     * from a base type, so a model re-declaring one of them must not emit a shadowing field.
     *
     * <p>True only for {@link #LOMBOK_POJO}, which extends a FHIR base type. A wire record extends
     * nothing: there {@code id} is an ordinary element, and a registry is free to declare one. KIRST
     * does — {@code tvlTaType.id} and the supplement operation's {@code request.id}, all three
     * required — and skipping them as inherited dropped a required element from the wire while the
     * run stayed green, because "it is inherited from the base type" is a disposition and the
     * accounting only demands that every path have one.
     */
    public boolean inheritsBaseFields() {
        return this == LOMBOK_POJO;
    }
}
